import java.util.Scanner;

import static java.lang.Integer.MAX_VALUE;
import static java.lang.Integer.MIN_VALUE;

public class Opgave2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Indtast et tal: ");
        int antal = scanner.nextInt();

        int storsteTal = MIN_VALUE;
        int mindsteTal = MAX_VALUE;
        int ligeTal = 0;
        int uligeTal = 0;
        int count = 0;

        for (int i = 1; i <= antal; i++) {
            int tal = scanner.nextInt();
            if (tal > storsteTal) {
                storsteTal = tal;
                count ++;
            }
            if (tal < mindsteTal) {
                mindsteTal = tal;
            }

            if(tal % 2 == 0) {
                ligeTal += tal;

            } else {
                uligeTal += tal;
            }
        }

        System.out.println("Det største tal er: " + storsteTal);
        System.out.println("Det største tal blev indtastet " + count + " gange");
        System.out.println("Det mindste tal er: " + mindsteTal);
        System.out.println("Summen af lige tal er: " + ligeTal);
        System.out.println("Summen af ulige tal er: " + uligeTal);


    }
}
