import java.util.Scanner;
class Index
{
    public static void main(String args[])
    {
        int a[]=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array elements:");
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("Enter the element to find the index:");
        int target=sc.nextInt();
        for(int i=0;i<a.length;i++)
        {
            if(a[i]==target)
            {
                System.out.println("index of the given element:"+i);
            }
        }
    }
}