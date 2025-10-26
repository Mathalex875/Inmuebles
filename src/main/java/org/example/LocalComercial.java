package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos una clase Local Comercial*/
public class LocalComercial extends Local{
    /*Estas líneas declaran dos cosas para una clase de inmueble: centroComercial, que guarda
    * el nombre del centro comercial donde está ubicado el local, y Precio_M2, una constante
    * que indica el precio por metro cuadrado (400.0) para calcular el valor total del inmueble.*/
    private String centroComercial;
    private static final double Precio_M2 = 400.0;

    /*Este constructor de la clase LocalComercial inicializa un objeto heredando los atributos
    * Este constructor de la clase LocalComercial inicializa un objeto heredando los atributos
    * centro comercial específico al atributo centroComercial.*/
    public LocalComercial(int id, int area, String direccion, Localizacion tipoLocal, String centroComercial){
        super(id, area, direccion, tipoLocal);
        this.centroComercial = centroComercial;
    }

    /*Este metodo sobrescribe calcularPrecio() de la clase padre y calcula el precio total del
    * local comercial multiplicando su área por el valor constante por metro cuadrado
    * (Precio_M2).*/
    @Override
    public double calcularPrecio() {
        return area * Precio_M2;
    }

    /*Este metodo sobrescribe imprimir() de la clase padre, primero muestra la información
    * general del inmueble con super.imprimir() y luego agrega el nombre del centro
    * comercial específico donde se ubica el local.*/
    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Centro de comercial: "+ centroComercial);
    }
}
