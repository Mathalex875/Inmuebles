package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos una clase llamada CasaIndenpendiente,
* Esta línea declara la clase CasaIndependiente como una subclase de Casa, lo que
* significa que hereda sus atributos y métodos, pero representa una vivienda independiente,
* sin formar parte de un conjunto o edificio.*/
public class CasaIndependiente extends Casa{

    /*Esta línea define una constante Precio_M2 con valor 400.0, que se usa para calcular el
    * precio total de la casa independiente por metro cuadrado.*/
    private static final double Precio_M2 = 400.0;

    /*Este constructor de CasaIndependiente inicializa un objeto usando el constructor de la
    * clase Casa, heredando atributos como id, area, direccion, número de habitaciones,
    * baños y pisos, sin agregar propiedades nuevas.*/
    public CasaIndependiente(int id, int area, String direccion, int numHabitacion, int numBanos, int numPisos) {
        super(id, area, direccion, numHabitacion, numBanos, numPisos);
    }

    /*Este metodo calcula el precio de la casa independiente multiplicando su área por el precio
    * por metro cuadrado definido en la constante Precio_M2.*/
    @Override
    public double calcularPrecio() {
        return area * Precio_M2;
    }

}
