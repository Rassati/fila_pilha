package fila;

import lista.Lista;
import modelo.Produto;
public class Fila {

    private final Lista lista = new Lista();

    //ENQUEUE: coloca um produto no fim da fila
    public void enqueue(Produto produto){
        lista.inserir(produto);
    }

    //FRONT: mostra quem está na frente, sem remover
    public Produto front(){
        return lista.primeiro();
    }

    //DEQUEUE: remove e devolve queme está na frente

    public Produto dequeue(){
        Produto frente = lista.primeiro();
        if(frente != null){
            lista.remover(frente.getId());
        }
        return frente;
    }


    public boolean empty() {
        return lista.empty();
    }

    public int size() {
        return lista.size();
    }
}
