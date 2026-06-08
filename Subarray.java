import java.util.*;
class SubArray
{
    public static void main(String args[])
    {
        int arr[]=new int[5];
        int count=1,maxlength=0;
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]<arr[i+1])
            {
                count++;
            }
            else{
                count=1;
            }
            if(count>maxlength)
            {
            maxlength=count;
            }
        }
        System.out.println(maxlength);
        sc.close();

    }

}