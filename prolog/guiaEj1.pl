/*
Sea la siguiente base de datos:
*/

mago(ron).
mago(X) :- tieneEscoba(X), tieneVarita(X).

tieneVarita(harry).
juegaQuidditch(harry).
tieneEscoba(X) :- juegaQuidditch(X).

/*
Cómo responde Prolog a las siguientes consultas? Dibujar en cada caso el árbol de búsqueda.

a- ?- mago(ron).
b- ?- bruja(ron).
c- ?- mago(hermione).
d- ?- bruja(hermione).
e- ?- mago(harry).
f- ?- mago(Y).
g- ?- bruja(Y).
*/

/*
a- true
b- error: no existe bruja
c- error: no existe hermione
d- error: no existe bruja ni hermione.
e- true. Para que sea mago, debe tener escoba y varita y los tiene.
f-
Y = rom
Y = harry

g- error: no existe bruja.
*/
