package principal;

import fila.Fila;
import lista.Lista;
import modelo.Produto;
import pilha.Pilha;

public class Principal {
    public static void main(String[] args) {
        // ========== PILHA ==========
        System.out.println("========== PILHA ==========");
        Pilha pilha = new Pilha();

        System.out.println("Vaiza? " + pilha.empty());

        pilha.push(new Produto("Cafe", "alimento", 23.56F));
        pilha.push(new Produto("Leite", "alimento", 5.87F));
        pilha.push(new Produto("Cha", "alimento", 3.67F));

        System.out.println("Tamanho: " + pilha.size());
        System.out.println("Top: " + pilha.top());
        System.out.println("Pop: " + pilha.pop());
        System.out.println("Novo top: " + pilha.top());
        System.out.println("Tamanho: " + pilha.size());
        System.out.println("Vazia? " + pilha.empty());

        //========== FILA ==========
        System.out.println();
        System.out.println("========== FILA ==========");
        Fila fila =  new Fila();

        System.out.println("Vazia? " + fila.empty());

        fila.enqueue(new Produto("Arroz", "alimento", 26.54F));
        fila.enqueue(new Produto("Feijao", "alimento", 8.90F));
        fila.enqueue(new Produto("Acucar", "alimento", 4.75F));

        System.out.println("Tamanho: " + fila.size());
        System.out.println("Front: " + fila.front());
        System.out.println("Dequeue: " + fila.dequeue());
        System.out.println("Novo front: " + fila.front());
        System.out.println("Tamanho: " + fila.size());
        System.out.println("Vazia? " + fila.empty());

    }
}
