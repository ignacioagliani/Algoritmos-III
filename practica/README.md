# Ejercicios Resueltos [Algunos Sacados de Algoritmos 1 de Essaya]

## Ejercicio 1 [De Algo I]

Implementar la clase TanqueAgua que recibe en su constructor la capacidad máxima de agua (en litros) que puede contener. La clase debe comportarse de la siguiente manera:

```python
>>> t = TanqueAgua(50)
>>> t.agregar_agua(20)
>>> t.sacar_agua(10)
>>> t.cantidad_agua()
10
>>> print(t)
Tanque con 10/50 litros de agua
>>> t.sacar_agua(15)
ValueError: No hay suficiente agua para retirar esa cantidad.
>>> t.agregar_agua(45)
ValueError: No hay espacio suficiente para esa cantidad de agua.
```

## Ejercicio 2 [De Algo I]

Implementar una clase Rectangulo que tenga los atributos ancho y alto.

La clase debe tener métodos para calcular el area(), el perimetro() y un método es_cuadrado() que devuelva True si el rectángulo es un cuadrado.

## Ejercicio 3 [De Algo I]

Implementar una clase Rifa que se pueda utilizar de la siguiente manera:

```python
>>> rifa = Rifa(500) # valor mínimo de un número: 500 pesos
>>> rifa.reservar('Alan', 400) # Alan intenta comprar un número pagando 400 pesos
ValueError: Monto insuficiente para reservar un número.
>>> rifa.reservar('Alan', 1000) # Alan compra un número pagando 1000 pesos
1
>>> rifa.reservar('Barbara', 2000)
2
>>> rifa.reservar('Grace', 1500)
3
>>> rifa.total_recaudado()
4500
>>> rifa.rifar() # Elige un número al azar entre los reservados
(2, 'Barbara')
```

Nota: la función random.randint(a, b) devuelve un número entero al azar entre a y b, ambos inclusive.
