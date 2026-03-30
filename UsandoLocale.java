import java.util.Locale;

public class UsandoLocale {
    public static void main(String[]args){
        Locale.setDefault(Locale.US);
        double x = 10.35785;
        String nome = "Maria";
        int idade = 31;
        double renda = 4000.0;
        System.out.println(x);
        System.out.printf("%.2f%n", x);
        System.out.printf("%.4f%n", x);
        System.out.println("O resultado é "+ x + " metros.");
        System.out.printf("O resultado é %.2f metros.%n", x);
        System.out.printf("%s tem %d anos e ganha R$ %.2f reais%n", nome, idade, renda);
              
             
        
    }
    
}
