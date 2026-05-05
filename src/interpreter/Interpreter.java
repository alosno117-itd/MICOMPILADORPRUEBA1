package interpreter;

import ast.*;
import symbols.SymbolTable;

public class Interpreter {
    private SymbolTable symbolTable;

    public Interpreter(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    // Este método es el "cerebro" que recorre el árbol
    public double visit(ExpressionNode node) {
        
        // Si es un número (ej. 10)
        if (node instanceof NumberNode) {
            return ((NumberNode) node).value;
        } 
        
        // Si es usar una variable (ej. a + 5)
        if (node instanceof VariableNode) {
            String varName = ((VariableNode) node).name;
            return (double) symbolTable.get(varName); // Lo busca en la memoria
        }

        // NUEVO: Si es guardar una variable (ej. let x := 10 + 5)
        if (node instanceof AssignmentNode) {
            AssignmentNode assign = (AssignmentNode) node;
            // Primero calculamos cuánto vale la operación de la derecha
            double value = visit(assign.value); 
            // Luego lo guardamos en la tabla de símbolos
            symbolTable.define(assign.variableName, value);
            return value;
        }

        // Si es una operación matemática (+, -, *, /)
        if (node instanceof BinaryOpNode) {
            BinaryOpNode op = (BinaryOpNode) node;
            double left = visit(op.left);
            double right = visit(op.right);

            switch (op.operator) {
                case TOKEN_PLUS:  return left + right;
                case TOKEN_MINUS: return left - right;
                case TOKEN_MULT:  return left * right;
                case TOKEN_DIV:   
                    if (right == 0) throw new RuntimeException("Error: División por cero.");
                    return left / right;
                case TOKEN_MOD:   return left % right;
                default: throw new RuntimeException("Operador desconocido.");
            }
        }
        
        return 0;
    }
}