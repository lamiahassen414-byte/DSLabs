package CircularlyLinkedList;

public class CircularlyLinkedList<E> {
    private Node<E> tail;  // we can assign the values here or we can use an empty constructor just like below

    private int size;


    public CircularlyLinkedList() {

        tail = null;
        size = 0;

    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public E getFirst() {
        if (isEmpty()) return null;
        return tail.getNext().getData();
    }

    public E getLast() {
        if (isEmpty()) return null;
        return tail.getData();
    }

    public void addFirst(E data) {
        if (isEmpty()) {
            Node<E> newNode = new Node(data, null);
            tail = newNode;
            newNode.setNext(tail);
        } else {
            Node<E> newNode = new Node(data, tail.getNext());
            tail.setNext(newNode);
        }

        size++;
    }

    public void addLast(E data) {
        addFirst(data);
        tail = tail.getNext();
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        E delete = tail.getNext().getData();
        if (tail == tail.getNext())
            tail = null;
        else
            tail.setNext(tail.getNext().getNext());

        size--;

        return delete;
    }

    public void rotate() {

        if (isEmpty())
            return; // here we just write return NOT return null cause the method is void and void doesn't return any value.
        tail = tail.getNext();

    }

    class Node<E> {
        private E data;
        private Node<E> next;

        public Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setData(E data) {
            this.data = data;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }

    public E removelast() {
        if (isEmpty())
            return null;
        E delete = tail.getData();

        if(tail==tail.getNext())
            tail= null;

        else{
            Node<E> temp= tail.getNext();
            while(temp.getNext()!= tail){
                temp= temp.getNext();
            }
            temp.setNext(tail.getNext());
            tail= temp;

        }

        size--;
        return delete;


    }

    public void display(){
        if(isEmpty())
            return;
        Node<E>  temp1= tail.getNext();

        do{
            System.out.println(temp1.getData() + "-->");
            temp1= temp1.getNext();
        }
        while(temp1!= tail.getNext());
        System.out.println("Go First:" + temp1.getData());


    }



}