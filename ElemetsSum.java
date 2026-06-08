import java.util.Scanner;
class ElementsSum
{
    public static void main(String args[])
    {
        int arr[]=new int[5];
        int evensum=0,oddsum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array elements");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2==0)
            {
                evensum=evensum + arr[i];
            }
            else
            {
                oddsum=oddsum+arr[i];
            }
        }
        
        System.out.println("even elements sum:"+evensum);
        System.out.println("odd  elements sum"+oddsum);
    }
}
