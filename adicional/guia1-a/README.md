# Consigna

Sistema simple de empleados con cálculo de sueldo polimórfico:

## Clase abstracta Empleado:

* atributos String nombre y double sueldoBase

* constructor que reciba ambos

* método abstracto double calcularSueldo()

* método mostrarRecibo() que imprima nombre y el sueldo calculado (usando calcularSueldo())

## Clase EmpleadoFijo
que extienda Empleado:

* no tiene atributos extra

* calcularSueldo() devuelve directamente sueldoBase

## Clase EmpleadoPorComision
que extienda Empleado:

* atributos double ventas y double porcentajeComision (ej: 0.10 para 10%)
* calcularSueldo() devuelve sueldoBase + (ventas * porcentajeComision)

En el main, creá un ArrayList<Empleado>, agregá instancias de ambos tipos, y recorré la lista llamando a mostrarRecibo() 
para ver el polimorfismo en acción.
