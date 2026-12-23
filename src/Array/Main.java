package Array;

import java.util.Arrays;
import java.util.Scanner;

// In java, we call methods (methods) because they are called in classes , and functions are called (functions) cause they don't need to be called in classes

public class Main {

    public static void main(String[] args){

        Scanner scanner= new Scanner(System.in);

        Arrayss arr= new Arrayss();
        int []num= {3,7,8,4,2,7,12};
        int []nums= new int[5];

       /* num[0] = scanner.nextInt();
        arr.traversal(num); */

        Arrays.sort(num);
        arr.traversal(num);

        System.out.println(Arrays.toString(num)); // Here the function toString prints the elements as a set of an array
        System.out.println(Arrays.toString(nums));

        arr.traversal(num);
        arr.reverse_traversal(num);
        arr.reverse(num);


        //* for each = is a loop that is programmed to work with any array, and does not need the index to be called.
        for(int e: num)  // It's read as " for each e = element that exists in the array num, print it = (e).
            System.out.println(e);

    /*    int result = arr.linearSearch(num, 3);
        System.out.println(result); // Here if we enter 6 it will print -1 cause the num 6 doesn't exist in the array above.

        if(result != 1)
            System.out.println("Value found at index: " + result);
        else
            System.out.println("Value not found");
        }  */

         int result = arr.binarySearch(num, 8, 0, 4);

         if(result != 1)
            System.out.println("Value found at index: " + result);
         else
                System.out.println("Value not found");
       }

    }



