import java.util.Scanner;
import java.util.Locale;
public class mediaPonderada {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de casos de testes: ");
        int n = sc.nextInt();             
        System.out.println("Digite os valores para n1, n2, n3 para cada caso");
        
        for (int i=0; i<n; i++) {
            System.out.println("Caso" + (i+1) + ": ");
            double n1 = sc.nextDouble();
            double n2 = sc.nextDouble();
            double n3 = sc.nextDouble(); 

            double media = (n1*2.0 + n2 *3.0 + n3 *5.0)/10.0;
            System.out.println("A média é: " + media);
        }
        sc.close();
    }
}
         

