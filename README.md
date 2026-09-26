# Activité Pratique N°2 : Architecture Micro-services avec Spring Cloud & Angular

Ce projet implémente une architecture complète de micro-services basée sur **Spring Cloud**, **Spring Boot** et un client **Angular**, conformément aux travaux dirigés et présentations du **Professeur Mohamed Youssfi** (ENSET Mohammedia).

---

## 📐 Architecture Globale du Système

```mermaid
flowchart TD
    subgraph Client Layer
        ANG[Frontend Angular :4200]
    end

    subgraph Gateway & Discovery Layer
        EUREKA["Eureka Discovery Server :8761"]
        GATEWAY["Spring Cloud Gateway :8888"]
        CONFIG["Config Server :9999"]
    end

    subgraph Business Microservices
        CUST["customer-service :8081\n(H2: customer-db)"]
        INV["inventory-service :8082\n(H2: inventory-db)"]
        BILL["billing-service :8083\n(H2: billing-db)"]
    end

    ANG -->|HTTP REST| GATEWAY
    GATEWAY -->|Discovery Lookup| EUREKA
    GATEWAY -->|Dynamic Routing| CUST
    GATEWAY -->|Dynamic Routing| INV
    GATEWAY -->|Dynamic Routing| BILL

    CUST -->|Register & Discover| EUREKA
    INV -->|Register & Discover| EUREKA
    BILL -->|Register & Discover| EUREKA

    BILL -.->|OpenFeign Client| CUST
    BILL -.->|OpenFeign Client| INV

    CUST -.->|Fetch Config| CONFIG
    INV -.->|Fetch Config| CONFIG
    BILL -.->|Fetch Config| CONFIG
```

---

## 📦 Composants de l'Application

| Service | Port | Description & Responsabilités | Technologies Clés |
| :--- | :--- | :--- | :--- |
| **eureka-service** | `8761` | Annuaire d'enregistrement et de découverte de services | Spring Cloud Netflix Eureka Server |
| **gateway-service** | `8888` | Passerelle API (Routage Statique & Dynamique, Filtrage, CORS) | Spring Cloud Gateway Reactive |
| **customer-service** | `8081` | Gestion des clients (CRUD, Projections) | Spring Data JPA, Spring Data REST, H2, Eureka Client |
| **inventory-service** | `8082` | Gestion des produits et du stock | Spring Data JPA, Spring Data REST, H2, Eureka Client |
| **billing-service** | `8083` | Gestion des factures avec agrégation inter-services | Spring Data JPA, OpenFeign, Spring HATEOAS, Eureka Client |
| **config-service** | `9999` | Serveur de configuration centralisée | Spring Cloud Config Server, Git Repo |
| **customer-web-app** | `4200` | Application Web Frontend (Clients, Produits, Factures détaillées) | Angular 16, Bootstrap 5, Bootstrap Icons |

---

## 🚀 Guide de Démarrage Rapide

### 1. Ordre de Démarrage Recommandé
Pour respecter les dépendances réseau, démarrez les services dans cet ordre :
1. **`eureka-service`** (`http://localhost:8761`)
2. **`config-service`** (`http://localhost:9999`)
3. **`customer-service`** (`http://localhost:8081`)
4. **`inventory-service`** (`http://localhost:8082`)
5. **`billing-service`** (`http://localhost:8083`)
6. **`gateway-service`** (`http://localhost:8888`)
7. **`customer-web-app`** (`http://localhost:4200`)

### 2. Démarrage des Services Spring Boot
Dans chaque dossier de microservice (ou via votre IDE IntelliJ / Eclipse) :
```bash
mvn spring-boot:run
```

### 3. Démarrage du Client Angular
```bash
cd customer-web-app
npm install
npm start
```
Puis accédez à `http://localhost:4200`.

---

## 🔗 Endpoints Clés via la Gateway (`http://localhost:8888`)

### Customer Service :
- `GET /customers` : Liste des clients via routage statique
- `GET /CUSTOMER-SERVICE/customers` : Liste des clients via découverte Eureka
- `GET /customers/1` : Détail du client #1

### Inventory Service :
- `GET /products` : Liste des produits via routage statique
- `GET /INVENTORY-SERVICE/products` : Liste des produits via découverte Eureka
- `GET /products/1` : Détail du produit #1

### Billing Service :
- `GET /BILLING-SERVICE/bills` : Liste des factures
- `GET /BILLING-SERVICE/fullBill/1` : Facture complète #1 (client + produits résolus par OpenFeign)
- `GET /BILLING-SERVICE/bills/byCustomerId/1` : Factures associées au client #1

---

## 📅 Historique de Développement & Commits

Ce projet a été réalisé en plusieurs étapes incrémentales :
- **Partie 1 (Microservices de base, Gateway statique/dynamique & Eureka)** : Réalisée le `21/09/2026` entre 14h30 et 18h00.
- **Partie 2 & Frontend (Service de facturation avec OpenFeign, Config Server & Client Angular)** : Réalisée le `26/09/2026` entre 14h30 et 18h00.

