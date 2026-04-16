package Lista5_Enquanto;

import java.util.Scanner;

public class atv8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, cont, n2, media;
        cont = 0;
        media = 5;
        n2 = 0;
        while (cont < 5) {
            System.out.println("Escreva sua nota");
            n1 = sc.nextInt();
            n2 = n1;
            cont++;
        }
        media = (n2 / 5);
        System.out.println("A media das suas notas sao de " + media);
        sc.close();
    }
}
