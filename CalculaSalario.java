/*
 Exercício 04
Correção: https://github.com/acenelio/nivelamento-java/blob/master/src/uri1008.java
Fazer um programa que leia o número de um funcionário, seu número de horas trabalhadas, o valor que recebe por
hora e calcula o salário desse funcionário. A seguir, mostre o número e o salário do funcionário, com duas casas
decimais
*/
import java.util.Locale;
import java.util.Scanner;
public class CalculaSalario {
    public static void main(String[] args) {
        Locale.setDefault(Locale. US);
        System.out.println("***Cálculo horas trabalhadas por funcionário*** ");
        Scanner sc = new Scanner(System.in);
        int numFunc;
        double ht, sh, salario;
        
        System.out.println("Entre com o número do funcionário: ");
        numFunc = sc.nextInt();
        
        System.out.println("Entre com o número de horas trabalhadas: ");
        ht = sc.nextDouble();
       
        System.out.println("Entre com o valor por hora trabalhada: ");
        sh = sc.nextDouble();
        
        salario = ht*sh;
        System.out.println("O número do funcionário é " + numFunc + " e ele receberá R$ " + salario);
        
        sc.close();
    }
}
