# First-Java-CRUD-REST

Student ID: 73226

## Requirements
Java 17+, Maven wrapper included

## Run
Windows: .\mvnw.cmd spring-boot:run
Linux/macOS: ./mvnw spring-boot:run

The application runs at http://localhost:8080

## Endpoints
| Method | Endpoint | Description |
|---|---|---|
| GET | /api/customers | Get all customers |
| GET | /api/customers?name=John | Filter customers by name |
| GET | /api/customers/{id} | Get customer by ID |
| POST | /api/customers | Create customer (201) |
| PUT | /api/customers/{id} | Update customer |
| DELETE | /api/customers/{id} | Delete customer (204) |
| GET | /api/customers/statistics | Customer statistics |
| GET | /api/info | Application info |

## Example requests
curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d '{"firstName":"John","lastName":"Doe","email":"john@example.com"}'

curl "http://localhost:8080/api/customers?name=John"

curl http://localhost:8080/api/customers/statistics

curl http://localhost:8080/api/info

## Pull Requests
- Partner's PR in my repository: https://github.com/vistula-team-project-73226/First-Java-CRUD-REST/pull/1
- My PR in partner's repository: https://github.com/vistula-team-project-73405/First-Java-CRUD-REST/pull/1

## Screenshots
See the doc/ folder.
