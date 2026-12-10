# Gas Delivery : architecture microservices

Application de livraison de bouteilles de gaz, construite progressivement avec une architecture microservices en Java et Spring Boot.

Projet académique du module **JEE & Architectures microservices**, Master ISI, Faculté des Sciences Aïn Chock (Université Hassan II de Casablanca).

> 🚧 **Projet en cours de développement.** De nouveaux services seront ajoutés au fil du module.

## Services

| Service | Rôle | Port | Statut |
|---|---|---|---|
| `catalog-service` | Gestion des produits et des catégories | 8081 | 🔄 En cours |
| `customer-service` | Gestion des clients | 8082 | ⏳ À venir |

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

### customer-service

| Méthode | Endpoint | Description |
|---|---|---|
| GET | `/api/customers` | Lister les clients |
| GET | `/api/customers/{id}` | Consulter un client |
| POST | `/api/customers` | Créer un client |

## Structure cible

```
gasdelivery-project/
├── pom.xml
├── catalog-service/
└── customer-service/
```

Organisation en couches de `catalog-service` : `config`, `controller`, `dto`, `entity`, `exception`, `mapper`, `repository`, `service`.

## Feuille de route

- [ ] `catalog-service` : CRUD et recherche
- [ ] Validation des données et gestion globale des erreurs
- [ ] Documentation Swagger
- [ ] Pagination et tri
- [ ] `customer-service`

## Auteur

**Aya SABRI** ([@SabriAyae](https://github.com/SabriAyae))
