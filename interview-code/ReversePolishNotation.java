import java.io.IOException;
import java.util.Arrays;
import java.util.Stack;

public class ReversePolishNotation {

    public static void main(String[] args) throws IOException {
        String[] tokens = new String[] { "4", "13", "5", "/", "+" };
        System.out.println(evalRPN(tokens));
    }

    public static int evalRPN(String[] tokens) {
        int returnValue = 0;
        String operators = "+-*/";
        Stack<String> stack = new Stack<String>();
        for (String t : tokens) {
            if (!operators.contains(t)) { // push to stack if it is a number
                System.out.println("push into stack "+t);
                stack.push(t);
            } else {// pop numbers from stack if it is an operator
                int a = Integer.valueOf(stack.pop());
                int b = Integer.valueOf(stack.pop());
                System.out.println(String.format("%s %s %s", a,t,b));
                switch (t) {
                    case "+":
                        stack.push(String.valueOf(a + b));
                        break;
                    case "-":
                        stack.push(String.valueOf(b - a));
                        break;
                    case "*":
                        stack.push(String.valueOf(a * b));
                        break;
                    case "/":
                        stack.push(String.valueOf(b / a));
                        break;
                }
            }
        }
        returnValue = Integer.valueOf(stack.pop());
        return returnValue;
    }

}
