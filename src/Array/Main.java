package Array;

import java.util.Arrays;

// In java, we call methods (methods) because they are called in classes , and functions are called (functions) cause they don't need to be called in classes

public class Main {

    public static void main(String[] args){

        Arrayss arr= new Arrayss();
        int []num= {3,7,8,4,9};
        int []nums= new int[5];


        System.out.println(Arrays.toString(num)); // Here the function toString prints the elements as a set of an array
        System.out.println(Arrays.toString(nums));

        arr.traversal(num);
        arr.reverse_traversal(num);
        arr.reverse(num);

        //* for each = is a loop that is programmed to work with any array, and does not need the index to be called.
        for(int e: num)  // It's read as " for each e = element that exists in the array num, print it = (e).
            System.out.println(e);


    }
}
