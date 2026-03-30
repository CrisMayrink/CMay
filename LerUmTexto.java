/*
 ler um texto até a quebra de linha, qdo vc usa um comando de leitura diferente do nextLine e dá alguma
quebra de linha, essa quebra (enter) fica pendente na entrada padrão. Se vc fizer um nextLine na sequencia, ele
vai ser absorvido pelo quebra de linha pendente. Tem que incluir um nextLine extra/vazio antes da entrada que tem que
ser lida. isso é limpar o buffer de leitura
 */
import java.util.Scanner;
public class LerUmTexto {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        
        int x;
        String s1, s2, s3;
        
        x = sc.nextInt();
        sc.nextLine();
        s1 =  sc.nextLine();
        s2 =  sc.nextLine();
        s3 =  sc.nextLine();
        
        System.out.println("Dados digitados: ");
        System.out.println(x);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        
        sc.close();
        
    }
    
}
