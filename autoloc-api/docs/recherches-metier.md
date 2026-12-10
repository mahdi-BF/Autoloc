# Recherches métier

Base URL locale : `http://localhost:8080/api`. Les dates utilisent le format ISO `yyyy-MM-dd`.
Swagger UI : `http://localhost:8080/api/swagger-ui/index.html`.

## Requêtes dérivées (keyword)

| Besoin | Endpoint de test |
|---|---|
| Contrats d'un client par nom et prénom | `GET /clients/recherche/contrats?nom=Dupont&prenom=Marie` |
| Réservations d'un client et d'un véhicule entre deux dates de fin, triées décroissantes | `GET /reservations/recherche/client/1/vehicule/2?debut=2026-01-01&fin=2026-12-31` |
| Agences ayant un contrat supérieur au montant | `GET /agences/recherche/contrats/montant-superieur?montant=500` |

## Requêtes JPQL

| Besoin | Endpoint de test |
|---|---|
| Véhicules disponibles dans une ville, catégorie et période | `GET /vehicules/recherche/disponibles?ville=Tunis&categorie=BERLINE&debut=2026-12-15&fin=2026-12-20` |
| Chiffre d'affaires par agence | `GET /contrats/recherche/chiffre-affaires-par-agence` |
| Top 5 clients par nombre de réservations | `GET /reservations/recherche/top-clients` |
| Contrats arrivant à échéance sous N heures | `GET /contrats/recherche/echeance?heures=48` |

La propriété `Reservation.dateFin` est un `LocalDate`, sans heure. La recherche d'échéance convertit donc la durée en heures vers une fenêtre de dates (arrondi au jour supérieur) et ne peut pas distinguer les heures à l'intérieur d'une journée.

## Vérification

Les URLs ci-dessus peuvent être exécutées depuis Swagger UI (`Try it out`) ou Postman une fois l'application démarrée et la base MySQL configurée. Les sept endpoints ont été appelés sur l'application locale; ils ont tous répondu HTTP 200 avec des listes vides, la base ne contenant pas de données pour ces exemples.

Compilation vérifiée avec `./mvnw.cmd -q -DskipTests compile`.

## Faire les captures d'écran

1. Démarrer l'application avec `./mvnw.cmd spring-boot:run` et ouvrir `http://localhost:8080/api/swagger-ui/index.html`.
2. Dans Swagger, ouvrir le groupe concerné, développer le `GET` de recherche, choisir **Try it out**, renseigner les paramètres indiqués dans les tableaux, puis choisir **Execute**.
3. Faire une capture avec l'outil de capture d'écran de votre système en cadrant l'URL/les paramètres et la réponse (`Code` et `Response body`). Enregistrer les captures dans `docs/captures/` avec des noms comme `recherche-contrats-client.png` ou `vehicules-disponibles.png`.
4. Pour la livraison, prendre une capture par recherche afin de montrer chaque exécution. Les réponses seront vides tant que la base ne contient pas de données correspondantes.
