package principal;

import lista.Lista;
import modelo.Produto;

/*
 *  Professor Gerson Risso
 */
public class Principal {
    public static void main(String[] args) {
        Lista lista=new Lista();
        lista.inserir(new Produto("Café", "alimento", 23.56F));
        lista.inserir(new Produto("Leite", "alimento", 5.87F));
        lista.inserir(new Produto("Chá", "alimento", 3.67F));
        lista.inserir(new Produto("Arroz", "alimento", 26.54F));
        
        lista.exibir();
        
        System.out.println("=== Remover ===");
        lista.remover(3);
        
        lista.exibir();
        //System.out.println(lista.pesquisar(1));
    }
}
