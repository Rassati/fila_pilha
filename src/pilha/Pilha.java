package pilha;

import lista.Lista;

public class Pilha {

    private final Lista lista = new Lista();

    public boolean empty() {
        return lista.empty();
    }

    public int size() {
        return lista.size();
    }
}
