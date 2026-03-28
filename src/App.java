
// Hélio Cassimiro de Souza Neto
// Matrícula: 1261940735

import java.util.Scanner;

public class App {
     public static void main(String[] args) throws Exception {
     Scanner scan = new Scanner(System.in);
    
     System.out.print("Digite N: ");
     int num = scan.nextInt();

     int contador = 1;

     if (num <= 0) {
        System.out.println("Valor inválido, N deve ser maior que zero.");        
     }
         while (contador <= num) {
            System.out.println(contador);
            contador++;            
         }
     
     System.out.println("Contagem concluída.");    
     
     scan.close();
 }
}
