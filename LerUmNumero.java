/*
 Fazer um programa para ler um número inteiro, e depois dizer se este número é negativo ou não.
 * @author cmaya
 */
import java.util.Scanner;
public class LerUmNumero {
    public static void main(String[] args) {
        System.out.println("Digite um número inteiro: ");
        Scanner sc = new Scanner(System.in);
        
        int num;
        num = sc.nextInt();
        
        if(num < 0){
            System.out.printf("O numero %d é negativo.", num);
        }else{
            System.out.printf("O número %d é positivo.", num);
        }
        sc.close();
    }
    
}
