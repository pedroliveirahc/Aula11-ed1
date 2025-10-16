import java.util.*;
public class Questao5 {
    public static void main(String[] args) {
        Queue<Integer> f = new LinkedList<>();
        Stack<Integer> p = new Stack<>();
        for (int i = 0; i < 1000; i++) {
            int n = (int)(Math.random()*1000);
            if (f.contains(n)) p.push(n);
            else f.add(n);
        }
        System.out.println("Fila: " + f);
        System.out.println("Pilha: " + p);
    }
}
