import java.util.*;
class EquilibriumIndex{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int totalsum=0,leftsum=0;
        int nums[]=new int[5];
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=sc.nextInt();
        }
        for(int i=0;i<nums.length;i++)
        {
            totalsum=totalsum-nums[i];

            if(leftsum==totalsum)
            {
                System.out.println(i);
                return;
            }
            leftsum=leftsum+nums[i];
        }
        System.out.println("No equilibrium index");
    }
}