import java.util.*;
public class Questao8 {
    public static void main(String[] args) {
        Stack<Integer> p = new Stack<>();
        Stack<Integer> n = new Stack<>();
        for (int i = 0; i < 1000; i++) {
            int x = (int)(Math.random()*201) - 100;
            if (x > 0) p.push(x);
            else if (x < 0) n.push(x);
            else {
                if (!p.isEmpty() && !n.isEmpty()) System.out.println(p.pop() + " " + n.pop());
            }
        }
    }
}
