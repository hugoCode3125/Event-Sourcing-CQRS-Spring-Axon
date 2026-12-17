# Event-Sourcing-CQRS-Spring-Axon

Application Spring Boot qui applique CQRS et l'event sourcing à la création et à la consultation de comptes bancaires avec Axon Framework.

## Fonctionnalités

- Exposer `POST /commands/add` pour créer un compte via un `AddAccountCommand`.
- Valider le solde initial dans l'agrégat `AccountAggregate` et produire `AccountCreatedEvent`.
- Projeter les événements dans une base relationnelle avec `AccountEventHandler`.
- Exposer `GET /query` pour lire la liste des comptes via `GetAccountQuery`.
- Séparer les modèles d'écriture et de lecture dans les packages `command` et `query`.
- Fournir un `compose.yml` pour Axon Server, PostgreSQL et pgAdmin.

## Stack technique

- Java 21 pour l'application principale
- Spring Boot 3.4.5
- Axon Framework 4.10.3
- Spring Web, Spring Data JPA
- PostgreSQL et H2 en dépendance
- Lombok
- springdoc-openapi 2.8.4
- Maven Wrapper

Le dépôt contient aussi `beneficiary-service` et `transfer-service`, deux applications Spring Boot 4.2.0 / Java 25 séparées, réduites à leur classe de démarrage.

## Architecture

La commande HTTP passe par `CommandGateway`, puis par l'agrégat Axon. L'événement créé est consommé par le handler de projection qui écrit dans PostgreSQL. La lecture passe par `QueryGateway`, `AccountQueryHandler` et `AccountRepository`. Axon Server sert de bus de commandes, d'événements et de requêtes.

```mermaid
flowchart LR
    C[AccountCommandController] --> CG[CommandGateway]
    CG --> A[AccountAggregate]
    A --> E[AccountCreatedEvent]
    E --> H[AccountEventHandler]
    H --> DB[(PostgreSQL)]
    Q[AccountQueryController] --> QG[QueryGateway]
    QG --> QH[AccountQueryHandler]
    QH --> DB
    CG -.-> AX[Axon Server]
    QG -.-> AX
```

## Installation et lancement

Prérequis : JDK 21, Docker et Docker Compose.

Démarrer l'infrastructure :

```bash
docker compose up -d
```

Lancer l'application principale :

```bash
./mvnw spring-boot:run
```

Construire le jar :

```bash
./mvnw clean package
java -jar target/Event-Sourcing-CQRS-Spring-Axon-0.0.1-SNAPSHOT.jar
```

Configuration principale :

- `spring.datasource.url` utilise `DB_URL`, avec une valeur par défaut PostgreSQL locale.
- Axon Server est exposé sur les ports `8024` et `8124`.
- PostgreSQL écoute sur `5432`.
- pgAdmin écoute sur `8088`.

Les services `beneficiary-service` et `transfer-service` se lancent depuis leur propre dossier avec `./mvnw spring-boot:run`.

## Auteur

Hugues Ouedraogo, élève-ingénieur ENSET Mohammedia
