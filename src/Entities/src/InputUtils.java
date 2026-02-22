import java.util.Scanner;

public class InputUtils {
    public static Double lerValor(Scanner enter, String msg) {
        while (true) {
            System.out.println(msg + ": ");
            try {
                return Double.parseDouble(enter.next().replace(",", "."));
            } catch (Exception e) {
                System.out.println("Valor inválido, tente novamente.");
            }

        }
    }
}
