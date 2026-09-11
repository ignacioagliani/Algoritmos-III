hoja(valor).
arbol(b1, b2).

espejar(hoja(A),hoja(A)).

espejar(arbol(I,D), arbol(X,Y)) :-
    espejar(I,Y),
    espejar(D,X).
