import java.util.*;
class Magic{
    public static void main(String args[])
    {
        int num;
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        while(num>=10)
        {
            int sum=0;
            while(num!=0)
            {
                int temp=num%10;
                sum=sum+temp;
                num=num/10;
            }
            num=sum;
        }
        if(num==1)
        {
            System.out.println("it is a magic number");
        }
        else
        {
            System.out.println("it is  not a magic number");
        }
    sc.close();
    }
}