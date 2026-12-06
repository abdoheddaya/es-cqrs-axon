# Vérifications de cette adaptation

Vérifications exécutées le 6 décembre 2026 avec Java 21. Commande Maven : `mvnw.cmd -B -ntp test` dans chaque module (le wrapper fourni par un autre projet est utilisé pour le POM racine sans wrapper de ecom-ms-app).

## Résultats Maven

### root

- Résultat : échec / vérification bloquée.
- Cause identifiée : PostgreSQL attendu sur localhost:5432 est indisponible ; connexion refusée.
- Tests run: 1, Failures: 0, Errors: 1, Skipped: 0

```text
[ERROR] Tests run: 1, Failures: 0, Errors: 1, Skipped: 0, Time elapsed: 16.32 s <<< FAILURE! -- in io.github.abdoheddaya.demoescqrsaxon.DemoEsCqrsAxonApplicationTests
[ERROR] io.github.abdoheddaya.demoescqrsaxon.DemoEsCqrsAxonApplicationTests.contextLoads -- Time elapsed: 0.024 s <<< ERROR!
[ERROR] Errors:
[ERROR]   DemoEsCqrsAxonApplicationTests.contextLoads ╗ IllegalState Failed to load ApplicationContext for [WebMergedContextConfiguration@557f0a39 testClass = io.github.abdoheddaya.demoescqrsaxon.DemoEsCqrsAxonApplicationTests, locations = [], classes = [io.github.abdoheddaya.demoescqrsaxon.DemoEsCqrsAxonApplication], contextInitializerClasses = [], activeProfiles = [], propertySourceDescriptors = [], propertySourceProperties = ["org.springframework.boot.test.context.SpringBootTestContextBootstrapper=true"], contextCustomizers = [org.springframework.boot.web.server.context.SpringBootTestRandomPortContextCustomizer@3185fa6b, org.springframework.boot.test.context.PropertyMappingContextCustomizer@0, org.springframework.boot.test.context.filter.ExcludeFilterContextCustomizer@c7a975a, org.springframework.boot.test.json.DuplicateJsonObjectContextCustomizerFactory$DuplicateJsonObjectContextCustomizer@89c10b7, org.springframework.boot.test.autoconfigure.OnFailureConditionReportContextCustomizerFactory$OnFailureConditionReportContextCustomizer@55795845, org.springframework.test.context.support.DynamicPropertiesContextCustomizer@0, org.springframework.boot.webmvc.test.autoconfigure.WebDriverContextCustomizer@53ab0286, org.springframework.boot.test.context.SpringBootTestAnnotation@23115b67], resourceBasePath = "src/main/webapp", contextLoader = org.springframework.boot.test.context.SpringBootContextLoader, parent = null]
```

## Contrôles statiques et limites

- Cohérence des chemins et des espaces de noms Java, XML des POM, liens locaux Markdown et `git diff --check` : succès.
- Maven Wrapper et ses avis de tiers : inchangés.
- Historique d’origine conservé ; seules les modifications de cette adaptation sont attribuées au responsable du dépôt.
- Les dépendances externes, les versions de frameworks et la logique métier n’ont pas été mises à niveau dans le cadre de cette adaptation.
- `docker compose config --quiet` : succès ; avertissement de clé `version` obsolète pour Kafka.
- Le moteur Docker local est arrêté : aucun scénario fonctionnel complet avec conteneurs n’a été validé.
- Les captures historiques sont retirées de la version courante pour éviter la republication de données personnelles et de secrets de démonstration. Elles restent dans l’historique conservé ; révoquer tout identifiant réel qui y aurait figuré.
- Aucune licence de projet trouvée ni licence ajoutée : publication sur la base de l’autorisation déclarée.
- Le dépôt de destination ne présentait aucune référence Git avant l’import.
