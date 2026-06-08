import java.util.*;

class Energy
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int ene = sc.nextInt();   
        int n = sc.nextInt();   
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        int le=0,ri=n-1;
        while (le < ri) {
            int temp = a[le];
            a[le] = a[ri];
            a[ri] = temp;
            le++;
            ri--;
        }
        int count = 0;
        for (int i = 0; i < n  && ene>0 ; i++) {
            for (int j = 0; j < 2 && ene>0 ; j++) 
                {  
                ene=ene-a[i];
                count++;
            }
        }

        if (ene > 0)
            System.out.println(-1);
        else
            System.out.println(count);

        sc.close();
    }

    
}
