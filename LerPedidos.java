/*
 Com base na tabela abaixo, escreva um programa que leia o código de um item e a quantidade deste item. A
seguir, calcule e mostre o valor da conta a pagar.
 * @author cmaya
 */
import java.util.Scanner;
public class LerPedidos {
    public static void main(String[] args) {
        int cod, qtd;
        
        System.out.println("Faça seu pedido. Digite o código do produto e a quantidade:");
        Scanner sc = new Scanner(System.in);
        cod = sc.nextInt();
        qtd = sc.nextInt();
        float vlr = 0;
        
        if (cod == 1) {
            vlr = 4.00f;
        }
        else if (cod == 2) {
            vlr = 4.50f;
        }
        else if (cod == 3) {
            vlr = 5.00f;
        }
        else if (cod == 4) {
            vlr = 2.00f;
        }
        else if (cod == 5) {
            vlr = 1.50f;
        }
        else {
            System.out.println("Código inválido!");
            return; // encerra o programa se o código não existe
        }
        System.out.println("O seu pedido foi: R$" + (vlr*qtd));
        sc.close();
    }
       
}
