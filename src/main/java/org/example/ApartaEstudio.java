package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos una clase ApartaEstudio
* Esta línea declara la clase ApartaEstudio como subclase de Departamento, heredando sus
* atributos y métodos, y representando un tipo específico de departamento más pequeño o
* de un solo ambiente.*/
public class ApartaEstudio extends Departamento{

    /*
    * Esta línea define una constante PRECIO_M2 con valor 200.0, que se utiliza para calcular el
    * precio total del apartaestudio por metro cuadrado.*/
    private static final double PRECIO_M2 = 200.0;

    /*
    * Este constructor de ApartaEstudio inicializa los atributos heredados de Departamento,
    * asignando siempre 1 habitación y 1 baño, además del valor de administración, sin usar los
    * parámetros i y v que parecen innecesarios.*/
    public ApartaEstudio(int id, int area, String direccion, double valorAdministracion, int i, double v) {
        super(id, area, direccion, 1, 1, valorAdministracion);
    }

    /*
    * Este metodo calcula el precio total del apartaestudio multiplicando su área por la
    * constante PRECIO_M2.*/
    @Override
    public double calcularPrecio() {
        return area * PRECIO_M2;
    }

}
