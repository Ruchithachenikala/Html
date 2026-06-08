import java.util.*;
class Smallest
{
    public static void main(String[] args)
    {
    int a,b,c,d;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter four numbers");
    a=sc.nextInt();
    b=sc.nextInt();
    c=sc.nextInt();
    d=sc.nextInt();
    if(a<b && a<c && a<d){
        System.out.println(" a is Smallest number");
    }
    else if(b<c && b<d){
    System.out.println("b is Smallest number");
    }
    else if(c<d){
        System.out.println("c is Smallest number ");
    }
    else{
        System.out.println("d is Smallest number");
    }
    }
}