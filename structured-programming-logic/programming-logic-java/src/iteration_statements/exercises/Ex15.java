package iteration_statements.exercises;

import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int cont = 0;

            for (int i = 1; i <= n; i++) {
                if (i % 3 == 0) cont++;
            }

        System.out.println(cont);

        sc.close();
    }
}
