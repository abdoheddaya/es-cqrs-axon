# Vérifications après corrections

Vérifications exécutées le 6 décembre 2026 avec Java 21, Node.js 22 et Docker Desktop démarré.

## Corrections

Profil de test H2 isolé sans connexion à Axon Server ; configuration PostgreSQL/Axon de développement conservée.

## Tests Maven

Commande : `mvnw.cmd -B -ntp test`, exécutée dans chaque module.

| Module | Résultat | Tests |
|---|---|---|
| root | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |

## Vérifications avec services réels

- PostgreSQL + Axon Server: account creation, credit, debit and asynchronous query projection verified

Les conteneurs de vérification sont isolés des projets existants. Ports utilisés : PostgreSQL 15432, MySQL 13306, Axon 18124/18024, Kafka 19092, Keycloak 18080. Les applications sont lancées avec des surcharges locales de ports et de connexions ; les bases existantes ne sont pas modifiées.

## Portée et limites

Les tests autonomes ne remplacent pas les scénarios avec services réels. Les scénarios ci-dessus sont des tests de bon fonctionnement ciblés, pas une validation exhaustive de tous les cas métier, de la charge ni du déploiement en production. Aucun test navigateur de bout en bout n’a été exécuté.

Historique d’origine conservé sur la branche d’archive ; avis tiers conservés. Aucune licence nouvelle ajoutée. Les identifiants du realm Keycloak importé sont des données publiques de démonstration locale, jamais à réutiliser en production. Les anciennes captures restent dans l’historique ; révoquer tout secret réel qui y aurait figuré.

## Nouvel import de main

La branche principale utilise désormais deux nouveaux commits d'import et de documentation. L'ancien historique est intégralement conservé sur [archive/history-before-import-20261206215103](https://github.com/abdoheddaya/es-cqrs-axon/tree/archive/history-before-import-20261206215103), au commit `000bc434548a40d006aa0bd32897d89aaf2b80b7`. Ce changement ne modifie pas le code validé ci-dessus et ne réattribue aucun ancien commit.
