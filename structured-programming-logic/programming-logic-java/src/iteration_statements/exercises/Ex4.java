package iteration_statements.exercises;

import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();

            for (int i = 0; i <= n; i += 2) {
                System.out.println(i);
            }

        sc.close();
    }
}
