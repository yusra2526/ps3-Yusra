package expressivo;

import java.util.Map;
import java.util.Objects;

/**
 * Represents a variable in the expression.
 */
public class Variable implements Expression {
    private final String name;
    
    // Abstraction Function:
    //   Represents a variable with identifier 'name'
    // Representation Invariant:
    //   name != null && !name.isEmpty() && name.matches("[a-zA-Z]+")
    // Safety from Rep Exposure:
    //   All fields are private, final, and immutable
    
    public Variable(String name) {
        this.name = name;
        checkRep();
    }
    
    private void checkRep() {
        if (name == null || name.isEmpty() || !name.matches("[a-zA-Z]+")) {
            throw new RuntimeException("Variable name must be nonempty letters only");
        }
    }
    
    public String getName() {
        return name;
    }
    
    @Override
    public Expression differentiate(String variable) {
        if (this.name.equals(variable)) {
            return new Number(1);
        } else {
            return new Number(0);
        }
    }
    
    @Override
    public Expression simplify(Map<String, Double> environment) {
        if (environment.containsKey(name)) {
            return new Number(environment.get(name));
        }
        return this;
    }
    
    @Override
    public String toString() {
        return name;
    }
    
    @Override
    public boolean equals(Object thatObject) {
        if (this == thatObject) return true;
        if (thatObject == null) return false;
        if (getClass() != thatObject.getClass()) return false;
        
        Variable that = (Variable) thatObject;
        return this.name.equals(that.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}