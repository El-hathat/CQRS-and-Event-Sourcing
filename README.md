# Projet Event Sourcing avec CQRS et Axon Framework

## Auteur
**El Hathat** - TP Event Sourcing & CQRS

## Description
Ce projet implémente une architecture Event Sourcing combinée avec le pattern CQRS (Command Query Responsibility Segregation) en utilisant le framework Axon pour Spring Boot. L'application gère des comptes bancaires avec traçabilité complète des événements.

## Architecture

### Modules du Projet

#### 1. Module Principal : `cqrs-event-sourcing-axon`
- **Package** : `elhathat.cqrseventsourcingaxon`
- **Port** : 8787

##### Structure du Module Principal :
```
src/main/java/elhathat/cqrseventsourcingaxon/
├── command/                      # Côté Command (Écriture)
│   ├── aggregates/              # Agrégats racines (AccountAggregate)
│   ├── commands/                # Commandes métier
│   └── controllers/             # API REST Command
├── query/                       # Côté Query (Lecture)
│   ├── entities/                # Entités JPA de projection
│   ├── repositories/            # Repositories Spring Data
│   ├── queries/                 # Objets Query
│   ├── handlers/                # Event Handlers & Query Handlers
│   └── controllers/             # API REST Query
└── commons/                     # Éléments partagés
    ├── enums/                   # Énumérations (AccountStatus)
    ├── events/                  # Events du domaine
    └── dtos/                    # DTOs partagés
```

#### 2. Module Analytics : `analytics-service`
- **Package** : `elhathat.cqrseventsourcingaxon.analyticsservice`
- **Fonction** : Service d'analyse et de statistiques sur les comptes

## Fonctionnalités

### Opérations sur les Comptes

1. **Créer un compte** - `POST /api/v1/accounts`
   ```json
   {
     "initialBalance": 1000,
     "currency": "EUR"
   }
   ```

2. **Créditer un compte** - `POST /api/v1/accounts/{id}/credit`
   ```json
   {
     "amount": 500,
     "currency": "EUR"
   }
   ```

3. **Débiter un compte** - `POST /api/v1/accounts/{id}/debit`
   ```json
   {
     "amount": 200,
     "currency": "EUR"
   }
   ```

4. **Activer un compte** - `PUT /api/v1/accounts/{id}/status`
   ```json
   {
     "accountStatus": "ACTIVATED"
   }
   ```

5. **Consulter un compte** - `GET /api/v1/accounts/{id}/statement`

6. **Lister tous les comptes** - `GET /api/v1/accounts`

## Events du Domaine

| Event | Description |
|-------|-------------|
| `AccountCreatedEvent` | Émis lors de la création d'un compte |
| `AccountCreditedEvent` | Émis lors d'un crédit sur un compte |
| `AccountDebitedEvent` | Émis lors d'un débit sur un compte |
| `AccountStatusUpdatedEvent` | Émis lors du changement de statut |

## État d'un Compte

- `CREATED` - Compte créé, non activé
- `ACTIVATED` - Compte activé (opérations possibles)
- `SUSPENDED` - Compte suspendu
- `CLOSED` - Compte fermé

## Stack Technique

- **Java** : 21
- **Spring Boot** : 3.4.2
- **Axon Framework** : 4.10.3
- **Base de données** : PostgreSQL
- **Build Tool** : Maven
- **API Documentation** : SpringDoc OpenAPI 3

## Lancement du Projet

### Prérequis
- Docker et Docker Compose installés
- Java 21
- Maven 3.x

### Démarrage avec Docker Compose

```bash
docker-compose up -d
```

Les services suivants seront démarrés :
- **AxonServer** : Port 8024
- **PostgreSQL** : Port 5432
- **pgAdmin** : Port 5050

### Compilation

```bash
mvn clean install
```

### Exécution

```bash
# Module principal
mvn spring-boot:run

# Module analytics (dans le dossier analytics-service)
cd analytics-service
mvn spring-boot:run
```

## Swagger UI

Une fois l'application démarrée, accédez à :
- Swagger UI : `http://localhost:8787/swagger-ui.html`
- OpenAPI JSON : `http://localhost:8787/v3/api-docs`

## Concepts Clés Implémentés

### Event Sourcing
L'état de l'application est reconstruit à partir de la séquence d'événements. Chaque changement d'état est stocké comme un événement immuable.

### CQRS
Séparation complète entre :
- **Command Side** : Gère les écritures, valide les règles métier, publie des événements
- **Query Side** : Gère les lectures, maintient des projections optimisées

### Event-Driven Architecture
Le module analytics écoute les événements du module principal pour mettre à jour ses propres projections.

## Captures d'Écran

![img.png](Images/img.png)
![img_1.png](Images/img_1.png)
![img_2.png](Images/img_2.png)
![img_3.png](Images/img_3.png)
![img_4.png](Images/img_4.png)
![img_5.png](Images/img_5.png)
![img_6.png](Images/img_6.png)
![img_7.png](Images/img_7.png)
![img_8.png](Images/img_8.png)
![img_9.png](Images/img_9.png)
![img_10.png](Images/img_10.png)
![img_11.png](Images/img_11.png)
![img_12.png](Images/img_12.png)

## Licence

Projet académique - TP Event Sourcing & CQRS
