/* @author cmaya  */
import java.util.Scanner;
public class IfElseCombustivel {
    public static void main(String[] args) {
        System.out.println("Qual o combustível de sua preferência:"); 
        System.out.print("1 - Alcool\n2 - Gasolina\n3 - Diesel\n4 - Sair\n");
        
        int alcool = 0;
        int gasolina = 0;
        int diesel = 0;
        
        Scanner sc = new Scanner(System.in);        
        int escolha = sc.nextInt();
                
        
        while (escolha != 4){
            if(escolha == 1){
                alcool ++;
            } else if (escolha == 2){
                gasolina ++;                
            } else if ( escolha == 3){
                diesel ++;
            }else{
                System.out.println("Escolha inválida, tente novamente.");
            }
            
            escolha = sc.nextInt();     
        }     
        System.out.println("Muito Obrigada!");
        System.out.println("Alcool: " + alcool);
        System.out.println("Gasolina: " + gasolina);
        System.out.println("Diesel: " + diesel);
                        
        sc.close();        
    }

}

