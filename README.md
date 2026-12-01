<<<<<<< HEAD
# Banking sample: three repos

| Repo | Port | Endpoints |
|---|---|---|
| bank-frontend-repo | 8080 | web page at `/` |
| credit-service-repo | 8081 | `POST /api/credits`, `GET /api/credits/{accountId}` |
| debit-service-repo | 8082 | `POST /api/debits`, `GET /api/debits/{accountId}` |

## Run everything
    docker compose up --build
Open http://localhost:8080

## Run one service without Docker (Java 21, Maven)
    mvn spring-boot:run

## Try the APIs
    curl -X POST localhost:8081/api/credits -H 'Content-Type: application/json' -d '{"accountId":"ACC1001","amount":500}'
    curl -X POST localhost:8082/api/debits  -H 'Content-Type: application/json' -d '{"accountId":"ACC1001","amount":200}'

## Jenkins setup
- Tools named `jdk21` and `maven3`
- Agent with Docker access
- Username/password credential with ID `docker-registry`
- Change `REGISTRY` in each Jenkinsfile
- The push stage runs only for `main` in a multibranch pipeline

Each repo is self-contained. `docker-compose.yml` is only for running them together locally.

## Not production ready
Data is held in memory (lost on restart), run one instance of each service, and there is no
authentication, CSRF protection, TLS or duplicate-request protection.
=======
# banking-three-repos
>>>>>>> a31e79fa02d43008194feda7f8b2e0b48f50c039
