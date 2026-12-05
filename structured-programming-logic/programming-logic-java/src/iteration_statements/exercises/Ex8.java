package iteration_statements.exercises;

import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            System.out.print("Quantos números deseja informar? ");
            int n = sc.nextInt();

            double soma = 0;

            for (int i = 1; i <= n; i++) {
                System.out.print("Digite o " + i + "º número: ");
                double numero = sc.nextDouble();

                soma += numero;
            }

            double media = soma / n;

            System.out.println("Média aritmética: " + media);


        sc.close();
    }
}
