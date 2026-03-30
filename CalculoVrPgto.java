/*
 Fazer um programa para ler o código de uma peça 1, o número de peças 1, o valor unitário de cada peça 1, o
código de uma peça 2, o número de peças 2 e o valor unitário de cada peça 2. Calcule e mostre o valor a ser pago
 * @author cmaya
 */
import java.util.Locale;
import java.util.Scanner;
public class CalculoVrPgto {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int c1, q1, c2, q2;
        double vr1,  vr2;
        
          
        
        System.out.println("Entre com o código da peça 1: ");
        c1 = sc.nextInt();
        System.out.println("Entre com a quantidade de pecas 1: ");
        q1 = sc.nextInt();
        System.out.println("Entre com o valor unitário da peça 1:");
        vr1 = sc.nextDouble();
        
        
        System.out.println("Entre com o código da peça 2: ");
        c2 = sc.nextInt();
        System.out.println("Entre com a quantidade de pecas 2: ");
        q2 = sc.nextInt();
        System.out.println("Entre com o valor unitário da peça 2:");
        vr2 = sc.nextDouble();
        
        double vrT = (q1 * vr1)+ (q2 * vr2);
       
        
        System.out.printf(" O valor total a pagar é R$  %.2f%n", vrT);
        
        sc.close();
        
    }
            
}
