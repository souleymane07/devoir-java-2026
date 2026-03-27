# Microservice Achat en Ligne

## Description
Ce microservice permet la gestion des achats et ventes en ligne. Il offre une API REST complète pour gérer :
- Les utilisateurs (UserAccount)
- Les produits (Produits)
- Les achats (Achats)
- Les ventes (Ventes)

## Technologies utilisées
- Java 17
- Spring Boot 3.2.11
- Spring Security avec JWT
- Spring Data JPA
- MySQL 8.0
- Docker
- Swagger/OpenAPI
- Lombok
- Maven

## Prérequis

Avant de commencer, assurez-vous d'avoir installé :

| Java | 17+ | `java -version` |
| Maven | 3.6+ | `mvn -version` |
| Docker | 20.10+ | `docker --version` |
| Docker Compose | 2.0+ | `docker-compose --version` |
| Postman (optionnel) | - | Pour tester l'API |
![img.png](img.png)

## Structure du projet

Le projet suit une architecture en couches respectant les bonnes pratiques :
![img_1.png](img_1.png)

## Base de données avec Docker

Le projet utilise MySQL 8.0 dans un conteneur Docker. La configuration est définie dans le fichier `docker-compose.yml`.

### Fichier docker-compose.yml

```yaml
version: '3.8'

services:
  mysql-achat-db:
    image: mysql:8.0
    container_name: mysql-achat-db
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: achat_db
      MYSQL_USER: achat_user
      MYSQL_PASSWORD: achat_pass
    ports:
      - "3307:3306"
    volumes:
      - mysql_achat_data:/var/lib/mysql
    command: --default-authentication-plugin=mysql_native_password

volumes:
  mysql_achat_data:
```
# Démarrer le conteneur MySQL
docker-compose up -d mysql-achat-db
![img_2.png](img_2.png)

# Vérifier que le conteneur tourne
docker ps
![img_3.png](img_3.png)

# Se connecter à MySQL
docker exec -it mysql-achat-db mysql -u achat_user -pachat_pass
![img_4.png](img_4.png)

# Vérifier la base de données
SHOW DATABASES;
![img_5.png](img_5.png)

### Configuration Spring Boot avec le fichier application.yml
voir fichier application.yml

## Tests avec Postman ou Curl

### 1. Création d'un utilisateur (inscription)

**Endpoint :** `POST http://localhost:8082/api/users`

**Body (JSON) :**
```json
{
    "email": "test@example.com",
    "password": "password123"
}
```
![img_6.png](img_6.png)

### 2. Authentification (obtention du token JWT)
**Endpoint :** ` POST http://localhost:8082/api/auth/login `

**Body (JSON) :**

```json
{
"email": "test@example.com",
"password": "password123"
}
```
![img_7.png](img_7.png)

### 3. Création d'un produit (avec token)
**Endpoint :**  ` POST http://localhost:8082/api/products `

Headers :
Authorization: Bearer <TOKEN_RECU>
Content-Type: application/json

**Body (JSON) :**

```json
{
"ref": "PROD001",
"name": "Ordinateur Portable",
"stock": 10.0,
"userId": 1
}
```

### 4. Vérifie d'abord que l'utilisateur avec ID 1 existe
![img_8.png](img_8.png)

### 5. Crée un produit avec le bon format
![img_9.png](img_9.png)

### 6.Vérifie la liste des produits
![img_10.png](img_10.png)

###  7.Créer un achat
on definit le token dans une variable 
![img_12.png](img_12.png)
![img_13.png](img_13.png)

### 8. Récupérer les achats
![img_14.png](img_14.png)

### 9. Créer une vente
![img_15.png](img_15.png)
### 10. Récupérer les ventes
![img_16.png](img_16.png)

## Documentation API avec Swagger

Le projet intègre Swagger/OpenAPI pour générer automatiquement la documentation de l'API.

### Accès à Swagger UI

Une fois l'application démarrée, ouvrez votre navigateur à l'adresse :
http://localhost:8082/swagger-ui.html
![img_11.png](img_11.png)

## Authentification avec Keycloak

Le projet utilise **Keycloak** comme serveur d'authentification OAuth2/OpenID Connect. Keycloak 
est un conteneur Docker qui gère l'identité des utilisateurs et la génération des tokens JWT.

Keycloak est configure dans le fichier docker-compose.yml

### 1. Accès à l'interface d'administration Keycloak
http://localhost:8083
Identifiants :
Login : admin
Mot de passe : admin
![img_17.png](img_17.png)

### 2.  Authentification et  Acceuil
![img_18.png](img_18.png)
![img_19.png](img_19.png)