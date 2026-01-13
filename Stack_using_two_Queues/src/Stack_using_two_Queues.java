import java.util.LinkedList;
import java.util.Queue;

public class Stack_using_two_Queues {

    private Queue<Integer> q1 = new LinkedList<>();
    private Queue<Integer> q2 = new LinkedList<>();

    private void swap()
    {
        Queue<Integer>  temp = q2;
        q2 = q1;
        q1 = temp;
    }

    private void push(int n) {

            q2.offer(n);
            while (!q1.isEmpty()) {
                q2.offer(q1.poll());
            }
            swap();

    }

    private int pop()
    {
        return q1.isEmpty() ? -1 : q1.poll();
    }

    private int peek()
    {
        return q1.isEmpty() ? -1 : q1.peek();
    }

    private boolean isEmpty()
    {
        return q1.isEmpty(); // As after every push q2 becomes empty always.

    }

    public static void main(String[] args)
    {
        Stack_using_two_Queues stack = new Stack_using_two_Queues();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Peeked: " + stack.peek());


        stack.pop();
        stack.pop();
        stack.push(4);
        stack.push(5);
        System.out.println("Peeked: " + stack.peek());
        stack.pop();
        System.out.println("Peeked: " + stack.peek());
        stack.pop();
        stack.pop();
        System.out.println("Peeked: " + stack.peek());
        System.out.println("Stack is Empty: " + stack.isEmpty());
    }
}
