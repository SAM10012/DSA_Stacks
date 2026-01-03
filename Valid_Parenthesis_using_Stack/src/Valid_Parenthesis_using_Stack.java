/* Problem Statement: Valid Parentheses

You are given a string s containing only the characters
(, ), {, }, [, ].

Your task is to determine whether the input string is valid.

A string is considered valid if:

Every opening bracket has a corresponding closing bracket of the same type.

Brackets are closed in the correct order.

Every closing bracket matches the most recent unmatched opening bracket.

⏱ Time Complexity (TC)

O(n)

Where n is the length of the string.

Each character is processed exactly once.

Each bracket is pushed and popped from the stack at most one time.

No nested iteration.

📦 Space Complexity (SC)

O(n)

In the worst case (e.g., "(((((("), all characters are stored in the stack.

Space grows linearly with input size.

*/

import java.util.Scanner;
import java.util.Stack;

public class Valid_Parenthesis_using_Stack {

    public static boolean checkValidParenthesis(String s)
    {
        if(s == null)
            return false;
        if(s.length() == 0)
            return true;


        Stack<Character> stack = new Stack<>();

        for(char ch : s.toCharArray())
        {
            if(ch == '(' || ch == '{' || ch == '[')
                stack.push(ch);
            else {
                if(stack.isEmpty())
                    return false; // For Test Cases: )([ / }.. / ][ i.e String starting with closing brackets
                char top = stack.pop();

                if((ch == ')' && top != '(') || (ch == '}' && top != '{') || (ch == ']' && top != '['))
                    return false;
            }
        }

        if(stack.isEmpty())
        return true;
        else
            return false; // For Test Case: ((((( / {{ / [[[ i.e String with no closing brackets

    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the parenthesis string: ");

        String s = sc.nextLine();

        boolean check = checkValidParenthesis(s);

        System.out.println();
        System.out.print("The input parenthesis string is valid: " + check);

    }
}
