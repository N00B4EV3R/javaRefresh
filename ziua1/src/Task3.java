import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=0;
        while(n<5){
            System.out.print("Introdu valorea lui n (n>=5): ");
            n=sc.nextInt();
        }
        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Introdu valorea lui v[%d]: ",i);
            v[i]=sc.nextInt();
        }
        int ma=v[0];
        for (int i = 1; i < n; i++) {
            if(v[i]>ma){
                ma=v[i];
            }
        }
        System.out.println(ma);
    }
}
