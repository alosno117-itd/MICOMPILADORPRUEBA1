package ast;

public class AssignmentNode extends ExpressionNode {
    public String variableName;
    public ExpressionNode value;

    public AssignmentNode(String variableName, ExpressionNode value) {
        this.variableName = variableName;
        this.value = value;
    }
}