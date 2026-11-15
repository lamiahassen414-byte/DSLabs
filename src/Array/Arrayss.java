package Array;


public class Arrayss {

    public void traversal(int []a){

        for(int i=0; i<a.length; i++) {
            System.out.println("Index[" + i + "]=" + a[i]);

        }


    }

    public void reverse_traversal(int []a) {
        for (int i = a.length - 1; i >= 0; i--) {
            System.out.println("Index:[" + i + "]" + a[i]);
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
}
