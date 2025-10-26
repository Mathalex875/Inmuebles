package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Esta línea declara la clase Inmueble como abstracta, lo que significa que no se pueden
* crear objetos directamente de ella y sirve como clase base para definir atributos y
* métodos comunes a todos los tipos de inmuebles.*/
public abstract class Inmueble {

    /*Estas líneas declaran tres atributos protegidos de la clase Inmueble: id para identificar el
    * inmueble, area para su tamaño en metros cuadrados, y direccion para la ubicación
    * física; la visibilidad protected permite que las subclases accedan a ellos directamente.*/
    protected int id;
    protected int area;
    protected String direccion;

    /*Este constructor de la clase Inmueble inicializa un objeto asignando los valores
    * proporcionados a los atributos id, area y direccion, que representan la identificación,
    * el tamaño y la ubicación del inmueble, respectivamente.*/
    public Inmueble(int id, int area, String direccion) {
        this.id = id;
        this.area = area;
        this.direccion = direccion;
    }

    /*Estas líneas declaran dos métodos abstractos en la clase Inmueble: calcularPrecio() e
    * imprimir(), lo que obliga a todas las subclases a implementar su propia lógica para
    * calcular el precio del inmueble y mostrar su información.*/
    public abstract double calcularPrecio();

    public abstract void imprimir();

}
