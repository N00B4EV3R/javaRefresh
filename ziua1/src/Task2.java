import java.util.Scanner;

public class Task2 {

    public int sumaDigits(int n){
        int s=0;
        while(n>0){
            s+=n%10;
            n/=10;
        }
        return s;
    }

    public static void main(String[] args) {
        Task2 t=new Task2();
        Scanner sc = new Scanner(System.in);
        int n=0;
        while(n<=0){
            System.out.print("Introdu valorea lui n: ");
            n=sc.nextInt();
        }
        sc.close();
        System.out.printf("Suma cifrelor numarului %d este %d",n,t.sumaDigits(n));
    }
}
