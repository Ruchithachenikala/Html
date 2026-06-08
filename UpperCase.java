import java.util.*;
class UpperCase
{
    public static void main(String args[])
    {
        int i;
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        char ch[]=s.toCharArray();
        ch[0]=Character.toUpperCase(ch[0]);
        for(i=1;i<s.length();i++)
        {
            if(ch[i-1]==' ')
            {
                ch[i]=Character.toUpperCase(ch[i]);
            }
        }
        ch.toString();
        System.out.println(ch);
        sc.close();
    }
}