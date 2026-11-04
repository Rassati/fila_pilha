package lista;

import modelo.Produto;

/*
 *  Professor Gerson Risso
 */
public class Lista {

    No atual, inicio, aux;

    public boolean vazia() {
        return inicio == null;
    }

    public boolean empty() {
        return inicio == null;
    }

    public int size() {
        int tamanho = 0;
        No e = inicio;
        while (e != null) {
            tamanho++;
            e = e.getProx();
        }
        return tamanho;
    }

    public Produto primeiro(){
        if(inicio == null){
            return null;
        }
        return inicio.getProduto();
    }

    public Produto ultimo(){
        if(aux == null){
            return null;
        }
        return aux.getProduto();
    }

    public void inserir(Produto produto) {
        if (vazia()) {
            inicio = new No(produto);
            aux = inicio;
        } else {
            atual = new No(produto);
            atual.setAnt(aux);
            aux.setProx(atual);
            aux = atual;
        }
    }

    public void exibir() {
        No e = atual;
        while (e != null) {
            System.out.println(e.getProduto());
            e = e.getAnt();
        }
    }

  public No pesquisar(int id) {
        No e = inicio;
        while (e != null) {
            if (e.getProduto().getId() == id) {
                return e;
            }
            e = e.getProx();
        }
        return null;
    }

    public boolean remover(int id) {
        No e = pesquisar(id);
        if (e != null) {
            if (id == e.getProduto().getId()) {
                if (e == inicio) {
                    inicio = e.getProx();
                    if (inicio != null) {
                        inicio.setAnt(null);
                    } else {//com um nó apenas
                        aux = null;
                    }
                    e.setProx(null);
                } else if (e == aux) {
                    aux = e.getAnt();
                    atual=aux;
                    aux.setProx(null);
                    e.setAnt(null);
                } else {
                    e.getAnt().setProx(e.getProx());
                    e.getProx().setAnt(e.getAnt());
                    e.setAnt(null);
                    e.setProx(null);
                }
                return true;
            }
        }
        return false;
    }

}
