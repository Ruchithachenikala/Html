import java.util.*;
class Swap2
{
    public static void main(String[] args)
    {
        int a, b;
        System.out.println("Enter two numbers to swap:");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping a="+a+" b="+b);
    }
}