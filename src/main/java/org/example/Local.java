package org.example;
/*Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Esta línea declara la clase Local como abstracta, lo que significa que no se pueden crear
* objetos directamente de ella, y que hereda todos los atributos y métodos de la clase
* Inmueble, sirviendo como base para clases más específicas como LocalComercial.*/
public abstract class Local extends Inmueble {

    /*Esta línea declara un atributo tipoLocal de tipo Localizacion con visibilidad
    * protected, lo que permite que las subclases accedan a él directamente para indicar si el
    * local está interno o sobre la calle.*/
    protected Localizacion tipoLocal;

    /*Este constructor de la clase Local inicializa un objeto heredando los atributos id, area
    * y direccion de la clase Inmueble mediante super, y además asigna el tipo de local
    * (tipoLocal) que indica si está interno o sobre la calle.*/
    public Local(int id, int area, String direccion, Localizacion tipoLocal) {
        super(id, area, direccion);
        this.tipoLocal = tipoLocal;
    }

    /*Este metodo sobrescribe imprimir() y muestra en pantalla toda la información del local:
    * su id, el tipo de clase, el área, la dirección, la ubicación (tipoLocal) y el precio calculado
    * mediante calcularPrecio().*/
    @Override
    public void imprimir() {
        System.out.println("ID: "+ id);
        System.out.println("Tipo: "+ this.getClass().getSimpleName());
        System.out.println("Area: "+ area+ "m2");
        System.out.println("Direccion: "+ direccion);
        System.out.println("Ubicacion: "+ tipoLocal);
        System.out.println("Precio de comprar: $"+ calcularPrecio());
    }
}
