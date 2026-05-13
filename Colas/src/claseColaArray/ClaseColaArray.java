/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package claseColaArray;

import java.util.Scanner;

/**
 *
 * @author SALASC
 */
public class ClaseColaArray {

    int[] cola;
    int tope;
    int max;

    Scanner entrada = new Scanner(System.in);

    public ClaseColaArray(int max) {
        this.tope = -1;
        this.max = max;
        this.cola = new int[this.max];
    }

    public void InsertarCola() {
        if (this.ColaLlena()) {
            System.out.println("Cola llena");
        } else {
            int item;
            System.out.println("Ingrese item a insertar");
            item = entrada.nextInt();
            this.tope++;
            this.cola[this.tope] = item;
            System.out.println("El item " + item + " se ha insertado");
        }
    }

    public void EliminarCola() {
        if (this.ColaVacia()) {
            System.out.println("Cola Vacía");
        } else {
            int ITEM = this.cola[0];
            System.out.println("El item " + ITEM + " se ha eliminado");
            if (this.tope == 0) {
                VaciarCola();
            } else {
                for (int i = 0; i < this.tope; i++) {
                    this.cola[i] = this.cola[i + 1];
                }
                this.tope--;
            }
        }
    }

    public void VaciarCola() {
        this.tope = -1;
        System.out.println("La cola ha sido vaciada");
    }

    public boolean ColaVacia() {
        if (this.tope == -1) {
            return true;
        } else {
            return false;
        }
    }

    public boolean ColaLlena() {
        if (this.max - 1 == this.tope) {
            return true;
        } else {
            return false;
        }
    }

    public void MostrarCola() {
        if (this.ColaVacia()) {
            System.out.println("La cola está vacía");
        } else {
            System.out.println("--- Contenido de la Cola ---");

            for (int i = 0; i <= this.tope; i++) {
                System.out.println("[" + i + "] = " + this.cola[i]);
            }

            System.out.println("----------------------------");
        }
    }

}
