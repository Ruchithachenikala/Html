import java.util.Scanner;
class SumMatrices
{
    public static void main(String args[])
    {
        int r1,c1,r2,c2;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter rows and columns of first matrix:");
        r1=sc.nextInt();
        c1=sc.nextInt();
        System.out.println("Enter rows and columns of second matrix:");
        r2=sc.nextInt();
        c2=sc.nextInt();
        if(r1==r2 && c1==c2)
        {
        int a[][]=new int[r1][c1];
        int b[][]=new int[r2][c2];
        int sum[][]=new int[r1][c1];
        System.out.println("Enter elements of first matrix:");
        for(int i=0;i<r1;i++)
        {
            for(int j=0;j<c1;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter elements of second matrix:");
        for(int i=0;i<r2;i++)
        {
            for(int j=0;j<c2;j++)
            {
                b[i][j]=sc.nextInt();
            }
        }
        System.out.println("Sum of matrices:");
        for(int i=0;i<r1;i++)
        {
            for(int j=0;j<c1;j++)
            {
                sum[i][j]=a[i][j]+b[i][j];
                System.out.print(sum[i][j]+" ");
            }
            System.out.println();
        }
        }
        else
        {
            System.out.println("sum not possible");
        }
        sc.close();
    }
}