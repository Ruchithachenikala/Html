import java.util.Scanner;
class Multiples10
{
    public static void main(String args[])
    {
        int a[]=new int[5];
        int index=0;
        Scanner sc=new Scanner(System.in);
        for (int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
            if(a[i]%10!=0)
            {
            a[index]=a[i];
            index++;
            }
    }
    }
}
