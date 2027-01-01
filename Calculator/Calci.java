

import java.util.Scanner;

public class Calci {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        float i, j;
        int a;
        float add, sub, mul, div, mod;
        System.out.println("Enter the value of i");
        i = sc.nextFloat();
        System.out.println("Enter the value of j");
        j = sc.nextFloat();
        System.out.println("Enter your choice");
        a = sc.nextInt();
        switch (a) {
            case 1:
                System.out.print("Add=");
                add = i + j;
                System.out.println(add);
                break;
            case 2:
                System.out.print("SUbtract=");
                sub = i - j;
                System.out.println(sub);
                break;
            case 3:
                System.out.print("Multiplication=");
                mul = i * j;
                System.out.println(mul);
                break;
            case 4:
                System.out.print("Division=");
                div = i / j;
                System.out.println(div);
                break;
            case 5:
                System.out.print("Modulus=");
                mod = i % j;
                System.out.println(mod);
                break;
            default:
                System.out.print("Wrong choice");
        }
        sc.close();
    }
}
