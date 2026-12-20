# TP 8 : Spring @RestController

Le projet utilise le même modèle JPA et les mêmes données initiales pour comparer trois façons d’exposer le service.

| Lab | URL locale |
| --- | --- |
| JAX-RS et Jersey | `/jersey/banque/comptes` |
| Spring MVC | `/api/comptes` et `/swagger-ui.html` |
| Spring Data REST | `/data/comptes` et `/data/clients` |

Lancez `mvn test` puis `mvn spring-boot:run` pour écouter sur `127.0.0.1:8080`. Demandez `Accept: application/xml` à une URL Spring MVC ou Jersey pour voir la négociation XML. Essayez `/data/comptes?sort=solde,desc&page=0&size=1`, `/data/comptes/1?projection=resume` et `/data/comptes/search/byType?type=COURANT` pour Data REST.
