# Plateforme de Vidéos en Ligne - Mini-projet Spring Boot Microservices

## Description
Application Spring Boot (v4.2.0) en architecture microservices pour une plateforme de vidéos en ligne.

### Microservices fonctionnels
1. **creator-service** (port 8082) - Gestion des créateurs (entité Creator)
2. **video-service** (port 8083) - Gestion des vidéos et catégories (entités Video, Category) + pattern DTO
3. **notification-service** (port 8084) - Notifications (entité Notification)

### Services techniques
- **config-server** (8888)
- **discovery-server** Eureka (8761)
- **api-gateway** (8080) - Routage dynamique
- **auth-service** (8081) - Sécurité JWT (sign up / sign in)

## Concepts implémentés
- **Flyway** : migrations dans auth, creator, video, notification
- **Communication synchrone** : video-service → creator-service via OpenFeign (vérification existence créateur)
- **Communication asynchrone** : video-service publie sur RabbitMQ → notification-service consomme et crée une notification + simule envoi email
- **DTO** : VideoRequest / VideoResponse dans video-service
- **JWT** : auth-service génère et valide les tokens

## Prérequis
- Java 21+
- Maven 3.9+
- Docker (pour RabbitMQ)
- IntelliJ IDEA

## Démarrage rapide

### 1. Lancer RabbitMQ
```bash
docker-compose up -d
```
Interface management : http://localhost:15672 (guest/guest)

### 2. Ordre de démarrage dans IntelliJ
1. config-server
2. discovery-server
3. auth-service
4. creator-service
5. video-service
6. notification-service
7. api-gateway

Ou via Maven depuis la racine :
```bash
mvn clean install -DskipTests
```
Puis lancer chaque Application principale.

### 3. Tester
- Register : POST http://localhost:8080/api/auth/register  
  `{"username":"alice","email":"alice@test.com","password":"pass123"}`
- Login : POST http://localhost:8080/api/auth/login
- Créer créateur : POST http://localhost:8080/api/creators  
  `{"name":"Alice Creator","email":"alice@test.com","channelName":"AliceChannel"}`
- Créer vidéo : POST http://localhost:8080/api/videos  
  `{"title":"Ma première vidéo","description":"Demo","url":"https://example.com/v1","creatorId":1,"categoryId":1,"published":true}`
- Voir notifications : GET http://localhost:8080/api/notifications

## Structure
```
video-platform-ms/
├── config-server/
├── discovery-server/
├── api-gateway/
├── auth-service/
├── creator-service/
├── video-service/
├── notification-service/
├── docker-compose.yml
└── pom.xml
```

## Notes
- Bases H2 en mémoire (consoles H2 activées)
- Gateway : routage dynamique via Eureka (discovery.locator.enabled=true)
- Le projet est fonctionnel pour démonstration. Pour production, remplacer H2 par PostgreSQL et sécuriser le gateway avec le JWT.
