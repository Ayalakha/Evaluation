# Évaluation Hibernate / JPA : 3 exercices

Chaque exercice est un projet Maven indépendant (Java 8, Hibernate 5.6, MySQL).

| Dossier | Sujet | Base MySQL |
|---|---|---|
| `exercice1-gestion-stock` | Stock d'un magasin informatique | `gestion_stock` |
| `exercice2-gestion-projets` | Suivi du temps passé sur les projets | `gestion_projets` |
| `exercice3-etat-civil` | Citoyens et mariages | `etat_civil` |

## Configuration

Dans `src/main/resources/application.properties` de chaque projet, indiquez votre
utilisateur et votre mot de passe MySQL (`hibernate.connection.username` / `password`).
La base est créée automatiquement (`createDatabaseIfNotExist=true`).

`hibernate.hbm2ddl.auto=create` : les tables sont régénérées à chaque lancement, donc
chaque programme de test part d'une base vide. Mettez `update` pour conserver les données.

## Lancer les programmes de test

Démarrez MySQL, puis depuis le dossier d'un exercice :

```
mvn compile exec:java -Dexec.mainClass=ma.projet.test.<NomDeLaClasse>
```

- Exercice 1 : `TestProduitService` (méthodes demandées), `TestCategorieService`,
  `TestCommandeService`, `TestLigneCommandeService`
- Exercice 2 : `TestProjetService` (affichage des tâches réalisées), `TestEmployeService`,
  `TestTacheService`, `TestEmployeTacheService`
- Exercice 3 : `Test` (le scénario complet de l'énoncé)

## Organisation commune

- `ma.projet.dao.IDao<T>` : `create`, `update`, `delete`, `findById`, `findAll`
- `ma.projet.service.AbstractService<T>` : implémentation commune de `IDao` (session et
  transaction). Chaque service hérite de cette classe et ajoute ses méthodes métier.
- `ma.projet.util.HibernateUtil` : construit la `SessionFactory` à partir de `application.properties`
- `ma.projet.util.DateUtil` : création et formatage des dates (`14 Mars 2013`, `10/02/2013`)
