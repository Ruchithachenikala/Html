import java.util.*;
class LargestDigit{
    public static void main(String args[])
    {
        int num,max=0;
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        while(num!=0)
        {
            int temp=num%10;
            if(temp>max)
            {
                max=temp;
            }
            num=num/10;
        }
        System.out.println(max);
    sc.close();
    }
}