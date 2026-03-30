/* @author cmaya  */
import java.util.Scanner;
public class WhileTeste {
    public static void main(String[] args) {
        System.out.println("Digite um  número inteiro");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int soma = 0;
        
        while (x != 0){
            soma += x; 
            x = sc.nextInt();
        }
        System.out.println(soma);
        sc.close();
    }
}
