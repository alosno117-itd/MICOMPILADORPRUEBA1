import ast.ExpressionNode;
import interpreter.Interpreter;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import lexer.Lexer;
import parser.Parser;
import symbols.SymbolTable;

public class AnalizadorUI extends JFrame {
    private JTextArea inputArea;
    private JTable errorTable;
    private DefaultTableModel tableModel;
    private JTextArea outputArea;

    public AnalizadorUI() {
        // Configuración básica de la ventana - Incluyendo nombres del equipo
        setTitle("Analizador e Intérprete - ITD ");
        setSize(900, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        // 1. Área de entrada de código (Arriba)
        inputArea = new JTextArea("let base := 50;\nlet altura := 20;\nlet area := (base * altura) / 2;");
        inputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        inputArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollInput = new JScrollPane(inputArea);
        scrollInput.setBorder(BorderFactory.createTitledBorder("Editor de Código"));

        // 2. Tabla de Errores (Centro)
        String[] columns = {"Tipo de Error", "Descripción del Problema"};
        tableModel = new DefaultTableModel(columns, 0);
        errorTable = new JTable(tableModel);
        errorTable.setFillsViewportHeight(true);
        errorTable.setRowHeight(25);
        errorTable.setSelectionBackground(new Color(255, 200, 200)); 
        JScrollPane scrollTable = new JScrollPane(errorTable);
        scrollTable.setPreferredSize(new Dimension(900, 180));
        scrollTable.setBorder(BorderFactory.createTitledBorder("Panel de Diagnóstico (Errores)"));

        // 3. Consola de Salida (Abajo)
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setBackground(new Color(20, 20, 20));
        outputArea.setForeground(new Color(0, 255, 255)); // Cian brillante
        outputArea.setFont(new Font("Monospaced", Font.BOLD, 13));
        outputArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollOutput = new JScrollPane(outputArea);
        scrollOutput.setPreferredSize(new Dimension(900, 200));
        scrollOutput.setBorder(BorderFactory.createTitledBorder("Consola de Ejecución / Memoria (SymbolTable)"));

        // 4. Botón Ejecutar (DISEÑO MÁS EVIDENTE)
        JButton btnRun = new JButton(" EJECUTAR ANÁLISIS COMPLETO");
        btnRun.setFont(new Font("Segoe UI", Font.BOLD, 18)); 
        btnRun.setBackground(new Color(34, 139, 34)); // Verde Bosque
        btnRun.setForeground(Color.BLUE);
        btnRun.setFocusPainted(false);
        btnRun.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRun.setPreferredSize(new Dimension(900, 60)); // Botón más grande
        btnRun.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.BLACK, 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        btnRun.addActionListener(e -> ejecutarMotor());

        // Organización de la interfaz
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(btnRun, BorderLayout.CENTER);
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        add(topPanel, BorderLayout.NORTH);
        add(scrollInput, BorderLayout.CENTER);
        
        JPanel southPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        southPanel.add(scrollTable);
        southPanel.add(scrollOutput);
        southPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        add(southPanel, BorderLayout.SOUTH);
    }

    private void ejecutarMotor() {
        tableModel.setRowCount(0); 
        outputArea.setText("");     
        String sourceCode = inputArea.getText();

        try {
            outputArea.append(">>> [SISTEMA] Iniciando motores...\n");
            
            Lexer lexer = new Lexer(sourceCode);
            Parser parser = new Parser(lexer);
            List<ExpressionNode> program = parser.parse(); 
            
            SymbolTable symbols = new SymbolTable();
            Interpreter interpreter = new Interpreter(symbols);

            for (ExpressionNode stmt : program) {
                interpreter.visit(stmt);
            }
            
            outputArea.append(">>> [OK] Código interpretado correctamente.\n\n");
            
            // --- MOSTRAR VOLCADO EN LA PANTALLA ---
            outputArea.append("========== VOLCADO DE MEMORIA (SymbolTable) ==========\n");
            outputArea.append(symbols.getMemoryData()); // Obtiene el string de la tabla
            outputArea.append("======================================================");

        } catch (Exception e) {
            tableModel.addRow(new Object[]{"Error en Tiempo de Ejecución", e.getMessage()});
            outputArea.append("!!! [ERROR] El análisis se detuvo. Revisa la tabla de arriba.");
        }
    }
}