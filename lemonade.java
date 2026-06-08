import java.util.*;
class lemonade{
    public static void main(String[] args)
    {
        int five=0,ten=0,twenty=0;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] bills=new int[n];
        for(int i=0;i<n;i++)
        {
            bills[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
        if(bills[i]==5)
        {
            five=five+1;
    
        }
        else if(bills[i]==10)
        {
            ten=ten+1;
            if(five==0)
            {
                System.out.println("false");
                return;
            }
            five=five-1;
        }
        else
        {
            if(five>0 && ten>0)
            {
                five=five-1;
                ten=ten-1;
            }
            else if(five>=3)
            {
                five=five-3;
                twenty=twenty+1;
            }
            else
            {
                System.out.println("false");
                return;
            }
        }
        }
        System.out.println("true");
    }
}
