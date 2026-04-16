package atividades.lista5;

import java.util.Scanner;

public class atv5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero");
        int n, cont;
        cont = 0;
        n = sc.nextInt();
        while (cont < n) {
            cont = cont + 5;
            System.out.println("multiplos: " + cont);
        }
sc.close();

    }
}
