#  Rapports sur les patterns

## Singleton

Un singleton est un pattern garantissant l'existence d'une instance unique de la classe


Dans le cas de GameConfiguration, cela permet d'assurer que les paramètres globaux du jeu comme la difficulté ou le
nombre de personnages dans une équipe soient uniques et uniformes.

## Factory 


Le pattern factory est utilisé pour déléguer la création des objets à des sous classes spécialisées
tout en garantissant une interface commune pour créer des objets de type Character.

## Prototype 

Le pattern protoype permet de construire des copies modifiables d'objets existants, 
ce qui permet de faciliter la création d'équipe en partant d'un patron et non pas de zéro

## Builder

Le pattern builder permet de séparer en plusieurs méthodes la construction d'un objet, ce qui permet de construire 
des objets complexes facilement. Dans notre cas, cela permet d'ajouter le nombre de personnages de notre choix à
l'équipe plus simplement.