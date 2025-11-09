import java.util.Scanner;

public class PalotesDecimal {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Introduce un número decimal: ");
            String numero = sc.nextLine();

            int i = 0;
            while (i < numero.length()) {
                char c = numero.charAt(i);

                if (c == '.') {
                    System.out.print(" . ");
                } else {
                    int digito = c - '0';
                    int j = 0;
                    while (j < digito) {
                        System.out.print("|");
                        j++;
                    }
                    System.out.print(" ");
                }

                i++;
            }
        }
    }
}
