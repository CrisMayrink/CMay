/*
 Com base na tabela abaixo, escreva um programa que leia o código de um item e a quantidade deste item. A
seguir, calcule e mostre o valor da conta a pagar.
 * @author cmaya
 */
import java.util.Scanner;
public class ValorImposto {
    public static void main(String[] args) {
        System.out.println("Informe o valor do salário:");
        Scanner sc = new Scanner(System.in);
        double sal = sc.nextDouble();
        double imposto;
                        
               
        if (sal <= 2000.00) {
            imposto = 0.0;
        } else if (sal <= 3000.00) {
            imposto = (sal-2000.00)*0.08;          
        } else if (sal <= 4500.00) {           
            /* 1000 entre 2000 e 3000 -> 8%*/
            imposto = 1000*0.08;
            /*o resto entre 3000 e o sal -. 18%*/
            imposto += (sal - 3000.00)*0.18;
            
        } else{                      
            /* 1000 entre 2000 e 3000 -> 8%*/
            imposto = 1000.00*0.08;
            /*o resto entre 3000 e o sal * 18%*/
            imposto += 1500.00*0.18;
            /* o restante acima de 4500.00 * 28%*/
            imposto += (sal - 4500.00) *0.28;
                     }
        System.out.printf("Valor do imposto é %.2f%n.", imposto);
        sc.close();
    }
}
/*              double imposto;
		if (salario <= 2000.0) {
			imposto = 0.0;
		}
		else if (salario <= 3000.0) {
			imposto = (salario - 2000.0) * 0.08;
		}
		else if (salario <= 4500.0) {
			imposto = (salario - 3000.0) * 0.18 + 1000.0 * 0.08;
		}
		else {
			imposto = (salario - 4500.0) * 0.28 + 1500.0 * 0.18 + 1000.0 * 0.08;
		}

		if (imposto == 0.0) {
			System.out.println("Isento");
		}
		else {
			System.out.printf("R$ %.2f%n", imposto);
		}*/