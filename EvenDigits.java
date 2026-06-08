import java.util.Scanner;
class EvenDigits
{
    public static void main(String args[])
    {
        int count=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=sc.nextInt();
        while(num!=0)
        {
            int temp;
            temp=num%10;
            if(temp%2!=0)
            {
                count++;
            }
            num=num/10;
        }
        System.out.println("count 0f even digits:"+count);
    }
}