import java.util.Scanner;
class Replace
{
    public static void main(String args[])
    {
        int a[]=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0;i<4;i++)
        {
            if(a[i]<a[i+1])
            {
                a[i]=a[i+1];
            }
            else
            {
                a[i]=-1;
            }
        }
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }
        sc.close();
    }
}