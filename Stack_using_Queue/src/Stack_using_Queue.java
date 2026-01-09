/* Implement a Stack using only Queue operations.

You are required to design a data structure that behaves like a stack (LIFO — Last In, First Out) but internally uses a queue for storage.

The stack should support the following operations:

push(x) → Insert element x into the stack.

pop() → Remove and return the top element of the stack.

peek() → Return the top element without removing it.

isEmpty() → Check if the stack is empty.

You must use only valid queue operations:

offer() — insert at back

poll() — remove from front

peek() — read front element

isEmpty() — check if empty

size() — get current size

The challenge is to simulate LIFO behavior using a FIFO data structure.

🔥 Time Complexity (TC)
push(x)
O(n)


Because after inserting the new element, you rotate the queue by moving all previous elements behind the newly added one.

pop()
O(1)


You simply remove from the front of the queue.

peek()
O(1)


You just read the front element.

isEmpty()
O(1)


Direct queue check.

📦 Space Complexity (SC)
O(n)

*/

import java.util.LinkedList;
import java.util.Queue;



public class Stack_using_Queue {

    public static Queue<Integer> stack;

    public Stack_using_Queue()
    {
        this.stack = new LinkedList<>();
    }


    public static void push(int n)
    {
        stack.offer(n);

        int size = stack.size();
        while(size > 1)
        {
            stack.offer(stack.poll());
            size--;
        }

    }

    public static int pop()
    {
        return stack.poll();

    }

    public static int peek()
    {
        return stack.peek();
    }

    public static boolean isEmpty()
    {
        return stack.isEmpty();
    }

    public static void main(String[] args)
    {
        Stack_using_Queue stack1 = new Stack_using_Queue();
        stack1.push(1);
        stack1.push(2);
        stack1.push(3);

        System.out.println("Peeked at: " + stack1.peek());
        System.out.println("Popped: " + stack1.pop());
        System.out.println("Popped: " + stack1.pop());

        System.out.println("Peeked at: " + stack1.peek());
        System.out.println("Stack is Empty: " + stack1.isEmpty());






    }
}
