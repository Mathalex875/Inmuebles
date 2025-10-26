package org.example;
/*
* Autor: Alexis González
* Fecha: 25/10/2025
* Descripcion: Inportamos una java.util.*; y creamos una clase
* main*/
import java.util.*;

public class Main {
    /*Este fragmento inicia el metodo main creando un menú interactivo que permite al usuario
    * seleccionar diferentes tipos de inmuebles para registrar, usando un Scanner para leer la
    * pción ingresada. El menú se muestra en un bucle do-while para que el usuario pueda
    * realizar múltiples acciones hasta que elija la opción de salir (8).*/
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("===== MENÚ DE INMUEBLES =====");
            System.out.println("1. Registrar Casa Rural");
            System.out.println("2. Registrar Casa Conjunto Cerrado");
            System.out.println("3. Registrar Casa Independiente");
            System.out.println("4. Registrar Apartaestudio");
            System.out.println("5. Registrar Apartamento Familiar");
            System.out.println("6. Registrar Local Comercial");
            System.out.println("7. Registrar Oficina");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

        /*Este bloque utiliza un switch para ejecutar diferentes acciones según la opción
        * seleccionada por el usuario en el menú. Para cada caso, crea un objeto del tipo de
        * inmueble correspondiente, lo inicializa con datos de ejemplo y llama a su metodo
        * imprimir() para mostrar su información; la opción 8 termina el programa, y cualquier
        * valor fuera del rango muestra un mensaje de error. El bucle do-while asegura que el
        * menú se repita hasta que el usuario decida salir.*/
            switch (opcion) {
                case 1:
                    CasaRural cr = new CasaRural(1, 120, "Camino Real km 10", 2, 1, 1, 50.0, 2500);
                    cr.imprimir();
                    break;
                case 2:
                    CasaConjuntoCerrado ccc = new CasaConjuntoCerrado(2, 200, "Urb. Los Pinos", 3, 2, 2, 500.0, true, true);
                    ccc.imprimir();
                    break;
                case 3:
                    CasaIndependiente ci = new CasaIndependiente(3, 150, "Calle Falsa 123", 4, 3, 2);
                    ci.imprimir();
                    break;
                case 4:
                    ApartaEstudio ae = new ApartaEstudio(4, 45, "Av. Central 45", 1, 1, 80.0);
                    ae.imprimir();
                    break;
                case 5:
                    ApartamentoFamiliar af = new ApartamentoFamiliar(5, 85, "Boulevard 10", 3, 2, 120.0);
                    af.imprimir();
                    break;
                case 6:
                    LocalComercial lc = new LocalComercial(6, 70, "Mall Central - Local 12", Localizacion.CALLE, "Mall Central");
                    lc.imprimir();
                    break;
                case 7:
                    Oficina of = new Oficina(7, 60, "Edificio Plaza - Piso 3", Localizacion.INTERNO, true);
                    of.imprimir();
                    break;
                case 8:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
            System.out.println("----------------------------------\n");
        } while (opcion != 8);
        sc.close();
    }
}
