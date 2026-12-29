# Gas Delivery : architecture microservices

Application de livraison de bouteilles de gaz, construite progressivement avec une architecture microservices en Java et Spring Boot.

Projet académique du module **JEE & Architectures microservices**, Master ISI, Faculté des Sciences Aïn Chock (Université Hassan II de Casablanca).

> 🚧 **Projet en cours de développement.** De nouveaux services seront ajoutés au fil du module.

## Services

| Service | Rôle | Port | Statut |
|---|---|---|---|
| `catalog-service` | Gestion des produits et des catégories | 8081 | ✅ Terminé |
| `customer-service` | Gestion des clients | 8082 | ✅ Terminé |

## Stack technique

- Java, Spring Boot (Web MVC, Data JPA, Validation)
- Base de données H2 (en mémoire)
- Lombok
- Maven (projet multi-modules)
- Springdoc OpenAPI / Swagger UI

## API prévue

### catalog-service

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Lister les produits |
| GET | `/api/products/{id}` | Consulter un produit |
| GET | `/api/products/search?keyword=gaz` | Rechercher par nom de produit ou de catégorie |
| POST | `/api/products` | Créer un produit |
| PUT | `/api/products/{id}` | Modifier un produit |
| DELETE | `/api/products/{id}` | Supprimer un produit |

**Pagination et tri** : paramètres `page`, `size`, `sort` supportés sur `GET /api/products` (ex. `?page=0&size=10&sort=name,desc`).

**Swagger UI** : http://127.0.0.1:8081/swagger-ui/index.html  
**H2 Console** : http://127.0.0.1:8081/h2-console (JDBC URL : `jdbc:h2:mem:catalog-db`, user `sa`, password vide)

### customer-service

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/customers` | Lister les clients |
| GET | `/api/customers/{id}` | Consulter un client |
| POST | `/api/customers` | Créer un client |

**H2 Console** : http://127.0.0.1:8082/h2-console (JDBC URL : `jdbc:h2:mem:customer-db`, user `sa`, password vide)

## Structure cible

```
gasdelivery-project/
├── pom.xml             # Parent (packaging pom)
├── catalog-service/    # Microservice produits (port 8081)
└── customer-service/   # Microservice clients (port 8082)
```

**Organisation en couches de (identique pour les deux services) :**
```
src/main/java/ma/gasdelivery/<service>/
├── config/ # DatabaseInitializer (CommandLineRunner)
├── controller/ # Endpoints REST
├── dto/ # ProductRequest/Response, CustomerRequest/Response
├── entity/ # Entités JPA (Product, Category, Customer)
├── exception/ # Exceptions personnalisées + GlobalExceptionHandler
├── mapper/ # Conversion DTO ↔ Entity
├── repository/ # Spring Data JPA
└── service/ # Logique métier
```


## Lancer les services

Depuis la racine du projet :

```bash
# catalog-service (port 8081)
mvn -pl catalog-service spring-boot:run

# customer-service (port 8082)
mvn -pl customer-service spring-boot:run
```

Si Maven ne trouve pas le parent localement, exécutez d'abord ```bash mvn install -N ``` depuis la racine.

## Feuille de route

☑ catalog-service : CRUD et recherche

☑ Validation des données et gestion globale des erreurs (ProblemDetail)

☑ Documentation Swagger / OpenAPI

☑ Pagination et tri (Pageable sur GET /api/products)

☑ customer-service (entité, endpoints, CustomerNotFoundException, DatabaseInitializer)

□ API Gateway (Spring Cloud Gateway)

□ Service Discovery (Eureka)

□ Communication inter-services (OpenFeign)

□ Config centralisée (Spring Cloud Config)

## Auteur

**Aya SABRI** ([@SabriAya](https://github.com/SabriAya))
