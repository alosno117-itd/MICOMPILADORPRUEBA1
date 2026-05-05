package ast;

import tokens.TokenType;

public class BinaryOpNode extends ExpressionNode {
    public ExpressionNode left;
    public TokenType operator;
    public ExpressionNode right;

    public BinaryOpNode(ExpressionNode left, TokenType operator, ExpressionNode right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }
}