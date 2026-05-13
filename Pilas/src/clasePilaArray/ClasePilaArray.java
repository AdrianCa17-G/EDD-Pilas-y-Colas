package clasePilaArray;

import java.util.Scanner;

/**
 *
 * @author SALASC
 */
public class ClasePilaArray {

    int[] pila;
    int tope;
    int max;

    Scanner entrada = new Scanner(System.in);

    public ClasePilaArray(int max) {
        this.tope = -1;
        this.max = max;
        this.pila = new int[this.max];
    }

    public void InsertarPila() {
        if (this.PilaLlena()) {
            System.out.println("Pila llena");
        } else {
            int item;
            System.out.println("Ingrese item a insertar");
            item = entrada.nextInt();
            this.tope++;
            this.pila[this.tope] = item;
            System.out.println("El item " + item + " se ha insertado");
        }
    }

    public void EliminarPila() {
        if (this.PilaVacia()) {
            System.out.println("Pila Vacía");
        } else {
            int ITEM = this.pila[this.tope];
            this.tope--;
            System.out.println("El item " + ITEM + " se ha eliminado");
        }
    }

    public boolean PilaVacia() {
        if (this.tope == -1) {
            return true;
        } else {
            return false;
        }
    }

    public boolean PilaLlena() {
        if (this.max - 1 == this.tope) {
            return true;
        } else {
            return false;
        }
    }

    public void VaciarPila() {
        if (this.PilaVacia()) {
            System.out.println("La pila ya está vacía");
        } else {
            while (!this.PilaVacia()) {
                int ITEM = this.pila[this.tope];
                this.tope--;
                System.out.println("El item " + ITEM + " se ha eliminado");
            }
            System.out.println("La pila ha sido vaciada");
        }
    }

    public void mostrarPila() {
        if (this.PilaVacia()) {
            System.out.println("La pila está vacía, no hay nada que mostrar.");
        } else {
            System.out.println("\n--- Contenido de la Pila (base a tope) ---");
            for (int i = 0; i <= this.tope; i++) {
                System.out.println("[" + i + "]: " + this.pila[i]);
            }
            System.out.println("------------------------------------------");
        }
    }

}
