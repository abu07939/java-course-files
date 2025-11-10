//while loop - nested loop

public class whil{
    public static void main(String args[]){
        int i = 1;
        while(i<=5){

        
            System.out.println("hi");
            
             
            // nested loop

            int j = 1;
              while(j<=3){
                System.out.println("hello");
                j++;
              }
              i++;
        }
          System.out.println(" bye");
    }
}