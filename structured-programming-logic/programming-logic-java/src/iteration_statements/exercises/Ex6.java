package iteration_statements.exercises;

public class Ex6 {
    public static void main(String[] args) {
        int n = 100;
        int cont = 0;

        do {
            n /= 10;
            cont++;
        } while (n > 0);
            System.out.println(cont);

    }
}
