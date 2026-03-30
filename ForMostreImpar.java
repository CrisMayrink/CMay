/*
 Leia um valor inteiro X (1 <= X <= 1000). Em seguida mostre os ímpares de 1 até X, um valor por linha, inclusive o
X, se for o caso.
 * @author cmaya
 */
import java.util.Scanner;
public class ForMostreImpar {
    public static void main(String[] args) {
        System.out.println("Digite um numero:" );
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
               
        for(int i=1; i<=n; i++){
            if( i %2 != 0){ /*verifica se é impar*/
                System.out.println(i);    
            }
        }      
            
        sc.close();
        
    }
}   
         

