package iteration_statements.exercises;

import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();

            for (int i = 1; i <= 10; i++) {
                int r = i * n;
                System.out.printf("%d x %d = %2d\n", n, i, r);
            }

        sc.close();
    }
}