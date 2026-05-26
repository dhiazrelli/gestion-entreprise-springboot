# Gestion Entreprise & Employes

REST API for managing companies and their employees, built with Spring Boot 4.

## Stack

- **Java 24** + **Spring Boot 4.0.6**
- **Spring Data JPA** + **MySQL**
- **Lombok** for boilerplate reduction
- **springdoc-openapi** (Swagger UI at `/swagger-ui.html`)

## Entities

**Entreprise** — `id`, `nom` (unique), `ville`, `domaineActivite`, `capital`

**Employe** — `id`, `nom`, `prenom`, `qualification`, `dateRecrutement`, `entreprise` (ManyToOne)

## API Endpoints

### Entreprises `/api/entreprises`
| Method | Path | Description |
|--------|------|-------------|
| GET | `/` | List all |
| GET | `/{id}` | Get by ID |
| POST | `/` | Create |
| PATCH | `/{id}` | Partial update |
| GET | `/ordered-by-ville` | Sorted by city |
| GET | `/?capitalMin=X` | Filter by min capital |
| GET | `/?capitalMin=X&capitalMax=Y` | Filter by capital range |

### Employes `/api/employes`
| Method | Path | Description |
|--------|------|-------------|
| GET | `/` | List all |
| GET | `/{id}` | Get by ID |
| POST | `/` | Create |
| PATCH | `/{id}` | Partial update |
| GET | `/by-entreprise-ville` | Filter by company + city |
| GET | `/by-domaine-date` | Filter by domain + recruitment date |

## Run

```bash
# Prerequisites: Java 24, MySQL running
# Configure src/main/resources/application.properties with your DB credentials

./mvnw spring-boot:run
```

API docs available at `http://localhost:8080/swagger-ui.html`
