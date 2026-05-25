import java.util.Stack;

public class ExpressionSolver 
{

    // Method to convert infix to postfix without using StringBuilder
    public static String infixToPostfix(String infix) 
    {
        String postfix = "";
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < infix.length(); i++) 
        {
            char c = infix.charAt(i);

            if (Character.isDigit(c)) 
            {
                postfix += c;  // Concatenate the digit to the result string
            }
            else if (c == '(') 
            {
                stack.push(c);
            }
            else if (c == ')') 
            {
                while (!stack.isEmpty() && stack.peek() != '(') 
                {
                    postfix += stack.pop();  // Pop from stack and append to result string
                }
                stack.pop();  // Pop '('
            }
            else if (isOperator(c)) 
            {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(c)) 
                {
                    postfix += stack.pop();  // Pop from stack and append to result string
                }
                stack.push(c);
            }
        }

        // Pop all remaining operators
        while (!stack.isEmpty()) 
        {
            postfix += stack.pop();  // Pop remaining operators from stack
        }

        return postfix;
    }

    // Method to evaluate the postfix expression
    public static double evaluatePostfix(String postfix) 
    {
        Stack<Double> stack = new Stack<>();

        for (int i = 0; i < postfix.length(); i++) 
        {
            char c = postfix.charAt(i);

            if (Character.isDigit(c)) 
            {
                stack.push((double) (c - '0'));  // Push numeric value of character
            }
            else if (isOperator(c)) 
            {
                double b = stack.pop();
                double a = stack.pop();
                double result = 0;
                switch (c) 
                {
                    case '+':
                        result = a + b;
                        break;
                    case '-':
                        result = a - b;
                        break;
                    case '*':
                        result = a * b;
                        break;
                    case '/':
                        if (b == 0) throw new ArithmeticException("Division by zero");
                        result = a / b;
                        break;
                }
                stack.push(result);
            }
        }

        return stack.pop();
    }

    // Method to check if the character is an operator
    public static boolean isOperator(char c) 
    {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    // Method to return the precedence of operators
    public static int precedence(char operator) 
    {
        switch (operator) 
        {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            default:
                return -1;
        }
    }
}

