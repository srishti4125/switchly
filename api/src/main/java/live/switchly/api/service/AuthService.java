package live.switchly.api.service;

import live.switchly.api.dto.SignupRequest;
import live.switchly.api.dto.SignupResponse;
import live.switchly.api.exception.ConflictException;
import live.switchly.api.model.Membership;
import live.switchly.api.model.Organization;
import live.switchly.api.model.Project;
import live.switchly.api.model.Role;
import live.switchly.api.model.User;
import live.switchly.api.repository.MembershipRepository;
import live.switchly.api.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final MembershipRepository membershipRepository;
    private final OrganizationService organizationService;
    private final ProjectService projectService;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository,
                       MembershipRepository membershipRepository,
                       OrganizationService organizationService,
                       ProjectService projectService) {
        this.userRepository = userRepository;
        this.membershipRepository = membershipRepository;
        this.organizationService = organizationService;
        this.projectService = projectService;
    }
    @Transactional
    public SignupResponse signup(SignupRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("An account with email '" + email + "' already exists");
        }

        // 1. The user. We store a hash of the password, never the password itself.
        String passwordHash = passwordEncoder.encode(request.password());
        User user = userRepository.save(new User(UUID.randomUUID(), email, passwordHash, request.name()));

        // 2. Their organization.
        Organization organization = organizationService.create(request.organizationName());

        // 3. The link between them: this user is an admin of this organization.
        membershipRepository.save(new Membership(UUID.randomUUID(), user.getId(), organization.getId(), Role.TENANT_ADMIN));

        // 4. A first project, which also creates dev, staging and prod.
        Project project = projectService.create(organization.getId(), "Default Project");

        return new SignupResponse(user.getId(), user.getEmail(), user.getName(),
                organization.getId(), organization.getName(), project.getId());
    }
}