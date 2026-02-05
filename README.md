# Tecost Prep — Java Web (JSF + PrimeFaces + JPA/Hibernate + SQL)
> Projet d’apprentissage structuré (research log) pour me préparer à un poste Junior Java EE / JSF / Hibernate / SQL.

---

## 1) Objectif du dépôt

Je me prépare à un poste qui demande **Java EE, JSF, Hibernate (JPA) et SQL**.
Même si je n’ai pas encore d’expérience professionnelle sur ce stack, je veux arriver à l’entretien avec :

- une compréhension claire de l’écosystème **Java Web / enterprise**,
- un mini-projet web fonctionnel (CRUD) proche du contexte métier,
- une démarche d’ingénierie sérieuse : séparation des couches, transactions, SQL, documentation,
- un “research log” prouvant une montée en compétence concrète (pas juste un tutoriel copié-collé).

---

## 2) Résultat attendu (à la fin du projet)

Une application web simple **Patients & Appointments** :

- UI : **JSF + PrimeFaces**
- Persistence : **JPA (Hibernate)**
- DB : **PostgreSQL**
- Architecture : **Web Bean → Service → Repository → DB**
- Fonctionnalités : CRUD Patients + CRUD Appointments (liés à un patient)
- Qualité : validations, messages d’erreur propres, logging, README, et quelques tests
- Déploiement : empaqueté en **WAR** (modèle Java Web)

---

## 3) Pourquoi ces choix (mode “apprentissage + entreprise”)

- **PostgreSQL** : DB très fréquente en entreprise, bonne base SQL (transactions, index, contraintes).
- **Docker Compose** : reproductible, évite la configuration locale “fragile”.
- **WAR packaging** : standard Java Web (prêt pour serveur d’applications).
- **JSF + PrimeFaces** : stack classique “enterprise” orienté composants UI.
- **JPA/Hibernate** : ORM standard, indispensable à maîtriser (relations, transactions, performance).

> Note : le poste mentionne JSF, pas JSP. JSP est plus ancien ; JSF est un framework server-side component-based.

---

## 4) Pré-requis

- **Docker** (et Docker Compose)
- **JDK 17** (ou 11 si nécessaire, mais ce repo est configuré en 17)
- **Maven 3+**
- Git

Vérification rapide :
```bash
java -version
mvn -v
docker --version
docker compose version
