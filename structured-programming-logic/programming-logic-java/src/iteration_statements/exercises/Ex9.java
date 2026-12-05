package iteration_statements.exercises;

import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

                System.out.print("Digite a quantidade de termos: ");
                int n = sc.nextInt();

                int primeiro = 0;
                int segundo = 1;

                for (int i = 0; i < n; i++) {

                    System.out.print(primeiro + " ");

                    int proximo = primeiro + segundo;

                    primeiro = segundo;
                    segundo = proximo;
                }

        sc.close();
    }
}
