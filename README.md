# helpAcess
 
## Présentation
 
Le projet accessLibre permet de récolter les avis des utilisateurs concernant l'accessibilité des lieux de travails pour les personnes handicappées.
 
## Architecture
 
L'API, codée en framework Spring, sera appelée par le reverse proxy Caddy, a partir d'une requête du navigateur et rendra des templates codées en Thymeleaf. Les templates seront conçus pour être désignés en mobile first, mais une application mobile n'est pour l'instant pas prévue.
 
## Fonctionnalités
 
L'API permettra de créer un compte utilisateur et de lui permettre de se connecter, un utilisateur ainsi connecté pourra ajouter un signalement sur la fiche d'une entreprise, le signalement ainsi créé pourra être contesté par un employeur, et affichera ainsi la réponse des employeurs. Un Job Runner sera aussi paramétré pour lancer un import, une fois par mois, de la base de donnée publique des entreprises via l'API publique SIRENE.
 
## Données
 
Les données principales sont donc : les utilisateurs, les établissements, qui sont les entités auxquelles seront apposées les signalements, les employeurs, une entité pouvant englober plusieurs établissements. Chaque établissement disposant d'un numéro de SIRET, et chaque employeur d'un numéro SIRENE. On trouvera donc l'entité signalement, qui sera elle-même construite à partir d'un utilisateur, d'un établissement ainsi que d'un questionnaire, versionné en Json dans la base de donnée.
 
## Règle de gestion
 
Chaque utilisateur ne pourra créer qu'un seul signalement par établissement, ou devra accepter de supprimer son ancien signelement.
 
---
 
## Objectif du projet
 
Le projet AccessCan à pour but de proposer une base de donnée collaborative sur l'accessibilité des entreprises au vu de la loi française, Les utilisateurs sont invités à remplir un questionnaire permettant de renseigner les potentiels manquements en terme d'accessibilité, et les potentiels manquements à la loi qu'il sont pu constater. L'application se servant ensuite de ces questionnaires pour construire des indicateurs. Trois signalements indiquant le manque d'un accès PMR feront donc apparaitre sur la fiche de l'établissement un indicateur signalant que cette entreprise n'assure pas l'accessibilité des lieux aux personnes à mobilité réduite. Le site appelle l'API publique AccessLibre afin d'afficher les recommandations de l'état concernant les indicateurs relevés.

## CLI

un environement de dev et un environement de prod

lancer le projet en dev :

``docker compose up --build --watch``

lancer le projet en prod (aucun port publié, le network du reverse-proxy sera utilisé en prod) :

``docker compose -f compose.yaml up --build -d``

lancer le projet en prod avec prod publiée :

``docker compose -f compose.yaml run --rm --publish 8080:8080 app``



---

# Gestion des versions et déploiement

| Projet | Plateforme de signalement de l'accessibilité des employeurs |
|---|---|
| **Client** | Collectif Seuil |
| **Version** | 0.1 du 08/12/2026 |
| **Auteur** | Leo, chef de projet |
| **Documents liés** | Architecture logicielle (décisions D6 et D7), outil de suivi du projet |

## Synthèse

Le code de la plateforme est conservé dans un dépôt Git hébergé sur GitHub. La branche principale est toujours prête à être déployée : chaque modification y arrive par une pull request, depuis une branche courte liée à un ticket, et chaque version mise en production porte une étiquette. Ce fonctionnement suit le déploiement prévu dans l'architecture : l'environnement de développement est mis à jour à chaque fusion, la production à partir d'une version étiquetée.

## 1. Objectif

Ce document fixe les règles de gestion des branches, des messages de commit, des fusions et des versions, pour que chaque modification du code soit tracée et reliée à un ticket du projet. Il sera complété par l'historique des versions publiées et par le déroulé du déploiement progressif.

## 2. Modèle de branches

| Modèle | Principe | Décision |
|---|---|---|
| GitHub Flow | Une branche principale, une branche courte par ticket, fusion par pull request | Retenu : correspond au déploiement continu de la décision D7 et à une petite équipe |
| Git Flow | Branches develop, release et hotfix en plus de la branche principale | Écarté : la branche develop ferait doublon avec l'environnement de développement et ajouterait des fusions |
| Travail direct sur la branche principale | Aucune branche de travail | Écarté : aucune vérification avant que le code arrive sur la branche déployée |

## 3. Branches de travail

Chaque ticket a sa branche, créée depuis la branche principale et nommée type/numéro-sujet. Une branche vit quelques jours au plus et elle est supprimée après la fusion. Comme deux tickets au plus sont en cours en même temps, deux branches au plus sont ouvertes.

| Type | Usage | Exemple |
|---|---|---|
| feat | Fonctionnalité ou user story | feat/31-recherche-employeur |
| fix | Correction d'un bogue | fix/42-fiche-sans-indicateur |
| chore | Outillage, dépendances, configuration | chore/24-integration-continue |
| docs | Documentation du dépôt | docs/23-readme |

## 4. Messages de commit

Les messages suivent la convention Conventional Commits : le type de la branche, deux points, puis une description courte à l'infinitif ou au présent, par exemple « feat: ajoute la recherche par nom » ou « fix: corrige le seuil de publication ». L'historique se lit ainsi par nature de changement, et la liste des changements d'une version peut en être tirée.

## 5. Pull requests et fusion

Toute modification de la branche principale passe par une pull request. Sa description cite le ticket avec « Refs #numéro », qui relie la pull request au ticket sans le fermer : le ticket est fermé à la main une fois les heures saisies au relevé, selon la définition de « terminé » de l'outil de suivi. À partir de la mise en place de l'intégration continue, la fusion n'est possible que si le pipeline passe. La fusion se fait par squash, ce qui laisse un seul commit par ticket sur la branche principale, puis la branche de travail est supprimée automatiquement.

