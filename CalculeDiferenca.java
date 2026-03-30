/*
 calculando a diferença do produto de a,b por c,d com entrada de dados
 * @author cmaya
 */

import java.util.Scanner;
public class CalculeDiferenca {
    public static void main(String[] args) {
        System.out.println("Digite quatro numeros inteiros: ");
        Scanner sc = new Scanner(System.in);
        
        int A, B, C, D;
        A = sc.nextInt();
        B = sc.nextInt();
        C = sc.nextInt();
        D = sc.nextInt();
        
        double diferenca = (A*B - C*D);
        
        System.out.println("A diferença entre os produtos de A,B e C,D é: " + diferenca);
        
        sc.close();
        
      
    }
}
