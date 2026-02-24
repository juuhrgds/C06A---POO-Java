import java.util.Scanner;

public class Main {

 public static void main (String[] args) {

     // Declaração do Scanner
     Scanner entrada = new Scanner(System.in);

     // Pergunta
     System.out.println("Entre com o número de alunos: ");

     // Entrada
     int num = entrada.nextInt();

     // Condição do Switch
     switch(num) {

         // Case 10,20: tbm funciona como exemplo abaixo
         case 10: // Sem break no case 10, o case 20 faz parte do 10
         case 20:
             System.out.println("Sala I-16");
             break;

         case 30:
             System.out.println("Sala I-22");
             break;

         default:
             System.out.println("Sala não encontrada");
             break;
     }

     entrada.close();
 }

}