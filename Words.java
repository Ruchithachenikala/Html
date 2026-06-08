import java.util.*;
class WordsCount
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s=new String();
        s=sc.nextLine();
        int count=1;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch==' ')
            {
                count++;
            }
        }
        System.out.println("Number of words: "+count);
        sc.close();
    }
}