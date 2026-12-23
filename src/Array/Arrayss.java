package Array;

import java.util.Scanner;

public class Arrayss {

    public void traversal(int []a){

        for(int i=0; i<a.length; i++) {
            System.out.println("Index[" + i + "]=" + a[i]);

        }


    }

    public void reverse_traversal(int []a) {
        for (int i = a.length - 1; i >= 0; i--) {
            System.out.println("Indexx:[" + i + "]" + a[i]);
        }

    }

    public void delete(int[] a, int index){
        if(index < 0 || index >= a.length){
            System.out.println("Index Not Found");
            return;
        }
        for (int i= index; i< a.length-1; i++){
            a[i]= a[i+1];
        }
    }


    public void input(int[] a) {
        System.out.println("Enter " + a.length + "Elements: ");

        for (int i = 0; i < a.length; i++) {


        }
        traversal(a);
    }

    public void update(int[] a, int index, int nvalue){
        if(index < 0 || index >= a.length){
            System.out.println("Index Not Found");
            return;
        }

        a[index] = nvalue;
    }

    public void shift_left_delete(int[]a, int index){
        if(index < 0 || index >= a.length){
            System.out.println("Index Not Found");
            return;
        }

        for(int i = index; i < a.length-1; i++){
            a[i] = a[i+1];
        }
    }


    public void reverse(int []a){

        int temp;
        for(int i= 0; i<a.length/2; i++){
            temp = a[i];
            a[i] = a[a.length-1-i];
            a[a.length-1-i] = temp;

            for(int j = 0; j < a.length; j++){
                System.out.println(a[j] + " ");
            }
        }
    }

    // ex. a={4,6,8,9.7.1} svalue=7
    public int linearSearch(int []a , int svalue){

        for(int i= 0; i<a.length; i++ ){
            if(svalue==a[i])
                return i;
        }

        return -1;   //This will be compiled if the number entered doesn't exist in the given array.
    }

    // Binary search only works with Sorted Arrays

    public int binarySearch(int []a, int svalue, int findex, int lindex){

        while(findex<=lindex){

            int mid=(findex+lindex)/2;
            if(svalue==a[mid])
                return mid;
            if(svalue>= a[mid])
                findex= mid+1;
            if(svalue<= a[mid])
                lindex= mid-1;
        }

        return -1;
    }
}
