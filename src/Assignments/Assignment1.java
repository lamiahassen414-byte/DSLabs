package Assignments;

public class Assignment1 {

    // Node Classes

    // Singly Linked List Node
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    // Doubly Linked List Node
    static class DNode {
        int data;
        DNode next;
        DNode prev;

        DNode(int data) {
            this.data = data;
        }
    }



    // Question 1: Clone an Array

    static int[] cloneArray(int[] arr) {
        return arr.clone();
    }


    // Question 3: Remove a Specific Element from an Array


    static int[] removeElement(int[] arr, int value) {

        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != value) {
                count++;
            }
        }

        if (count == arr.length) {
            return arr;
        }

        int[] newArr = new int[count];

        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != value) {
                newArr[j] = arr[i];
                j++;
            }
        }

        return newArr;
    }


    // ==============================
    // Question 5: Concatenate Two Linked Lists
    // ==============================

    static Node concatenate(Node head1, Node head2) {

        if (head1 == null)
            return head2;

        Node current = head1;

        while (current.next != null) {
            current = current.next;
        }

        current.next = head2;

        return head1;
    }



    // Question 7: Search in Singly Linked List
    // Return Element Position


    static int searchSingly(Node head, int value) {

        int position = 0;

        while (head != null) {

            if (head.data == value) {
                return position;
            }

            head = head.next;
            position++;
        }

        return -1;
    }



    // Question 9: Remove a Node at Specific Position


    static Node removePosition(Node head, int position) {

        if (head == null || position < 0)
            return head;

        if (position == 0) {
            return head.next;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {

            if (current.next == null)
                return head;

            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }

        return head;
    }



    // Question 11: Reverse Traversal of Doubly Linked List

    static void reversePrint(DNode tail) {

        DNode current = tail;

        while (current != null) {

            System.out.print(current.data + " ");

            current = current.prev;
        }
    }



    // Question 13: Insert at Specific Position
    // in Circular Linked List


    static Node insertCircular(Node head, int value, int position) {

        if (position < 0)
            return head;

        Node newNode = new Node(value);

        if (head == null) {

            if (position != 0)
                return null;

            newNode.next = newNode;
            return newNode;
        }

        if (position == 0) {

            Node last = head;

            while (last.next != head) {
                last = last.next;
            }

            newNode.next = head;
            last.next = newNode;

            return newNode;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {

            current = current.next;

            if (current == head)
                return head;
        }

        newNode.next = current.next;
        current.next = newNode;

        return head;
    }



    // Question 15: Search in Circular Linked List


    static boolean searchCircular(Node head, int value) {

        if (head == null)
            return false;

        Node current = head;

        do {

            if (current.data == value) {
                return true;
            }

            current = current.next;

        } while (current != head);

        return false;
    }



    // Main Method


    public static void main(String[] args) {


            // Question 1: Clone an Array


            int[] original = {10, 20, 30, 40, 50};

            int[] cloned = cloneArray(original);

            System.out.println("Q1: " + java.util.Arrays.toString(cloned));


            // Question 3: Remove a Specific Element


            int[] arr = {10, 20, 30, 40, 50};

            int[] newArr = removeElement(arr, 30);

            System.out.println("Q3: " + java.util.Arrays.toString(newArr));


            // Question 5: Concatenate Two Linked Lists


            Node head1 = new Node(10);
            head1.next = new Node(20);

            Node head2 = new Node(30);
            head2.next = new Node(40);

            Node combined = concatenate(head1, head2);

            System.out.print("Q5: ");

            while (combined != null) {
                System.out.print(combined.data + " ");
                combined = combined.next;
            }

            System.out.println();


            // Question 7: Search in Singly Linked List


            Node list = new Node(10);
            list.next = new Node(20);
            list.next.next = new Node(30);
            list.next.next.next = new Node(40);

            int position = searchSingly(list, 30);

            System.out.println("Q7: Position = " + position);



            // Question 9: Remove a Node at Specific Position

            Node list2 = new Node(10);
            list2.next = new Node(20);
            list2.next.next = new Node(30);
            list2.next.next.next = new Node(40);

            Node updated = removePosition(list2, 1);

            System.out.print("Q9: ");

            while (updated != null) {
                System.out.print(updated.data + " ");
                updated = updated.next;
            }

            System.out.println();



            // Question 11: Reverse Traversal of Doubly Linked List


            DNode first = new DNode(10);
            DNode second = new DNode(20);
            DNode third = new DNode(30);

            first.next = second;

            second.prev = first;
            second.next = third;

            third.prev = second;

            System.out.print("Q11: ");

            reversePrint(third);

            System.out.println();



            // Question 13: Insert in Circular Linked List


            Node circular = new Node(10);
            Node secondNode = new Node(30);

            circular.next = secondNode;
            secondNode.next = circular;

            circular = insertCircular(circular, 20, 1);

            System.out.print("Q13: ");

            Node current = circular;

            do {
                System.out.print(current.data + " ");
                current = current.next;

            } while (current != circular);

            System.out.println();



            // Question 15: Search in Circular Linked List


            boolean found = searchCircular(circular, 20);

            System.out.println("Q15: " + found);

        }

    }

