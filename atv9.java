package Lista5_Enquanto;

import java.util.Scanner;

public class atv9 {
    public static void main(String[] args) {
        int soma;
        int cont;
        cont = 0;
        soma = cont;
        while (cont < 50) {
            cont = cont + 2;
            soma = soma + cont;
        }
        System.out.println("O resultado da soma de todos os numeros pares de 1 ate 50 é de:" + soma);
    }
}
