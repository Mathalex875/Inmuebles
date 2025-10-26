package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Creamos una clase llamada
* Oficina*/
public class Oficina extends Local{
    /*
    * La variable esGobierno es un atributo de tipo booleano que indica si la oficina pertenece o no al gobierno (true o false), mientras que
    * static final double es una constante compartida por todas las
    * oficinas que define el valor fijo del metro cuadrado*/
    private boolean esGobierno;
    private static final double Precio_M2 = 450.0;


    /*Este constructor de la clase Oficina crea un objeto heredando propiedades de su clase
    * padre (como id, area, direccion y tipoLocal) y además inicializa su propio atributo
    * esGobierno, que indica si la oficina pertenece al gobierno o no.*/
    public Oficina(int id, int area, String direccion, Localizacion tipoLocal, boolean esGobierno) {
        super(id, area, direccion, tipoLocal);
        this.esGobierno = esGobierno;
    }

    /*Este metodo sobrescribe (@Override) un mtodo de la clase padre para calcular el precio
    * de un inmueble, multiplicando el área del inmueble por el precio por metro cuadrado
    * (Precio_M2), devolviendo así el valor total de la propiedad.*/
    @Override
    public double calcularPrecio() {
        return area * Precio_M2;
    }

    /*Este metodo sobrescribe imprimir() de la clase padre, primero muestra los datos
    * generales del inmueble usando super.imprimir() y luego agrega información específica
    * de la oficina, indicando si es gubernamental o no mediante el valor del atributo
    * esGobierno*/
    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Es oficina gubernamental: "+(esGobierno ? "SI" : "No"));
    }
}
