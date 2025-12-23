#  Rapports sur les patterns de conception

## Singleton

Un "singleton" est un pattern garantissant l'existence d'une instance unique de la classe

Dans le cas de GameConfiguration, cela permet d'assurer que les paramètres globaux du jeu comme la difficulté ou le
nombre de personnages dans une équipe soient uniques et uniformes.

## Factory 


Le pattern "factory" est utilisé pour déléguer la création des objets à des sous classes spécialisées
tout en garantissant une interface commune pour créer des objets de type Character.

## Prototype 

Le pattern "protoype" permet de construire des copies modifiables d'objets existants, 
ce qui permet de faciliter la création d'équipe en partant d'un patron et non pas de zéro

## Builder

Le pattern "builder" permet de séparer en plusieurs méthodes la construction d'un objet, ce qui permet de construire 
des objets complexes facilement. Dans notre cas, cela permet d'ajouter le nombre de personnages de notre choix à
l'équipe plus simplement.

## Visitor 

Le pattern "visitor" permet d'ajouter de nouvelles opérations (dans notre cas, modifier les points de vie, les 
statistiques, la stratégie, etc, du personnage) sans pour autant modifier la classe GameCharacter et extensions.

## Strategy

Les patterns "strategy" permettent de définir certaines actions ou paramètres sans modifier la classe GameCharacter à 
chaque nouvelle stratégie.

Dans notre cas, on peut modifier l'attaque ou les dégâts subis par un personnage sans modifier le calcul pour chaque 
strategies.

## Observer 

Le pattern "observer" permet de prévenir les bons objets des changements qui les concernent, cela permet d'éviter les 
questionnements à répétition tout en envoyant l'information qu'aux patterns abonnés au store.

Pour le rpg, on peut ainsi vérifier l'état de nos joueurs (vie et experience)

## Decorator

Le pattern "decorator" permet de modifier temporairement les methodes et les attributs d'une classe ou d'en ajouter de 
nouvelles pour modifier le comportement de l'objet. 

C'est très intéressant dans le rpg pour ajouter des modificateurs temporaires aux personnages (équipements => armure, 
états temporaires => invincibilité).
