import java.util.*;
class DigitsSum
{
    public static void main(String[] args) 
    {
        int num,n,sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        num= sc.nextInt();
        while (num!=0) 
        {
            n= num % 10; // Add the last digit to sum
            sum = sum + n; // Remove the last digit from num
            num = num / 10;
        }
        System.out.println("Sum of digits is: " + sum);
    }
}