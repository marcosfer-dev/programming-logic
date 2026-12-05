package iteration_statements.exercises;

public class Ex13 {
    public static void main(String[] args) {
        int n = 498;
        int soma = 0;

        while (n > 0) {
            soma += n % 10;
            n /= 10;
        }

        System.out.println(soma);

    }
}
