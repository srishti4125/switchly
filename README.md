Switchly



A multi-tenant feature flag management API built with Java and Spring Boot.



Switchly is designed to manage organizations, projects, and feature flags through REST APIs.



Tech Stack



\- Java 21

\- Spring Boot

\- Maven

\- PostgreSQL 17

\- Docker Compose

\- REST APIs



Project Structure



```text

switchly/

├── api/

│   ├── src/

│   ├── .mvn/

│   ├── mvnw

│   ├── mvnw.cmd

│   └── pom.xml

├── docs/

├── infra/

│   └── docker-compose.yml

├── .gitignore

└── README.md

```



Current Features



\- Create and retrieve organizations.

\- Create and retrieve projects within organizations.

\- Create and retrieve feature flags within projects.

\- Enable or disable feature flags.

\- UUID-based resource identifiers.

\- Request validation.



API Endpoints



| Method | Endpoint | Description |

|---|---|---|

| POST | `/api/v1/orgs` | Create an organization |

| GET | `/api/v1/orgs` | List organizations |

| GET | `/api/v1/orgs/{orgId}` | Get an organization |

| POST | `/api/v1/orgs/{orgId}/projects` | Create a project |

| GET | `/api/v1/orgs/{orgId}/projects` | List organization projects |

| GET | `/api/v1/projects/{projectId}` | Get a project |

| POST | `/api/v1/projects/{projectId}/flags` | Create a feature flag |

| GET | `/api/v1/projects/{projectId}/flags` | List project flags |

| GET | `/api/v1/flags/{flagId}` | Get a feature flag |

| PUT | `/api/v1/flags/{flagId}/state` | Update flag state |



Run Locally



1\. Navigate to the API directory:



```powershell

cd api

```



2\. Run the application:



```powershell

.\\mvnw.cmd spring-boot:run

```



3\. Run tests:



```powershell

.\\mvnw.cmd test

```



PostgreSQL Infrastructure



PostgreSQL 17 is configured using Docker Compose.



From the repository root, start the database with:



```powershell

docker compose -f infra/docker-compose.yml up -d

```



Note: PostgreSQL infrastructure is configured separately. The current API implementation uses in-memory repositories; database integration is still in progress.



Project Status



This project is being developed incrementally as part of a hands-on backend learning journey.

