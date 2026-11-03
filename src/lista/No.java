package lista;

import modelo.Produto;
/*
 *  Professor Gerson Risso
 */
public class No {
  private No prox, ant;
  private Produto produto;

    public No(Produto produto) {
        this.produto=produto;
    }

    public No getProx() {
        return prox;
    }

    public void setProx(No prox) {
        this.prox = prox;
    }

    public No getAnt() {
        return ant;
    }

    public void setAnt(No ant) {
        this.ant = ant;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    @Override
    public String toString() {
        return "No{" + "produto=" + produto + '}';
    } 
}
