
import java.time.LocalDate;
import java.util.Scanner;

public class userint{
    public static void main(String[]args)
    {
         Scanner sr = new Scanner(System.in);


         System.out.println("what is your name..?");
         String name = sr.nextLine();

         System.out.println("what is your age..?");
         int age = sr.nextInt();
         int year=LocalDate.now().minusYears(age).getYear();

         if(age<=18){
            System.out.println("you are not an adult :(");
         }
         else {
            System.out.println("you are an adult :)");
         }

    }
}
