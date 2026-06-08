import java.util.*;
class ReverseWordsInString
{
public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    String s=new String();
    s=sc.nextLine();
    String res="";
    int start=0;
    for(int i=0;i<s.length();i++)
    {
        char ch=s.charAt(i);
        if(ch==' ')
        {
            for(int j=i-1;j>=start;j--)
            {

                
            res=res+s.charAt(j);
            }
            start=i+1;
        }
    }
    for(int j=s.length()-1;j>=start;j--)
            {
                
            res=res+s.charAt(j);
            }
    System.out.println(res);
    sc.close();
}
}