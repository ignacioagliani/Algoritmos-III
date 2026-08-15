% Sea la siguiente base de datos:

palabra(determinante, el).
palabra(determinante, un).
palabra(nucleo, pez).
palabra(nucleo, 'alfajor triple').
palabra(verbo, come).
palabra(verbo, compra).

oracion(Palabra1, Palabra2, Palabra3, Palabra4, Palabra5):-
   palabra(determinante, Palabra1),
   palabra(nucleo, Palabra2),
   palabra(verbo, Palabra3),
   palabra(determinante, Palabra4),
   palabra(nucleo, Palabra5).

% ¿Qué consulta hay que hacer para averiguar todas las oraciones posibles? Listar los resultados que generará Prolog en el orden esperado.

% Consulta: ?- oracion(X, Y, Z, V, W)
/*
X   Y   Z   V   W
el pez come el pez
el pez come el alfajor triple
el pez come un pez
el pez come un alfajor triple
el pez compra el pez
el pez compra el alfajor triple
el pez compra un pez
el pez compra un alfajor triple
el alfajor triple come el pez
el alfajor triple come el alfajor triple
el alfajor triple come un pez
el alfajor triple come un alfajor triple
el alfajor triple compra el pez
el alfajor triple compra el alfajor triple
el alfajor triple compra un pez
el alfajor triple compra un alfajor triple

un pez come el pez
un pez come el alfajor triple
un pez come un pez
un pez come un alfajor triple
un pez compra el pez
un pez compra el alfajor triple
un pez compra un pez
un pez compra un alfajor triple
un alfajor triple come el pez
un alfajor triple come el alfajor triple
un alfajor triple come un pez
un alfajor triple come un alfajor triple
un alfajor triple compra el pez
un alfajor triple compra el alfajor triple
un alfajor triple compra un pez
un alfajor triple compra un alfajor triple
*/