import java.util.Scanner;
class PriorElement
{
    public static void main(String args[])
    {
        int a[]=new int[5];
        int count=1;
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=1;i<a.length;i++)
        {
            if(a[i-1]<a[i])
            {
                count++;
            }
        }
        System.out.println("count:"+count);
    }
}