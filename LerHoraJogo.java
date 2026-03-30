/*
 Leia a hora inicial e a hora final de um jogo. A seguir calcule a duração do jogo, sabendo que o mesmo pode
começar em um dia e terminar em outro, tendo uma duração mínima de 1 hora e máxima de 24 horas.
 * @author cmaya
 */
import java.util.Scanner;
public class LerHoraJogo {
    public static void main(String[] args) {
        System.out.println("Digite a hora inicial e a final do jogo: ");
        Scanner sc = new Scanner(System.in);
        
        int hrInicio, hrFinal, duracao;
        hrInicio = sc.nextInt();
        hrFinal = sc.nextInt();
        
        if (hrInicio < hrFinal){
            duracao = hrFinal - hrInicio;
        }else{
            duracao = 24- hrInicio + hrFinal;
        }
        
        System.out.println("O jogo durou: "+ duracao + " horas.");
        
        
        sc.close();
    }
    
}
