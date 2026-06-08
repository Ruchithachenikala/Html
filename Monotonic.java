import java.util.*;
class Monotonic
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[5];
        boolean flag1=true,flag2=true;
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }  
        for(int i=0;i<a.length-1;i++)
        {
            if(a[i]<a[i+1])
            {
                flag1=true;
            }
            else
            {
                flag1=false;
                break;
            }
        }
        for(int i=0;i<a.length-1;i++)
        {
            if(a[i]>a[i+1])
            {
                flag2=true;
            }
            else
            {
                flag2=false;
                break;
            }
        }
        if(flag1==true || flag2==true)
        {
            System.out.println("Monotonic");
        }
        else
        {
            System.out.println("Not Monotonic");
        }
        sc.close();
    }
}