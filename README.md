# Projet JAX-RS - API REST Banque

## 📋 Description
Application Spring Boot avec JAX-RS pour la gestion de comptes bancaires supportant JSON et XML.

## 🚀 Démarrage rapide
```bash
mvn spring-boot:run
```
L'application démarre sur le port **8082** et initialise automatiquement 3 comptes de test.

## 📊 Initialisation automatique des données

Au démarrage, l'application crée automatiquement 3 comptes avec des soldes aléatoires :
- 2 comptes de type **EPARGNE**
- 1 compte de type **COURANT**

Les soldes sont générés aléatoirement entre 0 et 9000€. Les comptes créés sont affichés dans la console au démarrage.

## 🌐 Endpoints disponibles

### Base URL: `http://localhost:8082/banque`

| Méthode | Endpoint | Description | Formats supportés |
|---------|----------|-------------|------------------|
| GET | `/comptes` | Récupérer tous les comptes | JSON, XML |
| GET | `/comptes/{id}` | Récupérer un compte par ID | JSON, XML |
| POST | `/comptes` | Créer un nouveau compte | JSON, XML |
| PUT | `/comptes/{id}` | Mettre à jour un compte | JSON, XML |
| DELETE | `/comptes/{id}` | Supprimer un compte | JSON, XML |

## 📝 Exemples d'utilisation

### 1. Récupérer tous les comptes (JSON)
```bash
curl -H "Accept: application/json" http://localhost:8082/banque/comptes
```

### 2. Récupérer tous les comptes (XML)
```bash
curl -H "Accept: application/xml" http://localhost:8082/banque/comptes
```

![Récupération des comptes en format XML](public/GET%20banque%20comptes%20xml.png)
*Figure 1 : Réponse XML lors de la récupération de tous les comptes*

### 3. Créer un compte (JSON)
```bash
curl -X POST -H "Content-Type: application/json" \
  -d '{"solde":5000,"dateCreation":"2024-10-29","type":"EPARGNE"}' \
  http://localhost:8082/banque/comptes
```

### 4. Créer un compte (XML)
```bash
curl -X POST -H "Content-Type: application/xml" \
  -d '<compte><solde>3000</solde><type>COURANT</type></compte>' \
  http://localhost:8082/banque/comptes
```

![Création d'un compte avec XML](public/cree%20compt%20avec%20xml.png)
*Figure 2 : Création d'un nouveau compte en utilisant le format XML*

### 5. Récupérer un compte spécifique
```bash
curl -H "Accept: application/json" http://localhost:8082/banque/comptes/1
```

![Récupération d'un compte spécifique](public/get%20compt%20specifique.png)
*Figure 3 : Récupération d'un compte par son ID*

### 6. Mettre à jour un compte
```bash
curl -X PUT -H "Content-Type: application/json" \
  -d '{"solde":7500,"dateCreation":"2024-10-29","type":"EPARGNE"}' \
  http://localhost:8082/banque/comptes/1
```

### 7. Supprimer un compte
```bash
curl -X DELETE http://localhost:8082/banque/comptes/1
```

## 🗄️ Base de données H2

### Accès à la console H2
- **URL:** http://localhost:8082/h2-console
- **JDBC URL:** jdbc:h2:mem:banque
- **Username:** sa
- **Password:** (laisser vide)

![Console H2](public/h2.png)
*Figure 4 : Interface de la console H2 pour l'accès à la base de données*

## 📊 Structure des données

### Entité Compte
```json
{
  "id": 1,
  "solde": 5000.0,
  "dateCreation": "2024-10-29",
  "type": "EPARGNE"
}
```

### Types de compte disponibles
- `COURANT` (0)
- `EPARGNE` (1)

### Format XML
```xml
<compte>
  <id>1</id>
  <solde>5000.0</solde>
  <dateCreation>2024-10-29T00:00:00</dateCreation>
  <type>EPARGNE</type>
</compte>
```

## 🔧 Technologies utilisées

- **Spring Boot 3.5.7**
- **JAX-RS (Jersey)**
- **Spring Data JPA**
- **Base de données H2**
- **JAXB pour le support XML**
- **Jackson pour le support JSON**
- **Lombok**

## 📁 Structure du projet

```
src/
├── main/
│   ├── java/ma/ws/jaxrs/
│   │   ├── JaxrsApplication.java
│   │   ├── config/
│   │   │   └── MyConfig.java
│   │   ├── controllers/
│   │   │   └── CompteRestJaxRSAPI.java
│   │   ├── entities/
│   │   │   ├── Compte.java
│   │   │   └── TypeCompte.java
│   │   └── repositories/
│   │       └── CompteRepository.java
│   └── resources/
│       └── application.properties
```

## ✅ Fonctionnalités implémentées

- ✅ CRUD complet (Create, Read, Update, Delete)
- ✅ Support JSON et XML
- ✅ Base de données H2 en mémoire
- ✅ Initialisation automatique des données
- ✅ Configuration JAX-RS avec Jersey
- ✅ Méthodes de repository personnalisées
- ✅ Annotations JAXB pour XML
- ✅ Console H2 activée

## 🧪 Tests

L'application initialise automatiquement 3 comptes au démarrage :
- 2 comptes EPARGNE
- 1 compte COURANT

Les comptes sont créés avec des soldes aléatoires entre 0 et 9000€.

## 📋 Méthodes de repository disponibles

### Méthodes héritées de JpaRepository
- `findAll()`
- `findById(Long id)`
- `save(Compte compte)`
- `deleteById(Long id)`
- `count()`

### Méthodes personnalisées
- `findByType(TypeCompte type)`
- `findBySoldeGreaterThan(double solde)`
- `findBySoldeLessThan(double solde)`
- `findBySoldeBetween(double min, double max)`
- `findByDateCreationAfter(Date date)`
- `findByDateCreationBefore(Date date)`
- `countByType(TypeCompte type)`
- `getSommeSoldesByType(TypeCompte type)`

## 🎯 Status du projet
✅ **PROJET COMPLET ET FONCTIONNEL**

Le projet compile sans erreur et toutes les fonctionnalités sont opérationnelles.
