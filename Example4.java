import java.util.Scanner;
class Example4
{
    public static void main(String args[])
    {
        int rno[][]=new int [2][2];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter elements in 2D array:");
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
            {
                rno[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
            {
                if(i==j)
                {
                    System.out.print(rno[i][j]+" ");
                }
            }
        }
    sc.close();
    }
}