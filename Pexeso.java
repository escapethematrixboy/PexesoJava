import java.util.Random;
import java.util.Scanner;

public class Pexeso {

    static char[] symbols = {'A','A','B','B','C','C','D','D'};
    static boolean[] revealed = new boolean[8];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        shuffle();

        System.out.println("Pexeso – najdi všechny dvojice.");
        System.out.println();

        while (!allRevealed()) {
            printBoard();

            System.out.print("Vyber první pozici (0–7): ");
            int first = sc.nextInt();

            System.out.print("Vyber druhou pozici (0–7): ");
            int second = sc.nextInt();

            if (first == second || first < 0 || second < 0 || first > 7 || second > 7) {
                System.out.println("Neplatná volba.");
                continue;
            }

            System.out.println("Odkryté symboly: "
                    + symbols[first] + " a " + symbols[second]);

            if (symbols[first] == symbols[second]) {
                revealed[first] = true;
                revealed[second] = true;
                System.out.println("Dvojice nalezena.");
            } else {
                System.out.println("Dvojice nenalezena.");
            }

            System.out.println();
        }

        System.out.println("Všechny dvojice byly odkryty.");
        sc.close();
    }

    static void shuffle() {
        Random rnd = new Random();
        for (int i = 0; i < symbols.length; i++) {
            int j = rnd.nextInt(symbols.length);
            char temp = symbols[i];
            symbols[i] = symbols[j];
            symbols[j] = temp;
        }
    }

    static void printBoard() {
        System.out.print("Stav: ");
        for (int i = 0; i < symbols.length; i++) {
            if (revealed[i]) {
                System.out.print(symbols[i] + " ");
            } else {
                System.out.print("* ");
            }
        }
        System.out.println();
    }

    static boolean allRevealed() {
        for (boolean b : revealed) {
            if (!b) return false;
        }
        return true;
    }
}
