# AccessCan
 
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


 ## Ressources et URI
 
L'interface suit le niveau 2 du modèle de maturité de Richardson : des ressources nommées, des verbes HTTP employés selon leur sens et des codes de statut qui portent le résultat.
 
Accès : **P** public, **C** contributeur connecté, **M** modérateur, **A** administrateur.
 
### Arbre des ressources
 
```
/
├── etablissements                    ?q=  recherche   ·   ?bbox=  carte
│   └── {siret}
│       └── signalement
│           └── brouillon
├── employeurs
│   └── {siren}
├── reponses
│   └── {id}
│       └── decision
├── alertes
│   └── {id}
│       └── decision
├── comptes
├── compte
│   └── mot-de-passe
├── verifications
│   └── {jeton}
├── reinitialisations
│   └── {jeton}
├── session
├── statistiques
└── methodologie · mentions-legales · accessibilite · recours · confidentialite
```
 
### Opérations
 
| Ressource | Méthode | Effet | Accès | Réponses |
|---|---|---|---|---|
| `/` | `GET` | Accueil avec la carte | P | 200 |
| `/etablissements?q=` | `GET` | Recherche par nom ou ville | P | 200 |
| `/etablissements?bbox=` | `GET` | Positions en GeoJSON pour la carte | P | 200 |
| `/etablissements/{siret}` | `GET` | Fiche, indicateurs, réponses publiées | P | 200, 404 |
| `/etablissements/{siret}/signalement` | `GET` | Mon signalement sur cet établissement | C | 200, 404 |
| `/etablissements/{siret}/signalement` | `PUT` | Envoi : crée ou remplace | C | 201, 200, 422 |
| `/etablissements/{siret}/signalement` | `DELETE` | Retrait de mon signalement | C | 204 |
| `/etablissements/{siret}/signalement/brouillon?etape=` | `GET` | Questionnaire en cours | C | 200 |
| `/etablissements/{siret}/signalement/brouillon` | `PATCH` | Enregistre une étape | C | 200, 422 |
| `/employeurs/{siren}` | `GET` | Établissements d'un même employeur | P | 200, 404 |
| `/reponses` | `POST` | Demande de réponse d'un employeur | P | 201, 422 |
| `/reponses?statut=` | `GET` | Réponses à relire | M | 200 |
| `/reponses/{id}` | `GET` | Réponse et indicateur visé | M | 200, 404 |
| `/reponses/{id}/decision` | `PUT` | Décision motivée, statut de la réponse mis à jour | M | 201, 409 |
| `/alertes` | `POST` | Alerte sur un contenu | P | 201, 422 |
| `/alertes?statut=` | `GET` | Alertes reçues | M | 200 |
| `/alertes/{id}` | `GET` | Alerte et contenu visé | M | 200, 404 |
| `/alertes/{id}/decision` | `PUT` | Décision motivée, statut de l'alerte mis à jour | M | 201, 409 |
| `/comptes` | `POST` | Création du compte, envoi du lien de vérification | P | 202 |
| `/compte` | `GET` | Mon compte et mes signalements | C | 200 |
| `/compte` | `DELETE` | Suppression du compte | C | 204 |
| `/compte/mot-de-passe` | `PUT` | Changement du mot de passe | C | 204, 422 |
| `/verifications/{jeton}` | `GET` | Page de confirmation de l'adresse | P | 200, 404 |
| `/verifications/{jeton}` | `PUT` | Confirmation de l'adresse | P | 204, 404 |
| `/reinitialisations` | `POST` | Demande d'un lien de réinitialisation | P | 202 |
| `/reinitialisations/{jeton}` | `GET` | Formulaire du nouveau mot de passe | P | 200, 404 |
| `/reinitialisations/{jeton}` | `PUT` | Nouveau mot de passe | P | 204, 404, 422 |
| `/session` | `POST` | Connexion par adresse e-mail | P | 204, 401, 429 |
| `/session` | `DELETE` | Déconnexion | C | 204 |
| `/statistiques` | `GET` | Export agrégé | A | 200 |
| `/methodologie`, `/mentions-legales`, `/accessibilite`, `/recours`, `/confidentialite` | `GET` | Pages publiques | P | 200 |
 
### Pages de formulaire
 
Vues HTML sans effet, qui préparent une requête. Ce ne sont pas des ressources.
 
| Page | Prépare |
|---|---|
| `/comptes/nouveau` | `POST /comptes` |
| `/session/nouvelle` | `POST /session` |
| `/reinitialisations/nouvelle` | `POST /reinitialisations` |
| `/reponses/nouvelle?indicateur={id}` | `POST /reponses` |
| `/alertes/nouvelle?contenu={type}-{id}` | `POST /alertes` |
 
