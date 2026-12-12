package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("Digite as pessoas no formato Nome - Sexo, separadas por vírgula:");
        System.out.println("Exemplo: Ana - Feminino, João - Masculino");

        try (Scanner teclado = new Scanner(System.in)) {
            // Sem nenhuma linha para ler, nextLine() lançaria uma exceção.
            String entrada = teclado.hasNextLine() ? teclado.nextLine() : "";
            if (entrada.isBlank()) {
                System.out.println("Nenhuma pessoa foi digitada.");
                return;
            }

            List<Pessoa> pessoas = lerPessoas(entrada);
            List<Pessoa> mulheres = filtrarMulheres(pessoas);
            imprimirMulheres(mulheres);
        }
    }

    // Transforma o texto digitado em uma lista. Cada item entre vírgulas é uma pessoa.
    private static List<Pessoa> lerPessoas(String entrada) {
        List<Pessoa> pessoas = new ArrayList<>();

        for (String item : entrada.split(",")) {
            // Uma vírgula a mais gera um item em branco, que não é uma pessoa.
            if (item.isBlank()) {
                continue;
            }

            // O último traço separa o nome do sexo. Assim, nomes com hífen, como Ana-Maria, continuam inteiros.
            int traco = item.lastIndexOf("-");
            if (traco > 0) {
                String nome = item.substring(0, traco).trim();
                String sexo = reconhecerSexo(item.substring(traco + 1).trim());
                if (nome.isEmpty()) {
                    System.out.println("Ignorado, sem nome: " + item.trim());
                } else if (sexo.isEmpty()) {
                    System.out.println("Ignorado, sexo não reconhecido: " + item.trim());
                } else {
                    pessoas.add(new Pessoa(nome, sexo));
                }
            } else {
                System.out.println("Ignorado, fora do formato: " + item.trim());
            }
        }
        return pessoas;
    }

    // Aceita a palavra ou a letra, em maiúsculas ou minúsculas. Devolve um texto vazio se não reconhecer.
    private static String reconhecerSexo(String texto) {
        if (texto.equalsIgnoreCase("Feminino") || texto.equalsIgnoreCase("F")) {
            return "Feminino";
        } else if (texto.equalsIgnoreCase("Masculino") || texto.equalsIgnoreCase("M")) {
            return "Masculino";
        } else {
            return "";
        }
    }

    // Cria uma nova lista só com as mulheres. A lista original não é alterada.
    private static List<Pessoa> filtrarMulheres(List<Pessoa> pessoas) {
        return pessoas.stream()
                .filter(pessoa -> pessoa.getSexo().equalsIgnoreCase("Feminino"))
                .collect(Collectors.toList());
    }

    private static void imprimirMulheres(List<Pessoa> mulheres) {
        if (mulheres.isEmpty()) {
            System.out.println("Nenhuma mulher foi encontrada na lista.");
        } else {
            System.out.println("Mulheres da lista:");
            mulheres.forEach(pessoa -> System.out.println(pessoa.getNome()));
        }
    }
}
