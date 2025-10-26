package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos una clase Apartamento Familiar
* public class ApartamentoFamiliar extends Departamento
* significa que hereda sus atributos y métodos, representando un tipo específico de
* departamento familiar.*/
public class ApartamentoFamiliar extends Departamento {

    /*
    * Esta línea define una constante PRECIO_M2 con valor 300.0, que se utiliza para calcular el
    * precio total del apartamento familiar por metro cuadrado.*/
    private static final double PRECIO_M2 = 300.0;

    /*
    * Este constructor de ApartamentoFamiliar inicializa los atributos heredados de
    * Departamento (id, area, direccion, numHabitaciones, numBanos y
    * valorAdministracion) sin agregar propiedades nuevas.
    * */
    public ApartamentoFamiliar(int id, int area, String direccion, int numHabitaciones, int numBanos, double valorAdministracion) {
        super(id, area, direccion, numHabitaciones, numBanos, valorAdministracion);
    }

    /*
    * Este metodo calcula el precio total del apartamento familiar multiplicando su área por la
    * constante PRECIO_M2.*/
    @Override
    public double calcularPrecio() {
        return area * PRECIO_M2;
    }
}
