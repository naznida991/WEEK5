package LAB_ASSIGN;

import java.util.*;

public class InfixConverter {

    // Method to define operator precedence
    static int getOperatorPrecedence(char operator) {
        switch (operator) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 3;
        }
        return -1;
    }

    // Method to convert infix expression to postfix
    public static String convertToPostfix(String infixExpression) {
        StringBuilder postfix = new StringBuilder();
        Stack<Character> operatorStack = new Stack<>();

        for (char ch : infixExpression.replaceAll("\\s+", "").toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                postfix.append(ch).append(' ');
            } else if (ch == '(') {
                operatorStack.push(ch);
            } else if (ch == ')') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    postfix.append(operatorStack.pop()).append(' ');
                }
                if (!operatorStack.isEmpty()) {
                    operatorStack.pop(); // remove '('
                }
            } else {
                while (!operatorStack.isEmpty()) {
                    char top = operatorStack.peek();
                    if (getOperatorPrecedence(top) >= getOperatorPrecedence(ch)) {
                        postfix.append(operatorStack.pop()).append(' ');
                    } else {
                        break;
                    }
                }
                operatorStack.push(ch);
            }
        }

        while (!operatorStack.isEmpty()) {
            postfix.append(operatorStack.pop()).append(' ');
        }

        return postfix.toString().trim();
    }

    // Method to convert infix expression to prefix
    public static String convertToPrefix(String infixExpression) {
        infixExpression = infixExpression.replaceAll("\\s+", "");

        // Step 1: Reverse the infix expression
        StringBuilder reversedInfix = new StringBuilder();
        for (int i = infixExpression.length() - 1; i >= 0; i--) {
            reversedInfix.append(infixExpression.charAt(i));
        }

        // Step 2: Swap parentheses
        StringBuilder swappedExpression = new StringBuilder();
        for (char ch : reversedInfix.toString().toCharArray()) {
            if (ch == '(') {
                swappedExpression.append(')');
            } else if (ch == ')') {
                swappedExpression.append('(');
            } else {
                swappedExpression.append(ch);
            }
        }

        // Step 3: Convert to postfix
        String postfix = convertToPostfix(swappedExpression.toString());

        // Step 4: Reverse postfix to get prefix
        String[] tokens = postfix.split(" ");
        StringBuilder prefix = new StringBuilder();
        for (int i = tokens.length - 1; i >= 0; i--) {
            prefix.append(tokens[i]).append(' ');
        }

        return prefix.toString().trim();
    }

    // Main method to test both conversions
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an infix expression:");
        String infixInput = scanner.nextLine();

        System.out.println("Choose conversion type:");
        System.out.println("1. Postfix");
        System.out.println("2. Prefix");
        System.out.print("Enter choice (1 or 2): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice == 1) {
            String postfix = convertToPostfix(infixInput);
            System.out.println("Postfix expression: " + postfix);
        } else if (choice == 2) {
            String prefix = convertToPrefix(infixInput);
            System.out.println("Prefix expression: " + prefix);
        } else {
            System.out.println("Invalid choice. Please enter 1 or 2.");
        }
    }
}
