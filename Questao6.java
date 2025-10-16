import java.util.*;
public class Questao6 {
    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        Stack<Integer> pilha = new Stack<>();
        for (int i = 0; i < 1000; i++) fila.add(i - 500);
        while (!fila.isEmpty()) {
            int x = fila.peek();
            if (x > 0) pilha.push(fila.poll());
            else {
                if (!pilha.isEmpty()) System.out.println(pilha.pop());
                fila.poll();
            }
        }
    }
}
