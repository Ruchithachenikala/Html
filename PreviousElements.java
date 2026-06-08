import java.util.Scanner;
class PreviousElement
{
    public static void main(String args[])
    {
        int count=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=1;i<n;i++)
        {
            if(arr[i]>arr[i-1])
            {
                count++;
            }
        }
        System.out.println("elements are greater than the previous elements:"+count);
        sc.close();
    }
}
