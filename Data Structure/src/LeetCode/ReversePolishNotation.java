package LeetCode;

import java.util.Stack;

public class ReversePolishNotation
{
    public int evalRPN(String[] tokens)
    {
        int output = 0;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < tokens.length; i++)
        {
            if (!stack.isEmpty() && (tokens[i].equals("+") || tokens[i].equals("/") || tokens[i].equals("*") || tokens[i].equals("-")))
            {
                int value2 = stack.peek();
                stack.pop();
                int value1 = stack.peek();
                stack.pop();

                switch(tokens[i])
                {
                    case "+" -> output = value1 + value2;
                    case "-" -> output = value1 - value2;
                    case "*" -> output = value1 * value2;
                    case "/" -> output = value1 / value2;
                    //default -> stack.push(Integer.ParsenInt(token));
                };
                stack.push(output);
                continue;
            }
            stack.push(Integer.parseInt(tokens[i]));
        }
        return output;
    }

    public static void main(String[] args)
    {
        ReversePolishNotation rpn = new ReversePolishNotation();
        int output = rpn.evalRPN(new String[]{"4","13","5","/","+"});
        System.out.println(output);
    }
}
