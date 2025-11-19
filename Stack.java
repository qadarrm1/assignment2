import java.util.Arrays;
import java.util.EmptyStackException;

public class Stack<T> {
    private static final int DEFAULT_CAPACITY = 2;
    private int top;
    private T[] stack;

    public Stack() {
        this(DEFAULT_CAPACITY);
    }

    public Stack(int initialCapacity) {
        top = 0;
        stack = (T[]) (new Object[initialCapacity]);
    }

    public void push(T element) {
        if (size() == stack.length) {
            expand();
        }
        stack[top] = element;
        top++;
    }

    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        top--;
        T removed = stack[top];
        stack[top] = null;
        return removed;
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return stack[top - 1];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack Elements:");
        for (int i = 0; i < top; i++) {
            System.out.println(stack[i] + " ");
        }
        System.out.println();
    }

    public boolean isEmpty() {
        return top == 0;
    }

    public int size() {
        return top;
    }

    public static void main(String[] args) {
        Stack<String> myStack = new Stack<>(2);
        myStack.push("Hani");
        myStack.push("Khadar");
        myStack.push("Jaamac");
        myStack.display();

        System.out.println("-------------------------------");
        String removedElement = myStack.pop();
        System.out.println("Element Removed: " + removedElement);
        System.out.println("Top element now: " + myStack.peek());
        System.out.println("Current Size: " + myStack.size());
        System.out.println("Is Stack Empty: " + myStack.isEmpty());
    }
}