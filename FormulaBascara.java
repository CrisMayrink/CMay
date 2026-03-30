public class FormulaBascara {
    public static void main(String[] args) {
        double x1, x2, a, b, c, delta;
        a = 1.0;
        b = -3.0;
        c = 2.0;
        
        delta = Math.pow(b,2.0) - 4*a*c;
        
        x1 = (-b + Math.sqrt(delta)) / (2.0*a);
        x2 =  (-b - Math.sqrt(delta)) / (2.0*a);
        
        System.out.println("Delta = "+ delta);
        
        System.out.println("x1 = "+ x1);
        System.out.println("x2 = "+ x2);
        
        /*calculando com if*/
        
        if (delta < 0) {
            System.out.println("Não existem raízes reais.");
        } else {
            double y1 = (-b + Math.sqrt(delta)) / (2 * a);
            double y2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("Calculando com o 'if':");
            System.out.println("y1 = " + y1);
            System.out.println("y2 = " + y2);
        }
        
    }
}
