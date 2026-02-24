import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Declaração do número para gerar
        Random rand = new Random();

        // Gerando um número para a var
        int x = rand.nextInt(10)+1;

        // Declaração Scanner
        Scanner entrada = new Scanner (System.in);

        // Declaração
        int num;

        // Condição
        do {

            //Pergunta
            System.out.println("Qual número?");

            // Entrada
            num = entrada.nextInt();

            //Condição para ver se o num é maior ou menor
            if (num > x) {
                System.out.println("O número que vc digitou é maior");
            } else if (num < x) {
                System.out.println("O número que vc digitou é menor");
            }

        } while (num != x);

        System.out.println("Você acertou o número!");

        entrada.close();

    }
}