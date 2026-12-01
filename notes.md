 - **Event Sourcing** Enregistre chaque modification comme un evenement au lieu de stocker l'etat actuel. creant ainsi un historique complet des modifications de donnees. L'etat actuel peut etre reconstitue a tout momemt en rejouant ces evenement, ce qui permet de suivre l'evolution des donnees.
 >> Les evenements sont stockes sequentiellement dans un log, ce qui permet de restaurer l'etat du programme en rejouant ces evenements.
 *Exemple*
  - Dans un systeme bancaire, au lieu de ne conserver que le solde final du compte, chaque transaction est enregistree comme un evenement dans un Event Store

  ## Les composants de l'Event Sourcing
  1. Event: Des enregitrement permanents des changement d'etat du systeme contenant toutes les informations necessaires pour reconstituer l'etat du systeme
  2. Event Store: La base de donnees qui conserve le flux d'evenement dans l'ordre
  3. Agregat: Groupe logique d'objet de domaine lies qui traite les commande, applique la logique metier et genere des evenement.
  4. Commande: Requete emises par les clients du systemes pour effectuer des actions qui sont validees et traiter par des agregat
  5. Projection: les modeles de lecture crees a partir des flux d'evenement
  6. Event Bus: mecanisme qui distribue les evenements a tout application souhaite ou responsable sur le traitement

### CQRS
>> CQRS signifie Command Query Responsibility Segregation, c'est un design pattern architectural
> qui consiste a separer les operations d'ecriture(Command) de celles de lectures(Query)
> Dans une architecture CRUD classique, un meme modele et souvent une base de donnees servent a faire create, Read, Update et delete
> Cela fonctionne tres bien au debut, mais quand l'app grandit, la lecture a souvent besoin de jointures complexes, 
> et l'ecriture demande de verifier des regles metier strict
> 
> Avec CQRS, on devise ces deux reponsabilites.
>  - Cote lecture(READ - Product-Query-Microservice)
> Recoit les requetes Query(ex: GET / Fetch Products)
> Passe par controller -> Service -> Repository vers une DB dediee a la lecture
>  - Cote Ecriture(WRITE - Product-Commande-Microservice)
> Reçoit les Command (ex. : POST / Create Products, PUT / Update Products, DELETE / Delete Products).
> Passe par Controller -> Service -> Repository vers la DB d'écriture.