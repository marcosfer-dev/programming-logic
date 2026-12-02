package iteration_statements.exercises;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int soma = 0;

            for (int i = 1; i <= n; i++) {
                soma += i;
            }

            System.out.println(soma);

        sc.close();
    }
}