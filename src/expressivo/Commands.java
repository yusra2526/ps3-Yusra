package expressivo;

import java.util.Map;

/**
 * String-based commands provided by the expression system.
 */
public class Commands {
    
    /**
     * Differentiate an expression with respect to a variable.
     */
    public static String differentiate(String expression, String variable) {
        try {
            Expression expr = Expression.parse(expression);
            Expression derivative = expr.differentiate(variable);
            return derivative.toString();
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid expression or variable: " + e.getMessage());
        }
    }
    
    /**
     * Simplify an expression.
     */
    public static String simplify(String expression, Map<String, Double> environment) {
        try {
            Expression expr = Expression.parse(expression);
            Expression simplified = expr.simplify(environment);
            
            // If the result is a number with no variables, format it nicely
            if (simplified instanceof Number) {
                double value = ((Number) simplified).getValue();
                if (value == (long) value) {
                    return String.format("%d", (long) value);
                } else {
                    return String.format("%.4f", value).replaceAll("0*$", "").replaceAll("\\.$", "");
                }
            }
            
            return simplified.toString();
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid expression: " + e.getMessage());
        }
    }
}