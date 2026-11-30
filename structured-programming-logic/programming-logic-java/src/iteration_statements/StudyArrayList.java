package iteration_statements;

import java.util.ArrayList;
import java.util.List;

public class StudyArrayList {
    public static void main(String[] args) {
        List<String> listataDeCompras = new ArrayList<>();

        listataDeCompras.add("Mamão");
        listataDeCompras.add("Sabão em Pó");
        listataDeCompras.add("Macarrão");
        listataDeCompras.add(1, "Banana");

        for (String item : listataDeCompras) {
            System.out.println(item);
        }

        String item = listataDeCompras.get(3);
        System.out.println(" ");
        System.out.println(item);
        System.out.println(" ");

        listataDeCompras.remove("Sabão em Pó");

        for (String item2 : listataDeCompras) {
            System.out.println(item2);
        }

        boolean eVazia = listataDeCompras.isEmpty();
        int tamanho = listataDeCompras.size();
        boolean contem = listataDeCompras.contains("Arroz");

        System.out.println(" ");
        listataDeCompras.forEach(produto -> System.out.println(produto));
    }
}