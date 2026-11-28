/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pry_colas;
import java.util.Scanner;
/**
 *
 * @author angel
 */
public class Pry_Colas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Cola cola = new Cola();
        int opcion;

        do {
            System.out.println("\n     MENU COLA   ");
            System.out.println("1. Enqueue (encolar)");
            System.out.println("2. Dequeue (desencolar)");
            System.out.println("3. Peek (ver el frente)");
            System.out.println("4. Mostrar la cola");
            System.out.println("5. Ver tamanio");
            System.out.println("6. Consultar si esta vacia");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Valor: ");
                    cola.enqueue(teclado.nextInt());
                    break;
                case 2:
                    if (cola.estaVacia()) {
                        System.out.println("La cola esta vacia");
                    } else {
                        System.out.println("Se atendio: " + cola.dequeue());
                    }
                    break;
                case 3:
                    if (cola.estaVacia()) {
                        System.out.println("La cola esta vacia");
                    } else {
                        System.out.println("Frente: " + cola.peek());
                    }
                    break;
                case 4:
                    System.out.println(cola.toString());
                    break;
                case 5:
                    System.out.println("Tamanio: " + cola.getTamanio());
                    break;
                case 6:
                    if (cola.estaVacia()) {
                        System.out.println("Si, la cola esta vacia");
                    } else {
                        System.out.println("No, la cola tiene elementos");
                    }
                    break;
                case 0:
                    System.out.println("Dirian los quimicos ACIDO un placer");
                    break;
                default:
                    System.out.println("Opción invalida");
            }
        } while (opcion != 0);

        teclado.close();
    }

}
