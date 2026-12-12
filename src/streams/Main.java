package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Digite as pessoas no formato Nome - Sexo, separadas por vírgula:");
        System.out.println("Exemplo: Ana - Feminino, João - Masculino");

        try (Scanner teclado = new Scanner(System.in)) {
            String entrada = teclado.nextLine();
            List<Pessoa> pessoas = lerPessoas(entrada);
        }
    }

    // Transforma o texto digitado em uma lista. Cada item entre vírgulas é uma pessoa.
    private static List<Pessoa> lerPessoas(String entrada) {
        List<Pessoa> pessoas = new ArrayList<>();

        for (String item : entrada.split(",")) {
            // O último traço separa o nome do sexo. Assim, nomes com hífen, como Ana-Maria, continuam inteiros.
            int traco = item.lastIndexOf("-");
            if (traco > 0) {
                String nome = item.substring(0, traco).trim();
                String sexo = item.substring(traco + 1).trim();
                pessoas.add(new Pessoa(nome, sexo));
            } else {
                System.out.println("Ignorado, fora do formato: " + item.trim());
            }
        }
        return pessoas;
    }
}
