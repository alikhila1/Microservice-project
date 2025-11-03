# 🧩 Projet Microservices — Scraper, SOAP, RESTful, GraphQL & API Gateway

Ce projet met en œuvre une architecture **microservices** permettant de **scraper, traiter et exposer des produits informatiques** à travers différentes technologies d’API :  
**SOAP**, **RESTful**, et **GraphQL**, le tout orchestré via une **API Gateway**.  

---

## 🎯 Objectifs du projet

- Automatiser la **collecte de produits informatiques** depuis des sites e-commerce (scraping).  
- Traiter et normaliser les données (prix, description, marque, caractéristiques techniques).  
- Exposer les données via trois approches de services :  
  - ✅ **API SOAP** (XML / WSDL)  
  - ✅ **API RESTful** (JSON / HTTP)  
  - ✅ **API GraphQL** (requêtes flexibles et ciblées)  
- Centraliser et sécuriser la navigation via une **API Gateway** (Spring Cloud Gateway ou Express Gateway).  
- Respecter une architecture **scalable, modulaire et maintenable**.

---

## ⚙️ Architecture du projet

```
/microservices-project/
│
├── scraper-service/               # Service de scraping (python)
│   └── scarper.py
│
├── soap-service/                  # Microservice SOAP (Java Spring Boot)
│   ├── src/
│   ├── wsdl/
│   ├── pom.xml
│   └── ...
│
├── rest-service/                  # Microservice RESTful (Spring Boot)
│   ├── src/
│   ├── controllers/
│   ├── models/
│   ├── pom.xml
│   └── ...
│
├── graphql-service/               # Microservice GraphQL (Spring GraphQL)
│   ├── schema.graphql
│   ├── resolvers/
│   ├── server.js
│   └── package.json
│
├── docker-compose.yml             # Orchestration des services
└── nginx.conf
```

---

## 🧠 Technologies principales

| Couche | Technologies |
|--------|---------------|
| **Scraper** | Scarppy / Python |
| **SOAP Service** | Java, Spring Boot, JAXB, WSDL |
| **REST Service** | Spring Boot, JSON, Swagger |
| **GraphQL Service** | Spring GraphQL |
| **API Gateway** | Spring Cloud Gateway / Express Gateway |
| **Base de données** | MongoDB |
| **Conteneurisation** | Docker, Docker Compose |
| **Tests & Docs** | Postman, GraphiQL, Swagger UI |

---

## 🛠️ Installation & exécution

### 1️⃣ Cloner le projet
```bash
git clone https://github.com/<TON_UTILISATEUR_GITHUB>/microservices-scraper.git
cd microservices-scraper
```

### 2️⃣ Lancer tous les services (via Docker)
```bash
docker-compose up --build
```

Chaque service sera accessible sur son propre port :  
- 🕷️ Scraper Service → `http://localhost:5000`  
- 🧼 SOAP Service → `http://localhost:8081/ws`  
- 🌐 REST Service → `http://localhost:8082/api/products`  
- ⚙️ GraphQL Service → `http://localhost:8083/graphql`  
- 🚪 API Gateway → `http://localhost:8080`

---

## 🔗 Interaction entre services

1. **Scraper Service**  
   → Récupère les produits depuis des sites externes et les stocke dans la base.  

2. **SOAP Service**  
   → Expose les produits via des endpoints XML selon un schéma WSDL.  

3. **REST Service**  
   → Offre une API JSON simple :  
   ```
   GET /api/products
   POST /api/products
   GET /api/products/{id}
   ```

4. **GraphQL Service**  
   → Permet des requêtes ciblées :  
   ```graphql
   query {
     produits {
       id
       nom
       prix
       marque
     }
   }
   ```

5. **API Gateway**  
   → Regroupe les routes :  
   ```
   /soap → redirige vers le service SOAP  
   /rest → redirige vers le service RESTful  
   /graphql → redirige vers le service GraphQL
   ```

---

## 🧱 Exemple de flux complet

1️⃣ Le **scraper** collecte les données → stockées en base.  
2️⃣ Les **microservices SOAP / REST / GraphQL** consomment ces données.  
3️⃣ L’**API Gateway** centralise les appels clients (interface web, Postman, etc.).  
4️⃣ Le client peut naviguer entre différentes interfaces d’accès aux produits.

---

## 📊 Bonnes pratiques

- Respect du principe **Single Responsibility** pour chaque microservice.  
- Communication inter-services via HTTP (ou gRPC si étendu).  
- Configuration centralisée via variables d’environnement.  
- Documentation Swagger pour l’API REST et GraphiQL pour GraphQL.  
- Conteneurisation indépendante pour chaque service.

---

## 🧑‍💻 Auteur

**KHILA Ali**  
Ingénieur en Génie Informatique  
💼 Full Stack Developer — Java • Node.js • GraphQL • Microservices  
📧 ali.khila@enicar.ucar.tn  
🌐 [LinkedIn](www.linkedin.com/in/ali-khila-3187701a1)  
🐙 [GitHub](https://github.com/alikhila1)

---

## 🪪 Licence
Projet distribué sous licence **MIT** — libre d’utilisation et de modification.

---

✨ *Un projet microservices moderne et multi-technologies, intégrant SOAP, REST, GraphQL et un scrapper de produits informatiques avec API Gateway.*
