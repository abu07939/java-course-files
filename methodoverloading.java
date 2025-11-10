class calculater{
    public int add(int n1,int n2,int n3)
    {
        return n1+n2+n3;
    }
    public int add(int n1,int n2)
    { 
        return n1+n2;
    }
}
public class methodoverloading{
    public static void main(String[]args){
        calculater cal=new calculater();
        int r1=cal.add(3,8,9);
        System.out.println(r1);

    }
}
