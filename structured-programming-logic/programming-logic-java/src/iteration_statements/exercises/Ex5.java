package iteration_statements.exercises;

import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            long fat = 1;

            for (int i = 1; i <= n; i++) {
                fat += 1;
            }

        System.out.println(fat);

        sc.close();
    }
}
