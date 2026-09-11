# Cálculo $\lambda$

## Funciones

### Funciones Anónimas

Función No Ánonima de nombre $f$: $f(x, y) = x^{2} + y^{2}$

Función Anónima: $(x, y) \mapsto x^{2} + y^{2}$

### Funciones de un Solo Argumento

Todas las funciones tienen <u>un solo argumento</u>.

Si queremos que tenga dos argumentos $x, y$, necesitamos que una función de parametro $x$ <b>reciba una función de parametro</b> $y$, la cual va a operar con $x$ e $y$.
$$
\begin{align*}
(x, y) \mapsto x^{2} + y^{2} &\quad NO \\

(x) \mapsto (y \mapsto ( x^{2} + y^{2} ) )  &\quad SI
\end{align*}
$$

## Expresiones Lambda

Pueden ser variables, abstracciones o aplicaciones.

* Variables: son letras minúscula $x, y, z, \dots$

* Abstracciones $(\lambda x. M)$: función anónima de parametro $x$ que devuelve $M$ ($M$ no es necesariamente un número, si no una expresión).

* Aplicaciones $(F \ P)$: invocar a la función $F$ con parámetro $P$.

## Simplificaciones

1. Parentesis externos: eliminables `(M N) = M N`.

2. Aplicaciones: se asocian a izquierda `A B C D = ((A B) C) D`.

3. Abstracciones: por derecha $\lambda x. \lambda y. \lambda z. \lambda w.E = \lambda x.(\lambda y.(\lambda z.(\lambda w.E))) $

## Variables Libres y Ligadas

$x$ es variable ligada si aparece en el cuerpo de la función. En otro caso, es libre.

Ejemplo

$$
\lambda x. (\lambda y. (\lambda z. y w))
$$

$x$, $y$, $z$ ligadas. $w$ libre.

## Reducción $\beta$-redex de Orden Normal

Empieza desde la mas externa e izquierda. El encabezado $\lambda var$ desaparece despues de cda ejecucion.

Dos ejemplos:

``
((λx.(λf.(f x))) (λq.f)) (λa.a a)
``

Renombramos una variable para evitar confuciones:

``
(λx.(λf.(f x))) (λq.d) (λa.a a)
``

Variables libres: `d`; variables ligadas: `x`, `f`, `a`, `q`.

Remplazamos `(λq.d)` en `(λx.(λf.(f x))` (vuela λx):

``
λf.(f (λq.d)) (λa.a a)
``

(vuela λf) y aplicamos `(λa.a a)`:

``
(λa.a a) (λq.d) 
``

(vuela λa) y aplicamos `(λq.d)`:

``
(λq.d) (λq.d)
``

Como el cuerpo de la función es simplemente d (no contiene la variable q), el argumento se descarta por completo:

``
d
``

Otro mas:

``
((λx.λy.x y) (λa.a)) (λb.λc.b)
``
Acomodamos:
``
((λx.(λy.x y)) (λa.a)) (λb.(λc.b))
``

(vuela λx) y aplicamos `(λa.a)`:

``
(λy.(λa.a) y) (λb.(λc.b))
``

(vuela λy) y aplicamos `(λb.λc.b)`:

``
(λa.a) (λb.(λc.b))
``

(vuela λa) y aplicamos `(λb.(λc.b)`:

``
λb.(λc.b)
``

Otro:

```
(λf.(λx.f (x x)) (λx.f (x x))) (λy.z)
```

Renombramos variables y simplificamos:

```
???
```

Variables libres: r, z. Variables ligadas: f, x, t, y

Vuela `λf` Aplicamos `(λt.r (t t))`: 

```
(λx.(λt.r (t t) (x x))) (λy.z)
```

Ultimo:

```
(λx.x x) (λx.x x)
```

Otra:

`(((λx.(x x)) (λy.(y x))) w)`

Simplificamos:

`(λx.x x) (λy.y x) w`



