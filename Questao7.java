import java.util.*;
public class Questao7 {
    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        for (int i = 1; i <= 20; i++) fila.add(i);
        Stack<Integer> pilha = new Stack<>();
        while (!fila.isEmpty()) pilha.push(fila.poll());
        while (!pilha.isEmpty()) fila.add(pilha.pop());
        System.out.println(fila);
    }
}
