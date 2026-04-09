Projet CI/CD EPSI B3

---

## Endpoints REST

| Méthode | URL                        | Description                  |
|---------|----------------------------|------------------------------|
| GET     | `/api/products`            | Liste tous les produits      |
| GET     | `/api/products/{id}`       | Récupère un produit par ID   |
| POST    | `/api/products`            | Crée un nouveau produit      |
| PUT     | `/api/products/{id}`       | Met à jour un produit        |
| DELETE  | `/api/products/{id}`       | Supprime un produit          |
| GET     | `/api/products/search`     | Recherche par nom (`?name=`) |
| GET     | `/api/products/available`  | Produits en stock            |

---

## Lancer le projet

```bash
# Compilation et tests
mvn test

# Lancer l'application
mvn spring-boot:run

# L'API est disponible sur http://localhost:8080
# Console H2 : http://localhost:8080/h2-console
```

---

## Tests

```bash
mvn test
```

Les tests couvrent :
- **Tests unitaires** (`ProductServiceTest`) avec Mockito
- **Tests d'intégration** (`ProductControllerTest`) avec MockMvc

---