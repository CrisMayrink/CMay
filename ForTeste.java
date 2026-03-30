/* @author cmaya  */
import java.util.Scanner;
public class ForTeste {
    public static void main(String[] args) {
        System.out.println("Digite um numero inicial:");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
       
        int soma = 0;
        for(int i=0; i<N; i++){
            int x = sc.nextInt();
            soma = soma + x;        
        }
        System.out.println(soma);
        sc.close();
    }
}
