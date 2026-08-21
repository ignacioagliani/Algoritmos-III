palabra("astante").
palabra("astoria").
palabra("baratto").
palabra("cobalto").
palabra("pistola").
palabra("statale").

% string_chars(Cadena, Lista) -> Transforma cadena en lista para acceder a indices.
% nth0(NumeroIndice, ListaCaracteres, Letra) -> Obtiene Letra de posicion NumeroIndice (arrancando en 0) de la lista de caracteres.

coincide_letra_palabras(Hi, Vi, IdxH, IdxV, Letra) :- string_chars(Hi, CaracteresH), 
                                                      string_chars(Vi, CaracteresV),
                                                      nth0(IdxH, CaracteresH, Letra),
                                                      nth0(IdxV, CaracteresV, Letra).

% H1, H2, H3, V1, V2, V3 son palabras de la base de datos.
% H1 != V1, H2 != V2, H3 != V3,
% Checkeo coincidencias en posiciones donde letra de ambas palabras deben coincidir. 

crucigrama(H1, H2, H3, V1, V2, V3) :- palabra(H1),palabra(H2),palabra(H3),palabra(V1),palabra(V2),palabra(V3),
    								  H1 \= V1, H2 \= V2, H3 \= V3,
                                      coincide_letra_palabras(H1, V1, 1, 1, _),
                                      coincide_letra_palabras(H1, V2, 3, 1, _),
                                      coincide_letra_palabras(H1, V3, 5, 1, _),
                                      coincide_letra_palabras(H2, V1, 1, 3, _),
                                      coincide_letra_palabras(H2, V2, 3, 3, _),
                                      coincide_letra_palabras(H2, V3, 5, 3, _),
                                      coincide_letra_palabras(H3, V1, 1, 5, _),
                                      coincide_letra_palabras(H3, V2, 3, 5, _),
                                      coincide_letra_palabras(H3, V3, 5, 5, _).

% Consulta: ?- crucigrama(H1, H2, H3, V1, V2, V3)
