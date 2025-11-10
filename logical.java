//logical operater

//the logical operator is used to compare two relational operator and give only one boolean result

//And - && , or - || , not- !  these or the three operators used in java 

class logical{
    public static void main(String args[])
    {
        int x = 90;
        int y= 89;  //condition one
         
        int a = 99;
        int b = 89;  //condition two

       // boolean result = x>b && a<b ; // in and opertion any one of the statement false than the output is false
        
        boolean result = x>y || a<b ; // in and opertion any one of the statement true than the output is true

       System.out.println(!result); // the not operator is used in the result it can give the opposite of the result

    }
}