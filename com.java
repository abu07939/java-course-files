class snacks{

    public int add( int lays,int juice)
    {
        int total = lays+juice;
        return total;

    }

    
}

public class com{
     public static void main(String[]arg) 
     {
        int lays = 5;
        int juice=30;
         
        snacks sc = new snacks();
        int total = sc.add(lays,juice);
        System.out.println(total);

    
     }
}
