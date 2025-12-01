package expressivo;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Map;

public class ExpressionTest {
    
    @Test
    public void testNumberToString() {
        Expression num = new Number(5);
        assertEquals("5", num.toString());
        
        Expression numDecimal = new Number(3.14);
        assertEquals("3.14", numDecimal.toString());
    }
    
    @Test
    public void testVariableToString() {
        Expression var = new Variable("x");
        assertEquals("x", var.toString());
        
        Expression var2 = new Variable("foo");
        assertEquals("foo", var2.toString());
    }
    
    @Test
    public void testAddToString() {
        Expression add = new Add(new Number(2), new Variable("x"));
        assertEquals("2.0 + x", add.toString());
    }
    
    @Test
    public void testMultiplyToString() {
        Expression mult = new Multiply(new Variable("x"), new Variable("y"));
        assertEquals("x * y", mult.toString());
        
        Expression multWithAdd = new Multiply(new Add(new Number(1), new Variable("x")), new Variable("y"));
        assertEquals("(1.0 + x) * y", multWithAdd.toString());
    }
    
    @Test
    public void testNumberEquals() {
        Expression num1 = new Number(5);
        Expression num2 = new Number(5);
        Expression num3 = new Number(3);
        
        assertTrue(num1.equals(num2));
        assertFalse(num1.equals(num3));
    }
    
    @Test
    public void testVariableEquals() {
        Expression var1 = new Variable("x");
        Expression var2 = new Variable("x");
        Expression var3 = new Variable("y");
        
        assertTrue(var1.equals(var2));
        assertFalse(var1.equals(var3));
    }
    
    @Test
    public void testAddEquals() {
        Expression add1 = new Add(new Number(1), new Variable("x"));
        Expression add2 = new Add(new Number(1), new Variable("x"));
        Expression add3 = new Add(new Variable("x"), new Number(1));
        
        assertTrue(add1.equals(add2));
        // Depending on your definition of equality, this might be false
        // assertFalse(add1.equals(add3));
    }
    
    @Test
    public void testParseNumber() {
        Expression expr = Expression.parse("5");
        assertTrue(expr instanceof Number);
        assertEquals(new Number(5), expr);
    }
    
    @Test
    public void testParseVariable() {
        Expression expr = Expression.parse("x");
        assertTrue(expr instanceof Variable);
        assertEquals(new Variable("x"), expr);
    }
    
    @Test
    public void testParseAdd() {
        Expression expr = Expression.parse("x+y");
        assertTrue(expr instanceof Add);
    }
    
    @Test
    public void testParseMultiply() {
        Expression expr = Expression.parse("x*y");
        assertTrue(expr instanceof Multiply);
    }
    
    @Test
    public void testDifferentiateNumber() {
        Expression num = new Number(5);
        Expression deriv = num.differentiate("x");
        assertEquals(new Number(0), deriv);
    }
    
    @Test
    public void testDifferentiateVariable() {
        Expression var = new Variable("x");
        Expression deriv = var.differentiate("x");
        assertEquals(new Number(1), deriv);
        
        Expression var2 = new Variable("y");
        Expression deriv2 = var2.differentiate("x");
        assertEquals(new Number(0), deriv2);
    }
    
    @Test
    public void testSimplifyNumber() {
        Expression num = new Number(5);
        Expression simplified = num.simplify(Map.of());
        assertEquals(new Number(5), simplified);
    }
    
    @Test
    public void testSimplifyVariable() {
        Expression var = new Variable("x");
        Expression simplified = var.simplify(Map.of("x", 3.0));
        assertEquals(new Number(3), simplified);
    }
}