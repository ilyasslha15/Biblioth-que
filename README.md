# Gestion d'une bibliothèque - Étape 1

1. Dans SQL Server : CREATE DATABASE Bibliotheque;
2. Mettre votre mot de passe dans src/main/resources/hibernate.properties
3. Ouvrir le dossier (pom.xml) dans IntelliJ et charger Maven
4. Lancer Main.java : les tables sont créées automatiquement

- entity/   : les tables
- dao/      : lecture et écriture (aucune règle métier)
- services/ : règles du prêt et du retour (début de l'étape 2)
