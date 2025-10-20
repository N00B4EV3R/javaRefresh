import java.util.Scanner;

public class Task10 {
    boolean isPrime(int n){
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Task10 t = new Task10();
        Scanner sc = new Scanner(System.in);
        int n=0;
        while(n<=0){
            System.out.print("Introdu valoarea lui n(n>0): ");
            n = sc.nextInt();
        }
        sc.close();
        String s;
        if(t.isPrime(n)) s="este"; else s = "nu este";
        System.out.printf("Numarul %d %s prim",n,s);

    }
}
