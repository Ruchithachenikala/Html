import java.util.*;
class cookie
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n,m;
        n=sc.nextInt();
        m=sc.nextInt();
        
        int[] g=new int[n];
        int[] s=new int[m];
        for(int i=0;i<g.length;i++)
        {
            g[i]=sc.nextInt();
        }
        for(int j=0;j<s.length;j++)
        {
            s[j]=sc.nextInt();
        }
        int count=0;
        for(int i=0;i<g.length;i++)
        {
            for(int j=0;j<s.length;j++)
            {
                if(s[j]>=g[i])
                {
                    count++;
                    i++;
                }
            }
        }
        System.out.println(count);
    }
}