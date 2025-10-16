public class Questao10 {
    static int pot(int a, int b) {
        if (b == 0) return 1;
        return a * pot(a, b - 1);
    }
    public static void main(String[] args) {
        System.out.println(pot(2, 5));
    }
}
