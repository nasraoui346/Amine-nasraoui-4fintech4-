# devops-springboot

Projet Spring Boot (Java 21, Maven) utilisé pour la mi-validation DevOps : pipeline Jenkins CI/CD.

## Pipeline (Jenkinsfile)
1. **Checkout** : récupération du code depuis GitHub
2. **Build** : `mvn clean compile`
3. **Tests** : `mvn test` (JUnit 5 + MockMvc)
4. **Package** : `mvn package` → `target/devops-springboot.jar`
5. **Docker Build** : image construite à partir du `Dockerfile`
6. **Docker Push** : publication sur Docker Hub

## Endpoints
- `GET /api/hello?name=Eya`
- `GET /actuator/health`

## Lancer l'image
```bash
docker run -d -p 8081:8080 <user>/devops-springboot:latest
curl http://localhost:8081/api/hello
```
