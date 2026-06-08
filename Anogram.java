import java.util.*;
class Anogram
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s1=new String();
        String s2=new String();
        s1=sc.nextLine();
        s2=sc.nextLine();
        int count=0;
        if(s1.length()==s2.length())
        {
            for(int i=0;i<s1.length();i++)
            {
                char ch1=s1.charAt(i);
                for(int j=0;j<s2.length();j++)
                {
                    char ch2=s2.charAt(j);
                    if(ch1==ch2)
                    {
                        count++;
                    }
                }
            }
        }
        if(s1.length()==count)
        {
            System.out.println("Anogram");

        }
        else{
            System.out.println("not a anogram");
        }
    
    }
}
