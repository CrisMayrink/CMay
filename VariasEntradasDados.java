
import java.util.Locale;
import java.util.Scanner;

public class VariasEntradasDados {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        System.out.println("Digite uma palavra qualquer,  número inteiro e um número decimal: ");
        Scanner sc = new Scanner(System.in);

        String x;
        int y;
        double z;

        x = sc.next();
        y = sc.nextInt();
        z = sc.nextDouble();
        System.out.println("Dados digitados:");
        System.out.println( x);
        System.out.println( y);
        System.out.println( z);
        
        sc.close(); /* toda vez que abrir o scanner, tem que fechar no final*/
    
    
    }
    
}
