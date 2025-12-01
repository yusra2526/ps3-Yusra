package expressivo;

import java.util.Map;
import java.util.Objects;

public class Add implements Expression {
    private final Expression left;
    private final Expression right;
    
    public Add(Expression left, Expression right) {
        if (left == null || right == null) throw new RuntimeException("Add operands cannot be null");
        this.left = left;
        this.right = right;
    }

    @Override
    public Expression differentiate(String variable) {
        return new Add(left.differentiate(variable), right.differentiate(variable));
    }

    @Override
    public Expression simplify(Map<String, Double> environment) {
        Expression l = left.simplify(environment);
        Expression r = right.simplify(environment);
        if (l instanceof Number && r instanceof Number) {
            return new Number(((Number) l).getValue() + ((Number) r).getValue());
        }
        return new Add(l, r);
    }

    @Override
    public String toString() {
        return left.toString() + " + " + right.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Add)) return false;
        Add that = (Add) o;
        return this.left.equals(that.left) && this.right.equals(that.right);
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, right);
    }
}
