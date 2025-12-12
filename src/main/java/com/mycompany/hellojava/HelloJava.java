
package com.mycompany.hellojava;


public class HelloJava {

    static class Stack {
        int[] array = new int[5];  // Fixed size stack
        int top = -1;

        // Push operation
        void push(int value) {
            if (top == array.length - 1) {
                System.out.println("Stack is full");
                return;
            }
            top++;
            array[top] = value;
            System.out.println("Pushed: " + value);
        }

        // Pop operation
        int pop() {
            if (top == -1) {
                System.out.println("Stack is empty");
                return -1;
            }
            int value = array[top];
            top--;
            return value;
        }

        // Display stack
        void display() {
            System.out.print("Stack: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(array[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.display();

        int popped = s.pop();
        System.out.println("Popped: " + popped);
        s.display();
    }
}

