import java.util.Scanner;
class SumArray
{
    public static void main(String args[])
    {
        int arr[]=new int[5];
        int sum=0,product=1;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array elements");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
            sum=sum+arr[i];
            product=product*arr[i];
        }
        System.out.println("sum of array elements:"+sum);
        System.out.println("product of array elements:"+product);
    }
}