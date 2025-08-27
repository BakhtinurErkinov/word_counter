import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Добро пожаловать");
        Scanner scan = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String str = scan.nextLine();
        System.out.print("Введите число n: ");
        int n = scan.nextInt();
        String[] words = str.split("\\s+");

        System.out.println("Число n = " + n);

        for (int i = 0; i < words.length; i++) {
            if (words[i] != null) {
                int count = 1;
                for (int j = i + 1; j < words.length; j++) {
                    if (words[i].equals(words[j])) {
                        words[j] = null;
                        count++;
                    }
                }
                if (count == n) {
                    System.out.println("Результат: " + words[i]);
                }

            }
        }

    }
}