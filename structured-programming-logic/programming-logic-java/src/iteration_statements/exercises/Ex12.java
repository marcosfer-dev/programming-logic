package iteration_statements.exercises;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int maior = Integer.MIN_VALUE;

            for (int i = 1; i <= n; i++) {
                int v = sc.nextInt();
                if (v > maior) maior = v;
            }

        System.out.println(maior);

        sc.close();
    }
}
