/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pry_colas;

/**
 * Nodo de la cola: guarda un dato y la referencia al nodo que esta detras de el.
 *
 * @author angel
 */
public class nodo {
    private int dato;
    private nodo siguiente; // nodo que esta detras en la fila

    public nodo(int x){
        dato = x;
        siguiente = null;
    }

    /**
     * @return the dato
     */
    public int getDato() {
        return dato;
    }

    /**
     * @param dato the dato to set
     */
    public void setDato(int dato) {
        this.dato = dato;
    }

    /**
     * @return the siguiente
     */
    public nodo getSiguiente() {
        return siguiente;
    }

    /**
     * @param siguiente the siguiente to set
     */
    public void setSiguiente(nodo siguiente) {
        this.siguiente = siguiente;
    }

}
