import java.util.Scanner;
import java.util.StringTokenizer;

public class Task8 {
    public int countWords(String s){
        StringTokenizer st = new StringTokenizer(s," ");
        int count = 0;
        while (st.hasMoreTokens()) {
            count++;
            String word = st.nextToken();
        }
        return count;
    }

    public static void main(String[] args) {
        Task8 obj = new Task8();
        Scanner sc = new Scanner(System.in);
        System.out.print("Introdu textul: ");
        String text = sc.nextLine();
        System.out.printf("Textul \"%s\" are %d cuvinte",text,obj.countWords(text));
    }
}
