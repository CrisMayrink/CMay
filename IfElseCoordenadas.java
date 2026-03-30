/* @author cmaya  */
import java.util.Scanner;
public class IfElseCoordenadas {
    public static void main(String[] args) {
        System.out.println("Digite coordenadas X,Y:");       
        Scanner sc = new Scanner(System.in);        
        float x = sc.nextFloat();
        float y = sc.nextFloat();
        
        
        if(x >0.0 && y>0.0){
            System.out.println("Eixo Q1");
        }else if (x>0.0 && y<0.0){
            System.out.println("Eixo Q4");
        }else if (x <0.0 && y <0.0){
            System.out.println("Eixo Q3");
        }else if (x <0.0 && y >0.0){
            System.out.println("Eixo Q2");
        }else{
            System.out.println("Entrada inválida");
        }                
        sc.close();        
        
    }
}
