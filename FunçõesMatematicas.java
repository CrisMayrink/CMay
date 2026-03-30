import java.lang.Math;
import java.util.Locale;

public class FunçõesMatematicas {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        
        double x = 3.0;
        double y = 4.0;
        double z = -5.0;
        double A, B, C;
       
        
        A = Math.sqrt(x);/*raiz quadrada*/
        B = Math.sqrt(y);
        C = Math.sqrt(25.0);
        System.out.println("Raiz quadrada de " + x + " = " + A);
        System.out.println("Raiz quadrada de " + y + " = " + B);
        System.out.println("Raiz quadrada de 25 =" + C);
        
       
        
        A = Math.pow(x, y);/*raiz quadrada*/
        B = Math.pow(x, 2.0);
        C = Math.pow(5.0, 2.0);
        System.out.println(x + " elevado a " + y + " = " + A);
        System.out.println(x + " elevado ao quadrado " + B);
        System.out.println("5 elevado ao quadrado " + C);
        
        
        A = Math.abs(x);/*raiz quadrada*/
        B = Math.abs(z);
        System.out.println("Valor absoluto de " + y + " = " + A);
        System.out.println("Valor absoluto  de " + z + " = " + B);    
            
        
        
    }
}
