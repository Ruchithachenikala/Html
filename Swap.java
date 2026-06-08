import java.util.*;
class Swap
{
    public static void main(String[] args)
    {
        int a, b, swap;
        System.out.println("Enter two numbers to swap:");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        swap=a;
        a=b;
        b=swap;
        System.out.println("After swapping a="+a+"b="+b);
        sc.close();
    }
}