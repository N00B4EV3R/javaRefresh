import java.util.Scanner;

public class Task7 {
    public String reverse(String s) {
        char[] t = new char[s.length()];
        int k = s.length() - 1;
        for (int i = 0; i <= k; i++) {
            t[i] = s.charAt(k - i);
        }
        return new String(t);
    }

    public static void main(String[] args) {
        Task7 obj = new Task7();
        Scanner sc = new Scanner(System.in);
        System.out.print("Introdu textul: ");
        String text = sc.nextLine();
        System.out.printf("Textul \"%s\" inversat este \"%s\"",text,obj.reverse(text));
    }
}
