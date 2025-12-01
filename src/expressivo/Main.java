package expressivo;

import java.util.*;

/**
 * Main class for testing the expression system.
 */
public class Main {
    private static Expression currentExpression = null;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Expression System - Enter expressions or commands (!d/dx, !simplify)");
        System.out.println("Type 'quit' to exit");
        
        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            
            if (input.equals("quit")) {
                break;
            }
            
            try {
                if (input.startsWith("!")) {
                    // Command
                    handleCommand(input);
                } else {
                    // Expression
                    currentExpression = Expression.parse(input);
                    System.out.println(currentExpression.toString());
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
    
    private static void handleCommand(String command) {
        if (currentExpression == null) {
            System.out.println("Error: No current expression");
            return;
        }
        
        if (command.startsWith("!d/d")) {
            String variable = command.substring(4).trim();
            if (variable.isEmpty()) {
                throw new IllegalArgumentException("Missing variable in derivative command");
            }
            Expression derivative = currentExpression.differentiate(variable);
            currentExpression = derivative;
            System.out.println(derivative.toString());
            
        } else if (command.startsWith("!simplify")) {
            String args = command.substring(9).trim();
            Map<String, Double> environment = parseEnvironment(args);
            Expression simplified = currentExpression.simplify(environment);
            if (simplified instanceof Number) {
                double value = ((Number) simplified).getValue();
                System.out.println(value);
            } else {
                System.out.println(simplified.toString());
            }
        } else {
            throw new IllegalArgumentException("Unknown command: " + command);
        }
    }
    
    private static Map<String, Double> parseEnvironment(String args) {
        Map<String, Double> env = new HashMap<>();
        if (args.isEmpty()) {
            return env;
        }
        
        String[] assignments = args.split("\\s+");
        for (String assignment : assignments) {
            String[] parts = assignment.split("=");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid assignment: " + assignment);
            }
            String var = parts[0].trim();
            double value = Double.parseDouble(parts[1].trim());
            if (value < 0) {
                throw new IllegalArgumentException("Values must be nonnegative: " + value);
            }
            env.put(var, value);
        }
        
        return env;
    }
}