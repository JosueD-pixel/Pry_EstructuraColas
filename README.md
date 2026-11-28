# Cola con nodos enlazados

Alumno: Angel Josue Domingo Guillen
Grupo: 4 C
Matricula: 20251011
Materia: Estructura de Datos
Profesor: Luis Alberto Mendoza San Juan

## Descripcion

Practica donde se adapto el codigo de la cola del recurso visto en clase al estilo
que venimos usando en las practicas de listas ligadas, listas doblemente ligadas y pilas.

La cola funciona con la regla FIFO: el primer dato en entrar es el primero en salir.
Los datos entran por el final y salen por el frente, como una fila.

El proyecto esta hecho en Java con NetBeans.

## Clases

- nodo: guarda el dato y la referencia al nodo que esta detras de el.
- Cola: tiene los apuntadores frente y fin, el tamanio y las operaciones de la cola.
- Pry_Colas: el main, con un menu para probar cada operacion.

## Operaciones

- enqueue(int dato): forma un dato al final de la cola.
- dequeue() : int: saca el dato del frente y lo regresa.
- peek() : int: regresa el dato del frente sin sacarlo.
- estaVacia() : boolean: dice si la cola no tiene datos.
- getTamanio() : int: regresa cuantos datos hay en la cola.
- toString(): muestra la cola desde el frente hasta el fin.

## Notas

- Cuando la cola esta vacia, el primer dato que entra es frente y fin al mismo tiempo.
- Cuando se saca el ultimo dato, frente y fin quedan en null.
- dequeue() y peek() lanzan IllegalStateException si la cola esta vacia.
- En el menu se revisa si la cola esta vacia antes de llamarlos, para que el
  programa no truene.

## Como ejecutarlo

Abrir el proyecto en NetBeans y correrlo con Shift + F6. Se muestra el menu en
la consola y se elige la operacion que se quiere probar.
