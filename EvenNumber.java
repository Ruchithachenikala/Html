import java.util.*;
class EvenNumber
{
    public static void main(String args[])
    {
        int num;
        System.out.println("Enter a number:");
        Scanner obj = new Scanner(System.in);
        num = obj.nextInt();
        for(int i=2;i<=num;i+=2)
        {
            System.out.println(i);
    
        }
    }
}