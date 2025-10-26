package org.example;
/*
*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos una clase llamada Casa,
* public abstract class Casa extends Vivienda{
* que no se pueden crear objetos directos de Casa y sirve como base para tipos específicos
* de casas.*/
public abstract class Casa extends Vivienda{

    /*
    * Esta línea declara un atributo protegido numPisos que indica la cantidad de pisos que
    * tiene la casa, accesible directamente por las subclases.*/
    protected int numPisos;

    /*
    * Este constructor de la clase Casa inicializa los atributos heredados de Vivienda (id,
    * area, direccion, numHabitaciones, numBanos) y además asigna el número de pisos
    * específicos de la casa.*/
    public Casa(int id, int area, String direccion, int numHabitaciones, int numBanos, int numPisos){
        super(id, area, direccion, numHabitaciones, numBanos);
        this.numPisos = numPisos;
    }


    /*
    * Este metodo muestra la información general de la vivienda usando super.imprimir() y
    * añade el número de pisos que tiene la casa.*/
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Psisos: "  + numPisos );
    }
}
