import java.util.*;
public class Questao4 {
    public static void main(String[] args) {
        Queue<Integer> f1 = new LinkedList<>();
        for (int i = 0; i < 100; i++) f1.add((int)(Math.random()*100));
        Stack<Integer> pilha = new Stack<>();
        while (!f1.isEmpty()) pilha.push(f1.poll());
        Queue<Integer> f2 = new LinkedList<>();
        while (!pilha.isEmpty()) f2.add(pilha.pop());
        System.out.println(f2);
    }
}
