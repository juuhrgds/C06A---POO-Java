import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        // Declaração Scanner
        Scanner entrada = new Scanner(System.in);

        // Entrada
        System.out.println("Entre com o valor da NPA ");
        // Recebendo nota NPA
        int NPA = entrada.nextInt();

        // Condição para ser aprovado
        if (NPA>=60) {
            System.out.println("Você passou!");

        // Condição para reprovar direto
        } else if (NPA < 30) {
            System.out.println("Você reprovou direto");
        }
        // Condição caso tenha ficado de NP3
        else {
            System.out.println("Você ficou de NP3");
            // Entrada
            System.out.println("Informe a nota da NP3");
            // Recebendo nota NP3
            int NP3 = entrada.nextInt();

            // Cálculo NP3
            float NFA = (NPA+NP3)/2;

            if(NFA>=50) {
                System.out.println("Você está aprovado");
            }else {
                System.out.println("Você está reprovado");
            }
        }

        entrada.close(); //Fechando a var close
    }

}