package Assignments;

import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;


public class Assignment2 {


    // Question 1: Reverse a String using Stack


    static String reverseString(String str) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        String reversed = "";

        while (!stack.isEmpty()) {
            reversed += stack.pop();
        }

        return reversed;
    }


    // Question 2: Sort a Stack using Another Stack
    // Smallest element will be on top


    static Stack<Integer> sortStack(Stack<Integer> stack) {

        Stack<Integer> temp = new Stack<>();

        while (!stack.isEmpty()) {

            int value = stack.pop();

            while (!temp.isEmpty() && temp.peek() > value) {
                stack.push(temp.pop());
            }

            temp.push(value);
        }

        while (!temp.isEmpty()) {
            stack.push(temp.pop());
        }

        return stack;
    }


    // Question 3: Reverse the Order of Elements in a Queue


    static Queue<Integer> reverseQueue(Queue<Integer> queue) {

        Stack<Integer> stack = new Stack<>();

        while (!queue.isEmpty()) {
            stack.push(queue.remove());
        }

        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }

        return queue;
    }


    // Question 5: Merge Two Sorted Queues
    // into One Sorted Queue


    static Queue<Integer> mergeQueues(
            Queue<Integer> queue1,
            Queue<Integer> queue2) {

        Queue<Integer> merged = new LinkedList<>();

        while (!queue1.isEmpty() && !queue2.isEmpty()) {

            if (queue1.peek() <= queue2.peek()) {
                merged.add(queue1.remove());
            } else {
                merged.add(queue2.remove());
            }
        }

        while (!queue1.isEmpty()) {
            merged.add(queue1.remove());
        }

        while (!queue2.isEmpty()) {
            merged.add(queue2.remove());
        }

        return merged;
    }


    // Main Method


    public static void main(String[] args) {


            // Question 1: Reverse a String


            String text = "JAPAN";

            System.out.println("Q1: " + reverseString(text));


            // Question 2: Sort a Stack


            Stack<Integer> stack = new Stack<>();

            stack.push(5);
            stack.push(2);
            stack.push(8);
            stack.push(1);
            stack.push(4);

            sortStack(stack);

            System.out.println("Q2: " + stack);


            // Question 3: Reverse a Queue


            Queue<Integer> queue = new LinkedList<>();

            queue.add(10);
            queue.add(20);
            queue.add(30);
            queue.add(40);

            reverseQueue(queue);

            System.out.println("Q3: " + queue);


            // Question 5: Merge Two Sorted Queues


            Queue<Integer> queue1 = new LinkedList<>();
            Queue<Integer> queue2 = new LinkedList<>();

            queue1.add(1);
            queue1.add(3);
            queue1.add(5);

            queue2.add(2);
            queue2.add(4);
            queue2.add(6);

            Queue<Integer> result = mergeQueues(queue1, queue2);

            System.out.println("Q5: " + result);

        }

    }

