/* @author cmaya  */
import java.util.Scanner;
public class WhileSenha {
    public static void main(String[] args) {
        System.out.println("Digite sua senha:");       
        Scanner sc = new Scanner(System.in);
        int senha = 2002;
        int scEntry = sc.nextInt();
        
        
        while (scEntry != senha){
            System.out.println("senha inválida");
            scEntry = sc.nextInt();
        }
        System.out.println("Senha correta. Seja bem vindo!");
        sc.close();
    }
}
