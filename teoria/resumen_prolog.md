# Prolog

## Hecho

```prolog
padre(homero, bart).
```

## Regla

Ejemplo: 

```prolog
hermanos(X, Y) :- padre(P, X), padre(P, Y),
                  madre(M, X), madre(M, Y),
                  X \= Y.
```

## Consulta

```prolog
?- 
```

## Comentarios

```prolog
% de una linea

/*
de
varias
*/
```

## Listas

```prolog
[1, 2, 3]
[H|T] % Lista con cabeza (primer elemento) y cola (el resto de los elementos)
[H|T] -> H = 1, T = [2, 3]
```

## Relaciones

*Unificar*: comparar dos terminos para ver si son iguales.

```prolog
A \= B % A es diferente a B.
A == B % A es identico a B.

R #= 2 + 3 % R unifica con 5.
```

## Arboles de Busqueda

Muestra el proceso de resolución de Prolog.

<img src="abprolog.png">

Prolog resuelve desde el "primero" al "ultimo".

## Otra cosa

No se si está bien dicho esto, pero es la manera que encuentro de decirlo: las variables tienen alzance solo dentro de la linea que se está escribiendo.

Por ejemplo, una regla para encontrar el ultimo elemento en una lista es:

```prolog
ultimo([X], X).                           % Acá solo vive X
ultimo([_|T], Y) :- ultimo(T, Y).         % Y acá solo T e Y
```
