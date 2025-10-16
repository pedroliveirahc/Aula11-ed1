import java.util.*;
public class Questao3 {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1-Listar quantidade | 2-Autorizar decolagem | 3-Adicionar avião | 4-Listar aviões | 5-Primeiro avião | 0-Sair");
            int op = sc.nextInt();
            sc.nextLine();
            if (op == 0) break;
            if (op == 1) System.out.println("Aviões na fila: " + fila.size());
            else if (op == 2) System.out.println("Decolou: " + (fila.isEmpty() ? "Nenhum" : fila.poll()));
            else if (op == 3) { System.out.println("Nome do avião:"); fila.add(sc.nextLine()); }
            else if (op == 4) System.out.println(fila);
            else if (op == 5) System.out.println("Primeiro avião: " + (fila.peek() == null ? "Nenhum" : fila.peek()));
        }
    }
}
