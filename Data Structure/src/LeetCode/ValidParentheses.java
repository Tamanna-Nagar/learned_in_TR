package LeetCode;

import java.util.Stack;

public class ValidParentheses
{
    public boolean isValid(String s)
    {
        Stack<Character> stack = new Stack<>();

        for(char c : s.toCharArray())
        {
            if(c == '{' || c == '[' || c == '(')
            {
                stack.push(c);
            }
            else
            {
                if(stack.isEmpty()){
                    return false;
                }

                char top = stack.peek();
                if((top == '{' && c == '}') || (top == '[' && c == ']') || (top == '(' && c == ')'))
                    stack.pop();
                else
                    return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        ValidParentheses obj = new ValidParentheses();
        System.out.println(obj.isValid("{}[][](){}{[]"));
        System.out.println(obj.isValid("()[{}(])"));
        System.out.println(obj.isValid("(()"));
        System.out.println(obj.isValid("())"));
        System.out.println(obj.isValid("()[{}()]"));
    }
}
