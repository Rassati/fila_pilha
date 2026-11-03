package fila;

import lista.Lista;

public class Fila {

    private final Lista lista = new Lista();

    public boolean empty() {
        return lista.empty();
    }

    public int size() {
        return lista.size();
    }
}
