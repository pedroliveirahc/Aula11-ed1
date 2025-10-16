import java.util.*;
public class Questao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um texto:");
        String texto = sc.nextLine();
        Stack<Character> pilha = new Stack<>();
        for (char c : texto.toCharArray()) pilha.push(c);
        String inverso = "";
        while (!pilha.isEmpty()) inverso += pilha.pop();
        System.out.println("Texto invertido: " + inverso);
        String limpo = texto.replaceAll("[ .]", "").toLowerCase();
        String limpoInv = new StringBuilder(limpo).reverse().toString();
        if (limpo.equals(limpoInv)) System.out.println("É palíndromo");
        else System.out.println("Não é palíndromo");
    }
}
