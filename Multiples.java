import java.util.Scanner;
class Multiples
{
    public static void main(String args[])
    {
        int arr[]=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array elements");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%3==0)
            {
                continue;
            }
        System.out.println(arr[i]);
        }
    }
}
