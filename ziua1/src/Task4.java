import java.util.Scanner;

public class Task4 {
    public boolean isPalindrom(String t){
        int k=0;
        while(k<t.length()){
            if(t.charAt(k)==t.charAt(t.length()-k-1)) k++; else return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Task4 t=new Task4();
        Scanner sc = new Scanner(System.in);
        System.out.print("Introdu cuvantul: ");
        String text=sc.next();
        if(t.isPalindrom(text))
            System.out.printf("Cuvantul %s este palindrom",text);
            else System.out.printf("Cuvantul %s nu este palindrom",text);
        }
}
