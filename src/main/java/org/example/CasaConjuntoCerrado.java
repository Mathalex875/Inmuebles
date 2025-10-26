package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos una clase llamada CasaConjuntoCerrado
* Esta línea declara la clase CasaConjuntoCerrado como una subclase de Casa, lo que
* significa que hereda sus atributos y métodos y representa una vivienda ubicada dentro de
* un conjunto residencial cerrado.*/
public class CasaConjuntoCerrado extends Casa{

    /*
    * Estas líneas declaran atributos específicos de CasaConjuntoCerrado: valorAdministracion
    * para el costo de mantenimiento, tienePiscina y tieneCamposDeportivos como
    * indicadores de las comodidades, y Precio_M2 como constante para calcular el precio por
    * metro cuadrado (350.0).
    * */
    private double valorAdministracion;
    private boolean tienePisina;
    private boolean tieneCamposDeportivos;
    private static final double Precio_M2 = 350.0;

    /*
    * Este constructor de CasaConjuntoCerrado inicializa los atributos heredados de Casa y
    * además asigna los valores específicos del conjunto cerrado: el valor de administración, si
    * tiene piscina y si cuenta con campos deportivos.*/
    CasaConjuntoCerrado(int id, int area, String direccion, int numHabitaciones, int numBanos, int numPisos, double valorAdministracion, boolean tienePisina, boolean tieneCamposDeportivos){
        super(id, area, direccion, numHabitaciones, numBanos, numPisos);
        this.valorAdministracion = valorAdministracion;
        this.tienePisina = tienePisina;
        this.tieneCamposDeportivos = tieneCamposDeportivos;
    }

    /*
    * Este metodo calcula el precio total de la casa en el conjunto cerrado multiplicando su área
    * por la constante Precio_M2.*/
    @Override
    public double calcularPrecio(){
        return area * Precio_M2;
    }

    /*
    * Este metodo muestra la información general de la casa usando super.imprimir() y luego
    * agrega detalles específicos del conjunto cerrado: el valor de administración, y si tiene
    * piscina o campos deportivos.*/
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Valor administracion; $" +  valorAdministracion);
        System.out.println("Piiscina: "+(tienePisina ? "Si" : "No"));
        System.out.println("Campos deportivos: "+(tieneCamposDeportivos ? "Si" : "No"));
    }
}
