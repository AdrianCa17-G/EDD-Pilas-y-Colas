/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colas;

import claseColaArray.ClaseColaArray;
/**
 *
 * @author SALASC
 */
public class Colas {

    public static void main(String[] args) {
        // TODO code application logic here
        ClaseColaArray miCola = new ClaseColaArray(5);

        miCola.InsertarCola();
        miCola.InsertarCola();
        miCola.InsertarCola();

        miCola.MostrarCola();

        miCola.EliminarCola();

        miCola.MostrarCola();

        miCola.VaciarCola();

        miCola.MostrarCola();
    }
}
