import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);
        int n=0;
        while(n<=0){
            System.out.print("Introdu valorea lui n: ");
            n=sc.nextInt();
        }
        sc.close();
        System.out.printf("Toate numerele pare de la 1 pana la %d sunt: ",n);
        for (int i = 1; i <= n; i++) {
            if(i%2==0){System.out.print(i+" ");}
        }
    }
}
