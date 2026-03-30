import java.util.Scanner;


public class EntradaDados {
    public static void main(String[] args) {
        /*caso queira usar o "." no lugar de "," para decimais, tem que importar o Locale e
        acrescentar apos o psvm Locale.setDefaut(Locale.US); -> 5,0 = 5.0
        */
        System.out.println("Digite uma palavras: ");
        Scanner sc =  new Scanner(System.in);
        
                String x;
                x = sc.next();
                System.out.println("Você digitou: " + x  + ".");
                
        System.out.println("Digite um número inteiro: ");
        Scanner dc = new Scanner(System.in);
                int y;
                y = dc.nextInt();/*se a variavel for do tipo double= netDouble*/
                System.out.println(" Você digitou: " + y +".");
        System.out.println("Digite um caracter qualquer: ");
        Scanner ch = new Scanner(System.in);
                char z;
                z = ch.next().charAt(0);/*se a variavel for do tipo char*/
                System.out.println(" Você digitou: " + z +".");       
                
                sc.close(); /* toda vez que abrir o scanner, tem que fechar no final*/
    }
}
