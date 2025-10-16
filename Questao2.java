import java.util.*;
public class Questao2 {
    public static void main(String[] args) {
        Stack<Integer> pilha = new Stack<>();
        pilha.addAll(Arrays.asList(1,2,3,4,5));
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o item para remover:");
        int c = sc.nextInt();
        Stack<Integer> aux = new Stack<>();
        while (!pilha.isEmpty()) {
            int x = pilha.pop();
            if (x != c) aux.push(x);
        }
        while (!aux.isEmpty()) pilha.push(aux.pop());
        System.out.println(pilha);
    }
}
