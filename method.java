class audition 
{
     
    public void danceprasanna()
    {
        System.out.println("prasanna is dancing");
    }
    public String moneyback(int money)

    {   
        if(money>500)

        return "nandri";

        return"kasu pathala";
    }

}
public class method {
    public static void main(String []arg)
    {
       audition aud= new audition();
       aud.danceprasanna();
       String str= aud.moneyback(200);
       System.out.print(str);

    }
}



