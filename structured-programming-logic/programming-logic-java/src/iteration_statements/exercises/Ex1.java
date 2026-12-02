package iteration_statements.exercises;

import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            System.out.print("Digite até um número que deseja contar: ");
            int n = sc.nextInt();

            for (int i = 1; i <= n; i++) {
                System.out.println(i);
            }

        sc.close();
    }
}
