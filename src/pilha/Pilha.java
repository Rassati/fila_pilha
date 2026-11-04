package pilha;

import lista.Lista;
import modelo.Produto;

public class Pilha {

    private final Lista lista = new Lista();

    // PUSH: coloca um produto no topo da pilha
    public void push(Produto produto){
        lista.inserir(produto);
    }

    //TOP: mostra quem está no topo, sem remover
    public Produto top(){
        return lista.ultimo();
    }

    //POP: remove e devolve quem está no topo
    public Produto pop() {
        Produto topo = lista.ultimo();
        if (topo != null) {
            lista.remover(topo.getId());
        }
        return topo;
    }

    public boolean empty() {
        return lista.empty();
    }

    public int size() {
        return lista.size();
    }
}
