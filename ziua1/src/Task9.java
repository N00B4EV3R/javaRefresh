import java.util.Scanner;

public class Task9 {
    int factorial(int n){
        if (n<=1) return 1;
    return n * factorial(n-1);
    }
    public static void main(String[] args) {
        Task9 obj = new Task9();
        Scanner sc = new Scanner(System.in);
        int n=-1;
        while(n<0){
            System.out.print("Introdu valoarea lui n(n>=0): ");
            n = sc.nextInt();
        }
        sc.close();
        System.out.printf("Factorialul lui %d este %d",n,obj.factorial(n));
    }
}
