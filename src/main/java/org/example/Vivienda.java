package org.example;
/*
* Autor: Alexis Gonzalez
* Fecha: 25/10/2025
* Creacion de clase Viviendad utilizamos abstrad en java para definir
* clases o metodos que sirve como modelo o basa para otras clases*/
public abstract class Vivienda extends Inmueble {
/*utilizamos protected para la
clase Vivienda tiene subclases como Casa,
Departamento, CasaRural, ApartamentoFamiliar, etc. */
    protected int numHabitaciones;
    protected int numBanos;


    /*Utilizamos un constructor que
    sirve para inicializar los atributos
    * de un objeto cuando se crea*/
    public Vivienda(int id, int area, String direccion, int numHabitaciones, int numBanos) {
        super(id, area, direccion);

        /*this se refiere al objeto actual de la
        * clase Vivienda, asi se guarda los valores recibidos en sus
        * variables internas*/
        this.numHabitaciones = numHabitaciones;
        this.numBanos = numBanos;
    }

    /*Ese metodo imprimir() sirve para mostrar
    por pantalla toda la información del inmueble.
    La palabra @Override indica que está sobrescribiendo
    (redefiniendo) un metodo que viene de la
    clase padre. Dentro del metodo, se usan los atributos
   del objeto (id, area, direccion, etc.) y el metodo
   calcularPrecio() para imprimir de forma detallada
   los datos del inmueble actual.*/

    @Override
    public void imprimir(){
        System.out.println("ID: "+ id);
        System.out.println("Tipo: " + this.getClass().getSimpleName());
        System.out.println("Area: "+ area + "m2");
        System.out.println("Direccion: "+ direccion);
        System.out.println("Numero de Habitaciones: "+ numHabitaciones);
        System.out.println("Numero de Baños: "+ numBanos);
        System.out.println("Precio de compra: R$" + calcularPrecio());
    }
}
