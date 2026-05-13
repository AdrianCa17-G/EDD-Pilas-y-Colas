/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pilas;

import clasePilaArray.ClasePilaArray;

/**
 *
 * @author SALASC
 */
public class Pilas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        ClasePilaArray miPila = new ClasePilaArray(5);

        miPila.InsertarPila();
        miPila.InsertarPila();
        miPila.InsertarPila();
        miPila.InsertarPila();
        miPila.InsertarPila();

        miPila.EliminarPila();
        miPila.EliminarPila();

        boolean pilaLlena = miPila.PilaLlena();
        boolean pilaVacia = miPila.PilaVacia();

        System.out.println("\nLa pila esta llena? " + pilaLlena);
        System.out.println("La pila esta vacia? " + pilaVacia);

        miPila.mostrarPila();

        miPila.VaciarPila();

        System.out.println("La pila esta vacia? " + pilaVacia);

    }

}
