import java.util.*;
class Reverse
{
    public static void main(String args[])
    {
        String str;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        str=sc.nextLine();

            for(int j=str.length()-1;j>=0;j--)
            {
                char ch=str.charAt(j);
                System.out.print(ch);
            }
        
    }
}