## 6. Protection de la branche principale

La branche principale est protégée par un ruleset GitHub.

| Règle | Effet |
|---|---|
| Pull request obligatoire | Aucune modification directe de la branche principale |
| Fusion par squash uniquement | Un commit par ticket dans l'historique |
| Historique linéaire | Aucun commit de fusion |
| Force push et suppression interdits | L'historique de la branche principale n'est jamais réécrit |
| Aucun contournement autorisé | Les règles s'appliquent aussi aux administrateurs du dépôt |
| Vérifications de l'intégration continue | Fusion bloquée si le pipeline échoue, règle ajoutée avec l'intégration continue |

## 7. Versions et mises en production

Les versions suivent le versionnage sémantique, sous la forme majeure.mineure.correctif. Les versions restent en 0.x jusqu'à la version pilote, qui sera la 1.0.0. Une étiquette vX.Y.Z posée sur la branche principale déclenche la mise en production (décision D7). Une correction urgente suit le même chemin qu'un autre changement : branche fix, pull request, fusion, puis nouvelle étiquette de correctif.

| Partie | Augmentée quand | Exemple |
|---|---|---|
| Majeure | Version pilote, puis changement incompatible avec la version précédente | v0.9.0 vers v1.0.0 |
| Mineure | Nouvelle fonctionnalité | v0.2.0 vers v0.3.0 |
| Correctif | Correction sans nouvelle fonctionnalité | v0.3.0 vers v0.3.1 |

---

## Ressources et URI

L'interface suit le niveau 2 du modèle de maturité de Richardson : des ressources nommées, des verbes HTTP employés selon leur sens et des codes de statut qui portent le résultat.

Accès : **P** public, **C** contributeur connecté, **M** modérateur, **A** administrateur.

### Arbre des ressources

<img width="1299" height="736" alt="resource-tree" src="https://github.com/user-attachments/assets/0f0564af-ff87-4fd4-a79e-3c87ab97d642" />

### Opérations

| Ressource | Méthode | Effet | Accès | Réponses |
|---|---|---|---|---|
| `/` | `GET` | Accueil avec la carte | P | 200 |
| `/establishments?q=` | `GET` | Recherche par nom ou ville | P | 200 |
| `/establishments?bbox=` | `GET` | Positions en GeoJSON pour la carte | P | 200 |
| `/establishments/{siret}` | `GET` | Fiche, indicateurs, réponses publiées | P | 200, 404 |
| `/establishments/{siret}/report` | `GET` | Mon signalement sur cet établissement | C | 200, 404 |
| `/establishments/{siret}/report` | `PUT` | Envoi : crée ou remplace | C | 201, 200, 422 |
| `/establishments/{siret}/report` | `DELETE` | Retrait de mon signalement | C | 204 |
| `/establishments/{siret}/report/draft?step=` | `GET` | Questionnaire en cours | C | 200 |
| `/establishments/{siret}/report/draft` | `PATCH` | Enregistre une étape | C | 200, 422 |
| `/employers/{siren}` | `GET` | Établissements d'un même employeur | P | 200, 404 |
| `/responses` | `POST` | Demande de réponse d'un employeur | P | 201, 422 |
| `/responses?status=` | `GET` | Réponses à relire | M | 200 |
| `/responses/{id}` | `GET` | Réponse et indicateur visé | M | 200, 404 |
| `/responses/{id}/decision` | `PUT` | Décision motivée, statut de la réponse mis à jour | M | 201, 409 |
| `/flags` | `POST` | Alerte sur un contenu | P | 201, 422 |
| `/flags?status=` | `GET` | Alertes reçues | M | 200 |
| `/flags/{id}` | `GET` | Alerte et contenu visé | M | 200, 404 |
| `/flags/{id}/decision` | `PUT` | Décision motivée, statut de l'alerte mis à jour | M | 201, 409 |
| `/accounts` | `POST` | Création du compte, envoi du lien de vérification | P | 202 |
| `/accounts/me` | `GET` | Mon compte et mes signalements | C | 200 |
| `/accounts/me` | `DELETE` | Suppression du compte | C | 204 |
| `/accounts/me/password` | `PUT` | Changement du mot de passe | C | 204, 422 |
| `/email-verifications/{token}` | `GET` | Page de confirmation de l'adresse | P | 200, 404 |
| `/email-verifications/{token}` | `PUT` | Confirmation de l'adresse | P | 204, 404 |
| `/password-resets` | `POST` | Demande d'un lien de réinitialisation | P | 202 |
| `/password-resets/{token}` | `GET` | Formulaire du nouveau mot de passe | P | 200, 404 |
| `/password-resets/{token}` | `PUT` | Nouveau mot de passe | P | 204, 404, 422 |
| `/session` | `POST` | Connexion par adresse e-mail | P | 204, 401, 429 |
| `/session` | `DELETE` | Déconnexion | C | 204 |
| `/statistics` | `GET` | Export agrégé | A | 200 |
| `/methodology`, `/legal-notice`, `/accessibility`, `/recourse`, `/privacy` | `GET` | Pages publiques | P | 200 |

### Pages de formulaire

Vues HTML sans effet, qui préparent une requête. Ce ne sont pas des ressources.

| Page | Prépare |
|---|---|
| `/accounts/new` | `POST /accounts` |
| `/session/new` | `POST /session` |
| `/password-resets/new` | `POST /password-resets` |
| `/responses/new?indicator={id}` | `POST /responses` |
| `/flags/new?content={type}-{id}` | `POST /flags` |

 
