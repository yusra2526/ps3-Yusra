package expressivo;

import java.util.Map;
import java.util.Objects;

/**
 * Represents a multiplication operation between two expressions.
 */
public class Multiply implements Expression {
    private final Expression left;
    private final Expression right;
    
    // Abstraction Function:
    //   Represents the mathematical expression left * right
    // Representation Invariant:
    //   left != null && right != null
    // Safety from Rep Exposure:
    //   All fields are private, final, and immutable
    
    public Multiply(Expression left, Expression right) {
        this.left = left;
        this.right = right;
        checkRep();
    }
    
    private void checkRep() {
        if (left == null || right == null) {
            throw new RuntimeException("Multiply operands cannot be null");
        }
    }
    
    public Expression getLeft() {
        return left;
    }
    
    public Expression getRight() {
        return right;
    }
    
    @Override
    public Expression differentiate(String variable) {
        // Product rule: (uv)' = u'v + uv'
        Expression leftDeriv = left.differentiate(variable);
        Expression rightDeriv = right.differentiate(variable);
        
        Expression term1 = new Multiply(leftDeriv, right);
        Expression term2 = new Multiply(left, rightDeriv);
        
        return new Add(term1, term2);
    }
    
    @Override
    public Expression simplify(Map<String, Double> environment) {
        Expression simplifiedLeft = left.simplify(environment);
        Expression simplifiedRight = right.simplify(environment);
        
        // If both sides are numbers, evaluate the multiplication
        if (simplifiedLeft instanceof Number && simplifiedRight instanceof Number) {
            double result = ((Number) simplifiedLeft).getValue() * ((Number) simplifiedRight).getValue();
            return new Number(result);
        }
        
        // Handle multiplication by 0
        if (simplifiedLeft instanceof Number && ((Number) simplifiedLeft).getValue() == 0) {
            return new Number(0);
        }
        if (simplifiedRight instanceof Number && ((Number) simplifiedRight).getValue() == 0) {
            return new Number(0);
        }
        
        // Handle multiplication by 1
        if (simplifiedLeft instanceof Number && ((Number) simplifiedLeft).getValue() == 1) {
            return simplifiedRight;
        }
        if (simplifiedRight instanceof Number && ((Number) simplifiedRight).getValue() == 1) {
            return simplifiedLeft;
        }
        
        return new Multiply(simplifiedLeft, simplifiedRight);
    }
    
    @Override
    public String toString() {
        String leftStr = left.toString();
        String rightStr = right.toString();
        
        // Add parentheses if needed for precedence
        if (left instanceof Add) {
            leftStr = "(" + leftStr + ")";
        }
        if (right instanceof Add) {
            rightStr = "(" + rightStr + ")";
        }
        
        return leftStr + " * " + rightStr;
    }
    
    @Override
    public boolean equals(Object thatObject) {
        if (this == thatObject) return true;
        if (thatObject == null) return false;
        if (getClass() != thatObject.getClass()) return false;
        
        Multiply that = (Multiply) thatObject;
        
        // Multiplication is commutative for equality? Let's define it as non-commutative for structural equality
        return this.left.equals(that.left) && this.right.equals(that.right);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(left, right);
    }
}