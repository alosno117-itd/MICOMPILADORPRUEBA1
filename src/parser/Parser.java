package parser;

import lexer.Lexer;
import tokens.Token;
import tokens.TokenType;
import ast.*; 
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Parser {
    private Lexer lexer;
    private Token currentToken;

    public Parser(Lexer lexer) throws IOException {
        this.lexer = lexer;
        this.currentToken = lexer.getNextToken(); 
    }

    private void eat(TokenType type) throws IOException {
        if (currentToken.type == type) {
            currentToken = lexer.getNextToken();
        } else {
            throw new RuntimeException("[ERROR SINTÁCTICO] Se esperaba " + type + " en línea " + currentToken.line + " pero se encontró " + currentToken.type);
        }
    }

    // 1. EL BUCLE PRINCIPAL
    public List<ExpressionNode> parse() throws IOException {
        List<ExpressionNode> statements = new ArrayList<>();
        while (currentToken.type != TokenType.TOKEN_EOF) {
            statements.add(statement()); // Llama al selector de sentencias
        }
        return statements;
    }

    // 2. SELECTOR DE SENTENCIAS
    private ExpressionNode statement() throws IOException {
        if (currentToken.type == TokenType.KW_LET) {
            return declarationStatement();
        } else {
            ExpressionNode expr = expression();
            eat(TokenType.TOKEN_SEMICOLON);
            return expr;
        }
    }

    // 3. REGLA: Declaración de variables (let x := ...)
    private ExpressionNode declarationStatement() throws IOException {
        eat(TokenType.KW_LET);
        
        Token idToken = currentToken; // Guardamos el token de la variable (ej. 'a')
        eat(TokenType.TOKEN_ID);
        
        eat(TokenType.TOKEN_ASSIGN_DEF);
        
        ExpressionNode value = expression(); // Leemos la fórmula matemática
        eat(TokenType.TOKEN_SEMICOLON);
        
        // ¡Creamos y devolvemos el Nodo de Asignación!
        return new AssignmentNode(idToken.lexeme, value);
    }

    // ==========================================
    // JERARQUÍA MATEMÁTICA
    // ==========================================

    private ExpressionNode expression() throws IOException {
        ExpressionNode node = term();
        while (currentToken.type == TokenType.TOKEN_PLUS || currentToken.type == TokenType.TOKEN_MINUS) {
            TokenType operator = currentToken.type;
            eat(operator);
            node = new BinaryOpNode(node, operator, term());
        }
        return node;
    }

    private ExpressionNode term() throws IOException {
        ExpressionNode node = factor();
        while (currentToken.type == TokenType.TOKEN_MULT || 
               currentToken.type == TokenType.TOKEN_DIV || 
               currentToken.type == TokenType.TOKEN_MOD) {
            TokenType operator = currentToken.type;
            eat(operator);
            node = new BinaryOpNode(node, operator, factor());
        }
        return node;
    }

    private ExpressionNode factor() throws IOException {
        Token token = currentToken;
        
        if (token.type == TokenType.TOKEN_NUM) {
            eat(TokenType.TOKEN_NUM);
            return new NumberNode(Double.parseDouble(token.lexeme));
        } 
        else if (token.type == TokenType.TOKEN_ID) {
            eat(TokenType.TOKEN_ID);
            return new VariableNode(token.lexeme);
        } 
        else if (token.type == TokenType.TOKEN_LPAREN) {
            eat(TokenType.TOKEN_LPAREN);
            ExpressionNode node = expression();
            eat(TokenType.TOKEN_RPAREN);
            return node;
        }
        throw new RuntimeException("Error: Expresión inválida en línea " + token.line + ". Se encontró: " + token.lexeme);
    }
}