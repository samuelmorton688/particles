# Particules

Lancer : `mvn javafx:run`
Tests : `mvn test`

Espace = pause, Echap = quitter.

## Bords

J'ai choisi le rebond (comme la vidéo). J'ai aussi fait la version où la particule revient de l'autre côté (`EdgeBehavior.wrapAround()`), il faut juste changer la ligne dans `WorldFactory`.

## Classes

package model :
- `Vector` : vecteur 2D pour la position et la vitesse
- `Rgb` : une couleur, pour pas utiliser la Color de javafx dans le modèle
- `Particle` : une particule (position, vitesse, rayon, couleur), elle gère aussi le choc avec une autre
- `EdgeBehavior` : interface pour ce qui se passe au bord, les 2 versions sont des lambdas
- `World` : contient les particules et fait avancer la simulation avec `step(dt)`, gère aussi la pause
- `WorldFactory` : crée les 150 particules au départ, sans qu'elles se touchent

package view :
- `ParticlesApp` : la fenêtre plein écran, le clavier et l'AnimationTimer
- `WorldView` : canvas qui dessine les particules

## Choix

Le modèle ne connait pas javafx, donc on peut le tester sans fenêtre (c'est ce que font les tests).

`step` prend le temps écoulé en secondes, comme ça la vitesse reste 150 px/s peu importe les fps. Je limite dt à 0.05s au cas où ça lag.

Pour le choc : toutes les particules ont la même masse, donc elles échangent juste la partie de leur vitesse qui est dans l'axe entre les deux centres. Avant je les décolle un peu, sinon elles restent collées et rebondissent en boucle. Les bords sont gérés après les collisions parce qu'une collision peut pousser une particule un peu dehors.

J'ai fait une interface pour les bords plutôt qu'un boolean, comme ça on peut changer le comportement sans toucher à `World`.

Le `Random` est passé en paramètre pour pouvoir mettre une graine dans les tests.

Je compare toutes les paires (n²), pour 150 particules ça suffit.

## Tests

Dans `WorldTest` : les particules restent dans l'écran après 1000 pas, le choc (100,0) / (-40,0) qui échange les vitesses, la somme des carrés des vitesses qui change pas, le placement de départ, la pause, et les deux comportements de bord.
