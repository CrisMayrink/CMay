
import java.util.Locale;


public class NovoExercicio {
    
    public static void main(String[] args) {
        String produto1 = "Computador";
        String produto2 = "Office desk";
        
        int age = 30;
        int code = 5290;
        char genero = 'F';
        
        double price1 = 2100.0;
        double price2 = 650.50;
        double measure = 53.234567;
        
        System.out.printf("Products:%n" + "%s which price is $ %.2f%n" + "%s, which price is U$ %.2f%n" + "%nRecord: %d years old, code %d and gender %s.%n", produto1, price1,  produto2, price2, age, code,genero );
        System.out.printf("%nMeasure with eight decimal places: %f%n", measure);
        System.out.printf("Rouded (three decimal places): %.2f%n", measure);
        
        Locale.setDefault(Locale.US);
        System.out.printf("US decimal point: %.3f%n", measure );      
    }
}
