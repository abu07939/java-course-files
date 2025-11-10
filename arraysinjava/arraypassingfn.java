import java.util.Arrays;
public class arraypassingfn {
    public static void main(String[] args) {
        int[] numbers={7,18,45,1,17};
        System.out.println(Arrays.toString(numbers));
        change(numbers);
        System.out.println(Arrays.toString(numbers));


    }static void change( int[] arr){
        arr[0]=333;

    }
    
}

/*import java.util.Arrays;

public class arraypassingfn {
    public static void main(String[] args) {
        int[] numbers = {7, 18, 45, 1, 17};
        System.out.println(Arrays.toString(numbers));

        // Since 'change' is not static, you need an object to call it
        arraypassingfn obj = new arraypassingfn();
        obj.change(numbers);

        System.out.println(Arrays.toString(numbers));
    }

    public void change(int[] arr) {
        arr[0] = 333;
    }
}
 */