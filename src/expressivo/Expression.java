package expressivo;

import java.util.List;

/**
 * An immutable data type representing a polynomial expression of:
 *   + and *
 *   nonnegative integers and floating-point numbers
 *   variables (case-sensitive nonempty strings of letters)
 */
public interface Expression {
    
    // Datatype definition:
    //   Expression = Number(double value) 
    //              | Variable(String name)
    //              | Add(Expression left, Expression right)
    //              | Multiply(Expression left, Expression right)
    
    /**
     * Parse an expression.
     * @param input expression to parse, as defined in the PS3 handout.
     * @return expression AST for the input
     * @throws IllegalArgumentException if the expression is invalid
     */
    public static Expression parse(String input) {
        return Parser.parse(input);
    }
    
    /**
     * @return a parsable representation of this expression, such that
     * for all e:Expression, e.equals(Expression.parse(e.toString())).
     */
    @Override 
    public String toString();

    /**
     * @param thatObject any object
     * @return true if and only if this and thatObject are structurally-equal
     * Expressions, as defined in the PS3 handout.
     */
    @Override
    public boolean equals(Object thatObject);
    
    /**
     * @return hash code value consistent with the equals() definition of structural
     * equality, such that for all e1,e2:Expression,
     *     e1.equals(e2) implies e1.hashCode() == e2.hashCode()
     */
    @Override
    public int hashCode();
    
    /**
     * Differentiate this expression with respect to a variable.
     * @param variable the variable to differentiate by
     * @return the derivative expression
     */
    public Expression differentiate(String variable);
    
    /**
     * Simplify this expression by substituting variables with values.
     * @param environment maps variables to values
     * @return simplified expression
     */
    public Expression simplify(java.util.Map<String, Double> environment);
}