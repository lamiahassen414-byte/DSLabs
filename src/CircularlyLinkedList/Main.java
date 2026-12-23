package CircularlyLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularlyLinkedList<Integer> clist = new CircularlyLinkedList<Integer>();
        clist.addFirst(1);
        clist.addFirst(2);
        clist.addFirst(3);
        clist.addLast(5);
        clist.addFirst(11);
        clist.addLast(4);
        System.out.println(clist.getFirst());
        System.out.println(clist.getLast());
        clist.removeFirst();
        clist.removelast();
        clist.display();
        clist.rotate();
        clist.display();

    }
}
