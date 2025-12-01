package expressivo;

import java.util.ArrayList;
import java.util.List;

/**
 * Parser for expression strings.
 */
class Parser {
    
    /**
     * Parse an expression string into an Expression AST.
     */
    public static Expression parse(String input) {
        String cleaned = input.replaceAll("\\s+", ""); // Remove all whitespace
        List<Token> tokens = tokenize(cleaned);
        return parseExpression(tokens);
    }
    
    private static List<Token> tokenize(String input) {
        List<Token> tokens = new ArrayList<>();
        int i = 0;
        int n = input.length();
        
        while (i < n) {
            char c = input.charAt(i);
            
            if (Character.isDigit(c) || c == '.') {
                // Parse number
                StringBuilder number = new StringBuilder();
                boolean hasDecimal = false;
                while (i < n && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                    if (input.charAt(i) == '.') {
                        if (hasDecimal) {
                            throw new IllegalArgumentException("Invalid number: multiple decimal points");
                        }
                        hasDecimal = true;
                    }
                    number.append(input.charAt(i));
                    i++;
                }
                tokens.add(new Token(TokenType.NUMBER, number.toString()));
            } else if (Character.isLetter(c)) {
                // Parse variable
                StringBuilder variable = new StringBuilder();
                while (i < n && Character.isLetter(input.charAt(i))) {
                    variable.append(input.charAt(i));
                    i++;
                }
                tokens.add(new Token(TokenType.VARIABLE, variable.toString()));
            } else if (c == '+') {
                tokens.add(new Token(TokenType.PLUS, "+"));
                i++;
            } else if (c == '*') {
                tokens.add(new Token(TokenType.MULTIPLY, "*"));
                i++;
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, "("));
                i++;
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, ")"));
                i++;
            } else {
                throw new IllegalArgumentException("Invalid character: " + c);
            }
        }
        
        return tokens;
    }
    
    private static Expression parseExpression(List<Token> tokens) {
        return parseAdditive(tokens, 0).expression;
    }
    
    private static ParseResult parseAdditive(List<Token> tokens, int index) {
        ParseResult left = parseMultiplicative(tokens, index);
        Expression expression = left.expression;
        index = left.index;
        
        while (index < tokens.size() && tokens.get(index).type == TokenType.PLUS) {
            index++;
            ParseResult right = parseMultiplicative(tokens, index);
            expression = new Add(expression, right.expression);
            index = right.index;
        }
        
        return new ParseResult(expression, index);
    }
    
    private static ParseResult parseMultiplicative(List<Token> tokens, int index) {
        ParseResult left = parsePrimary(tokens, index);
        Expression expression = left.expression;
        index = left.index;
        
        while (index < tokens.size() && tokens.get(index).type == TokenType.MULTIPLY) {
            index++;
            ParseResult right = parsePrimary(tokens, index);
            expression = new Multiply(expression, right.expression);
            index = right.index;
        }
        
        return new ParseResult(expression, index);
    }
    
    private static ParseResult parsePrimary(List<Token> tokens, int index) {
        if (index >= tokens.size()) {
            throw new IllegalArgumentException("Unexpected end of input");
        }
        
        Token token = tokens.get(index);
        
        if (token.type == TokenType.NUMBER) {
            double value = Double.parseDouble(token.value);
            if (value < 0) {
                throw new IllegalArgumentException("Numbers must be nonnegative");
            }
            return new ParseResult(new Number(value), index + 1);
        } else if (token.type == TokenType.VARIABLE) {
            return new ParseResult(new Variable(token.value), index + 1);
        } else if (token.type == TokenType.LPAREN) {
            ParseResult result = parseAdditive(tokens, index + 1);
            if (result.index >= tokens.size() || tokens.get(result.index).type != TokenType.RPAREN) {
                throw new IllegalArgumentException("Missing closing parenthesis");
            }
            return new ParseResult(result.expression, result.index + 1);
        } else {
            throw new IllegalArgumentException("Unexpected token: " + token.value);
        }
    }
    
    private static class Token {
        final TokenType type;
        final String value;
        
        Token(TokenType type, String value) {
            this.type = type;
            this.value = value;
        }
    }
    
    private enum TokenType {
        NUMBER, VARIABLE, PLUS, MULTIPLY, LPAREN, RPAREN
    }
    
    private static class ParseResult {
        final Expression expression;
        final int index;
        
        ParseResult(Expression expression, int index) {
            this.expression = expression;
            this.index = index;
        }
    }
}