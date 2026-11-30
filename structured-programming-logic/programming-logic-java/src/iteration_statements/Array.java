package iteration_statements;

public class Array {
    public static void main(String[] args) {
        //Declaração de Array
        int[] numeros = {10,20,30,50,1};
        String[] frutas;

        //Inicializar
        frutas = new String[]{"Maça", "Morango", "Abacaxi"};

        double[] salarios = new double[5];
        salarios[3] = 500.000;
        salarios[1] = 200.000;
        salarios[0] = 150.000;
        salarios[2] = 25.00;
        salarios[4] = 100.000;

        //interação
        for (int posicao = 0; posicao < salarios.length; posicao++) {
            System.out.println(salarios[posicao]);
        }

        for (double salario : salarios) {
            System.out.println(salario);
        }

        salarios[2] = 250.00;
        System.out.println(salarios[2]);

    }
}
