/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pry_colas;

/**
 * @author angel
 */
public class Cola {
    private nodo frente;   // primer nodo
    private nodo fin;      // ultimo nodo
    private int tamanio;   // cantidad de elementos en la cola

    public Cola(){
        frente = null;
        fin = null;
        tamanio = 0;
    }
    
    public boolean estaVacia()
    {
        return frente == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    //Inserta un dato 
    public void enqueue(int dato)
    {
        nodo nuevo = new nodo(dato);
        // Caso 1: la cola esta vacia, el nuevo es frente y fin al mismo tiempo
        if(estaVacia())
        {
            frente = nuevo;
        }
        // Caso 2: la cola tiene elementos, el nuevo se forma detras del fin
        else
        {
            fin.setSiguiente(nuevo);
        }
        fin = nuevo;
        tamanio++;
    }

    //elimina o atiende el dato 
    public int dequeue()
    {
        if(estaVacia())
        {
            throw new IllegalStateException("La cola esta vacia");
        }
        int res = frente.getDato();
        frente = frente.getSiguiente(); 
        // si ya no quedan nodos, el fin tambien se queda en null
        if(frente == null)
        {
            fin = null;
        }
        tamanio--;
        return res;
    }

    //Muestra/saca el dato sin sacarlo de la cola
    public int peek()
    {
        if(estaVacia())
        {
            throw new IllegalStateException("La cola esta vacia");
        }
        return frente.getDato();
    }

    //Muestra la cola 
    @Override
    public String toString(){
        String res = "FRENTE -> ";
        nodo aux = frente;
        while (aux != null) // recorre hasta el ultimo nodo
        {
            res = res + "[" + aux.getDato() + "] -> ";
            aux = aux.getSiguiente();
        }
        res = res + "NULL";
        return res;
    }
}
