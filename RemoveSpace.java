import java.util.*;
class RemoveSpace
{
    public static void main(String args[])
    {
        int i;
        String result="";
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        for(i=0;i<s.length();i++)
        {
        char c=s.charAt(i);
        if(c!=' ')
        {
            result=result+ c;
        }
        }
        System.out.println(result);
        sc.close();
    }
}