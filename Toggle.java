import java.util.*;
class Toggle
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        char ch[]=s.toCharArray();
        for(int i=0;i<ch.length;i++)
        {
            if(Character.isUpperCase(ch[i]))
            {  
                ch[i]=Character.toLowerCase(ch[i]);
            }
            else if(Character.isLowerCase(ch[i]))
            {
                ch[i]=Character.toUpperCase(ch[i]);
            }
            System.out.print(ch[i]);
        } 
        sc.close();
    }
}