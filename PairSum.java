import java.util.*;
class PairSum
{
    public static void main(String args[])
    {
        int a[]=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("enter target");
        int target=sc.nextInt();
        System.out.println("enter elements");
        for (int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0;i<a.length;i++)
        {
            for(int j=i+1;j<a.length;j++)
            {
                if(a[i]+a[j]==target)
                {
                    System.out.println("pair is"+i+","+j);
                    break;
                }
            }
            break;
        }
        sc.close();
    }
}