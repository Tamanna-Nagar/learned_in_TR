package Stack;

import java.util.Stack;

public class balancedParentheses {


    public boolean isBalanced(String str){
        Stack<Character> stack = new Stack<Character>();
        for(int i = 0; i<str.length() ; i++){
            if(str.charAt(i) == '{' || str.charAt(i) == '[' || str.charAt(i) == '(')
            {
                stack.push(str.charAt(i));
            }
            else
            {
                if(stack.isEmpty()){
                    return false;
                }
                char ch = stack.peek();
                if(ch == '{' && str.charAt(i) == '}' || ch == '[' && str.charAt(i) == ']' || ch == '(' && str.charAt(i) == ')') {
                    stack.pop();
                }
                else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        balancedParentheses obj = new balancedParentheses();
        System.out.println(obj.isBalanced("{}[][](){}{[]"));
        System.out.println(obj.isBalanced("()[{}(])"));
        System.out.println(obj.isBalanced("(()"));
        System.out.println(obj.isBalanced("())"));
        System.out.println(obj.isBalanced("()[{}()]"));
    }
}

