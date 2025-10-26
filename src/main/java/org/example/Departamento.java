package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos una clase llamada Departamento,
* Esta línea declara la clase Departamento como abstracta y hace que herede de la clase
* Vivienda, lo que significa que comparte sus atributos y métodos, pero no puede
* instanciarse directamente, sirviendo como base para tipos de departamentos más
* específicos.*/
public abstract class Departamento extends Vivienda{

    /*Esta línea declara un atributo protegido llamado valorAdministracion, que representa el
    * costo de administración mensual o de mantenimiento del departamento, y puede ser
    * accedido directamente por las subclases.*/
    protected double valorAdministracion;

    /*Este constructor de la clase Departamento inicializa un objeto heredando los atributos de
    * la clase Vivienda (como id, area, dirección, numHabitaciones y numBanos) y además
    * asigna el valor de administración. Sin embargo, hay un error: en lugar de
    * this.valorAdministracion = area; debería ser this.valorAdministracion =
    * valorAdministracion; para guardar correctamente el valor recibido por parámetro.*/
    public Departamento(int id, int area, String direcciones, int numHabitaciones, int numBanos, double valorAdministracion){
        super(id, area, direcciones, numHabitaciones, numBanos);
        this.valorAdministracion = area;
    }

    /*Este metodo sobrescribe imprimir() de la clase padre, mostrando primero la información
    * general del inmueble mediante super.imprimir() y luego añade el valor de
    * administración específico del departamento.*/
    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Valor administracion: $ "+valorAdministracion);
    }
}
