# 🎓 Système de Gestion de Stages - JEE/Hibernate

Application JEE complète pour gérer les stages étudiants avec architecture 3-tiers (REST + Service + DAO).

## 🛠️ Technologies Utilisées

- **Java 11**
- **Jakarta EE 9**
- **Hibernate 5.6** (JPA)
- **JAX-RS** (REST API)
- **CDI** (Injection de dépendances)
- **MySQL 8.0**
- **Maven 3.x**
- **WildFly 26**
- **Docker & Docker Compose**

## 📦 Installation

### Prérequis
- JDK 11+
- Maven 3.6+
- MySQL 8.0
- WildFly 26+ OU Docker

### Option 1 : Installation Locale

1. **Cloner le projet**
```bash
git clone https://github.com/votre-repo/internship-management.git
cd internship-management
```

2. **Créer la base de données MySQL**
```sql
CREATE DATABASE internship_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

3. **Configurer la DataSource dans WildFly**
```bash
# Démarrer WildFly
./wildfly/bin/standalone.sh

# Ajouter le driver MySQL et la datasource via la console d'administration
```

4. **Compiler et déployer**
```bash
mvn clean package
cp target/internship-management.war $WILDFLY_HOME/standalone/deployments/
```

5. **Accéder à l'application**
- Interface : http://localhost:8080/internship-management
- API : http://localhost:8080/internship-management/api

### Option 2 : Docker
```bash
# Compiler le projet
mvn clean package

# Lancer les conteneurs
docker-compose up --build

# Accéder à l'application
open http://localhost:8080/internship-management
```

## 🌐 Endpoints API

### Students
- `GET /api/students` - Liste tous les étudiants
- `POST /api/students` - Créer un étudiant
- `GET /api/students/{id}` - Détails d'un étudiant
- `PUT /api/students/{id}` - Modifier un étudiant
- `DELETE /api/students/{id}` - Supprimer un étudiant

### Companies
- `GET /api/companies` - Liste toutes les entreprises
- `POST /api/companies` - Créer une entreprise
- `GET /api/companies/{id}` - Détails d'une entreprise
- `PUT /api/companies/{id}` - Modifier une entreprise
- `DELETE /api/companies/{id}` - Supprimer une entreprise

### Internships
- `GET /api/internships` - Liste tous les stages
- `POST /api/internships?studentId=X&companyId=Y` - Créer un stage
- `GET /api/internships/{id}` - Détails d'un stage
- `GET /api/internships/student/{studentId}` - Stages d'un étudiant
- `PUT /api/internships/{id}` - Modifier un stage
- `DELETE /api/internships/{id}` - Supprimer un stage

## 🧪 Tests avec curl
```bash
# Créer un étudiant
curl -X POST http://localhost:8080/internship-management/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Youssef",
    "lastName": "Bennani",
    "email": "youssef@etu.ma",
    "promotion": "3A Big Data 2025"
  }'

# Créer une entreprise
curl -X POST http://localhost:8080/internship-management/api/companies \
  -H "Content-Type: application/json" \
  -d '{
    "name": "TechCorp Maroc",
    "sector": "IT",
    "city": "Casablanca"
  }'

# Créer un stage
curl -X POST "http://localhost:8080/internship-management/api/internships?studentId=1&companyId=1" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Stage Big Data",
    "startDate": "2025-06-01",
    "endDate": "2025-08-31",
    "description": "Développement de pipelines de données"
  }'
```

## 📁 Structure du Projet
````
src/main/java/com/school/internship/
├── entity/         # Entités JPA (Student, Company, Internship)
├── dao/            # Couche d'accès aux données
├── service/        # Logique métier
└── rest/           # API REST (endpoints)
````
