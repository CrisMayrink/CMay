/*
 encontre o raio de um círculo
 * @author cmaya
 */
import java.util.Locale;
import java.util.Scanner;
public class RaioCirculo {
    
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double pi = 3.14159;
       
        System.out.println("Digite o valor do raio: ");
        double raio = sc.nextDouble();
        
        double area = pi * raio * raio;
        
        System.out.printf("Área : %.4f",  area);
        
        sc.close();
        
    }
       
    
}
