import java.util.Stack;
package com.mycompany.newproject;


public class stack {
    public static void main(String[] args) {
        // Create a stack of integers
        Stack<Integer> stack = new Stack<>();

        // Push elements onto the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack after pushing elements: " + stack);

        // Peek top element
        System.out.println("Top element (peek): " + stack.peek());

        // Pop an element from the stack
        int popped = stack.pop();
        System.out.println("Popped element: " + popped);

        // Display stack after popping
        System.out.println("Stack after popping: " + stack);

        // Check if the stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty());

        // Check size of the stack
        System.out.println("Size of the stack: " + stack.size());
    }
}
