/* Problem Statement

Implement a Stack using Two Queues

You need to design and implement a stack data structure (LIFO — Last In, First Out) using only two queue data structures.

The stack must support the following operations:

push(x) → Insert element x onto the stack

pop() → Remove and return the top element of the stack

peek() → Return the top element without removing it

isEmpty() → Return true if the stack is empty, false otherwise

Restriction:
You may only use standard queue operations:

offer() / add() → insert

poll() / remove() → remove front

peek() → view front

isEmpty()

No stack library or direct random access allowed.

🧠 Approach Used: Costly Push

To maintain stack order (LIFO), we use the following strategy:

Insert element into q2

Move all elements from q1 into q2

Swap q1 and q2

Now q1 always holds the stack elements in correct order (top at front)

q2 remains empty until next push

This makes push expensive, but pop and peek become O(1).

⏱ Time Complexity
Operation	Time Complexity	Explanation
push(x)	O(n)	Moves all elements from q1 to q2 to maintain LIFO order
pop()	O(1)	Directly removes from q1 front
peek()	O(1)	Directly reads from q1 front
isEmpty()	O(1)	Single check on q1

Thus, the overall complexity is:

Push : O(n)
Pop  : O(1)
Peek : O(1)
Empty: O(1)

📦 Space Complexity
O(n)


Because:

All stack elements are stored across two queues

At any time, total elements = n

Even though there are two queues, elements are not duplicated → only rearranged.*/

import java.util.LinkedList;
import java.util.Queue;

public class Stack_using_two_Queues {

    private Queue<Integer> q1 = new LinkedList<>();
    private Queue<Integer> q2 = new LinkedList<>();

    private void swap()
    {
        Queue<Integer>  temp = q1;
        q1 = q2;
        q2 = temp;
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


        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        stack.push(4);
        stack.push(5);
        System.out.println("Peeked: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Peeked: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Peeked: " + stack.peek());
        System.out.println("Stack is Empty: " + stack.isEmpty());
    }
}
