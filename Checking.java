class Checking
{
    int num=1;
    int limit=0;
    synchronized void check() throws Exception
    {
        while(num<=limit)
        {
            if(num%2==0)
            {
                try {
                    wait();
                } 
                catch (Exception e) 
                {
                    e.printStackTrace();
                }
                notify();
            }
            if(num<=limit){
                System.out.println(num);
                num++;
            }
    }
}