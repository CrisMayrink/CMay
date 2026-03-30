/*
 Fazer um programa que leia três valores com ponto flutuante de dupla precisão: A, B e C. Em seguida, calcule e
mostre:
a) a área do triângulo retângulo que tem A por base e C por altura.
b) a área do círculo de raio C. (pi = 3.14159)
c) a área do trapézio que tem A e B por bases e C por altura.
d) a área do quadrado que tem lado B.
e) a área do retângulo que tem lados A e B
 * @author cmaya
 */
import java.util.Locale;
import java.util.Scanner;
public class CalcularArea2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        System.out.println("Entre com  três valores decimais com duas casas: ");
        Scanner sc = new Scanner(System.in);
        
        double A, B, C;
        
        A = sc.nextDouble();
        B = sc.nextDouble();
        C = sc.nextDouble();
        
        System.out.printf("TRIANGULO: %.2f%n", (A*C) / 2);
        System.out.printf("CIRCULO: %.2f%n", Math.PI * Math.pow(C, 2));
        System.out.printf("TRAPEZIO: %.2f%n",((A + B)*C)/2);
        System.out.printf("QUADRADO: %.2f%n", B*B);
        System.out.printf("RETANGULO: %.2f%n", A*B);
        
        sc.close();
    }
}
