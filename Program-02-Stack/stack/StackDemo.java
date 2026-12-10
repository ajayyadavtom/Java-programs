package stack;

import java.util.Scanner;

// Stack operations - push, pop, peek, isEmpty, isFull and display
// push()  -> adds an element
// pop()   -> removes the top element
// peek()  -> shows the top element
// display() -> displays all elements
// top = -1  -> means the stack is empty
// new int[10] -> stack can hold maximum 10 integers
// Stack follows LIFO (Last In, First Out).
class Stack {
    int a[] = new int[10];
    int top = -1;

    void push(int x) {
        if (isStackFull())
            System.out.println("Stack Overflow");
        else
            a[++top] = x;
    }

    int pop() {
        if (isStackEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return a[top--];
    }

    int peek() {
        if (isStackEmpty())
            return -1;
        return a[top];
    }

    boolean isStackFull() {
        return top == 9;
    }

    boolean isStackEmpty() {
        return top == -1;
    }

    void display() {
        for (int i = top; i >= 0; i--)
            System.out.print(a[i] + " ");
        System.out.println();
    }
}

public class StackDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack s = new Stack();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            s.push(x);
        }

        System.out.println("Stack:");
        s.display();

        System.out.println("Top element: " + s.peek());
        System.out.println("Is Stack Full? " + s.isStackFull());
        System.out.println("Is Stack Empty? " + s.isStackEmpty());

        System.out.println("Popped element: " + s.pop());

        System.out.println("Stack after pop:");
        s.display();

        sc.close();
    }
}
