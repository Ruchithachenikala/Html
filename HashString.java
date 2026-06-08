import java.util.Scanner;
class HashString
{
    public static void main(String args[]){
    
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String s1="";
        String s2="";
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch=='#')
            {
                s1=s1+ch;
            }
            else
            {
                s2=s2+ch;
            }
        }
        System.out.print(s1.concat(s2));
        sc.close();
    }
}
