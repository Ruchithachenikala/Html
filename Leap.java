import java.util.*;
class Leap
{
    public static void main(String args[])
    {
        int year;
        System.out.println("Enter a year:");
        Scanner obj = new Scanner(System.in);
        year = obj.nextInt();
        if(year%400==0)
        {
            System.out.println(year + " is a leap year.");
        }
        else
        {
            if(year%4==0 && year%100!=0)
            {
            System.out.println(year + " is  a leap year.");
            }
            else
            {
                System.out.println(year + " is not a leap year");
            }
        obj.close();
        }
    }
}