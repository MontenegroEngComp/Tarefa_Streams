package streams;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Digite as pessoas no formato Nome - Sexo, separadas por vírgula:");
        System.out.println("Exemplo: Ana - Feminino, João - Masculino");

        try (Scanner teclado = new Scanner(System.in)) {
            String entrada = teclado.nextLine();
        }
    }
}
