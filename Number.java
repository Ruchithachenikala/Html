import java.util.Scanner;
class Number
{
    public static void main(String args[])
    {
        int num;
        System.out.println("Enter a number:");
        Scanner obj=new Scanner(System.in);
        num=obj.nextInt();
        if(num>0)
        {
            System.out.println("The number is positive.");
        }
        else if(num<0)
        {
            System.out.println("The number is negative.");
        }
        else
        {
            System.out.println("The number is zero.");
        }
    }
}