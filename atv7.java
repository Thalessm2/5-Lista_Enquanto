package Lista5_Enquanto;

import java.util.Scanner;

public class atv7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma = 1;
        int cont;
        int n;
        System.out.println("Escreva um numero");
        n = sc.nextInt();
        cont = 0;
        while (cont < n) {
            soma = cont + (cont + 1);
            System.out.println("O resultado da soma é:" + (soma));
            cont++;
        }
        sc.close();
    }
}


