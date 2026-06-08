import java.util.Scanner;
class MatricesProduct
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int r1,c1,r2,c2;
        System.out.println("Enter rows and columns of first matrix:");
        r1=sc.nextInt();
        c1=sc.nextInt();
        System.out.println("Enter rows and columns of second matrix:");
        r2=sc.nextInt();
        c2=sc.nextInt();
        if(c1==r2)
        {
        int a[][]=new int[r1][c1];
        int b[][]=new int[r2][c2];
        int pro[][]=new int[r1][c2];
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
        System.out.println("product of matrices:");
        for(int i=0;i<r1;i++)
        {
            for(int j=0;j<c2;j++)
            {
                pro[i][j]=0;
                for(int k=0;k<c1;k++)
                {
                    pro[i][j]=pro[i][j]+a[i][k]*b[k][j];
                }
                System.out.print(pro[i][j]+" ");
            }
            System.out.println();
        }
    }
    else
        {
            System.out.println("product not possible");
        }
    sc.close();
}
}
