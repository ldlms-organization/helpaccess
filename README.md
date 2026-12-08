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
 
