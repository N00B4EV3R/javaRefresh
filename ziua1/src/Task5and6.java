import java.util.Scanner;

public class Task5and6 {
    static class Calculator{
        Calculator(){}
        public double add(double a,double b){return a+b;}
        public double sub(double a,double b){return a-b;}
        public double mul(double a,double b){return a*b;}
        public double div(double a,double b){return a/b;}
        public int mod(int a,int b){return a%b;}
    }

    public static void main(String[] args) {
        int k=7;
        double a=0,b=0;
        Calculator calc = new Calculator();
        Scanner sc = new Scanner(System.in);
        while(k!=0){
            System.out.println("0 - Exit\n1 - Aduna 2 numere\n2 - Scade 2 numere\n3 - Inmulteste 2 numere\n4 - Imparte 2 numere\n5 -  Afla restul impartirii a 2 numere");
            System.out.println("Introdu valoarea lui k (0-5): "); k=sc.nextInt();
            if(k>=1 && k<=5){
            System.out.print("Introdu a: ");
            a=sc.nextDouble();
            System.out.print("Introdu b: ");
            b=sc.nextDouble();}
        switch (k){
            case 1: System.out.printf("%f + %f = %f\n ",a,b,calc.add(a,b)); break;
            case 2: System.out.printf("%f - %f = %f\n ",a,b,calc.sub(a,b)); break;
            case 3: System.out.printf("%f * %f = %f\n ",a,b,calc.mul(a,b)); break;
            case 4: System.out.printf("%f / %f = %f\n ",a,b,calc.div(a,b)); break;
            case 5: System.out.printf("%d %% %d = %d\n ",(int)Math.round(a),(int)Math.round(b),calc.mod((int)Math.round(a),(int)Math.round(b))); break;
            default: break;

        }
        }
    }
}
