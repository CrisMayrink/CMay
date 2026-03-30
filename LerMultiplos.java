/*
 Fazer um programa para ler um número inteiro, e depois dizer se este número é negativo ou não.
 * @author cmaya
 */
import java.util.Scanner;
public class LerMultiplos {
    public static void main(String[] args) {
        System.out.println("Digite dois números inteiros: ");
        Scanner sc = new Scanner(System.in);
        
        int num, num2;
        num = sc.nextInt();
        num2 = sc.nextInt();
        
        if(num %num2 ==0 || num2 %num ==0){
            System.out.printf("Os numeros %d e %d são multiplos.", num, num2);
        }else{
            System.out.printf("Os números %d e %d não são multiplos.", num, num2);
        }
        sc.close();
    }
    
}
