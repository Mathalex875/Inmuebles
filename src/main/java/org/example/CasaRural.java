package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos un clase llamada Casa Rural,
* Esta línea declara la clase CasaRural como una subclase de Casa, lo que significa que
* hereda sus atributos y métodos, pero puede agregar o modificar comportamientos
* específicos para representar una casa ubicada en una zona rural.*/
public class CasaRural extends Casa {

    /*Estas líneas declaran tres atributos de la clase CasaRural: distanciaCapital, que indica
    * cuántos kilómetros hay hasta la capital; altitud, que representa la altura sobre el nivel
    * del mar; y Precio_M2, una constante que define el precio por metro cuadrado (200.0)
    * usado para calcular el valor del inmueble.*/
    private double distanciaCapital;
    private double altitud;
    private static final double Precio_M2 = 200.0;

    /*Este constructor de la clase CasaRural inicializa un objeto heredando los atributos de la
    * clase Casa (como id, area, dirección, numHabitaciones, numBanos y numPisos) y
    * además asigna los valores específicos de una casa rural: la distancia a la capital y la altitud
    * donde se encuentra ubicada.*/
   public CasaRural(int id, int area, String direccion, int numHabitaciones, int numBanos, int numPisos,double distanciaCapital, double altitud) {
       super(id, area, direccion, numHabitaciones, numBanos, numPisos);
       this.distanciaCapital = distanciaCapital;
       this.altitud = altitud;
   }

   /*Este metodo calcula el precio del inmueble
   multiplicando su área por el valor fijo del metro
   cuadrado.*/
   @Override
    public double calcularPrecio() {
       return area*Precio_M2;
   }

   /*Este metodo muestra la información general del inmueble y añade la distancia a la capital
   * y la altitud de la casa rural.*/
   @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Distancia a la capital:" + distanciaCapital+ "km");
        System.out.println("Altitud:"+altitud+ "m");

    }
}
