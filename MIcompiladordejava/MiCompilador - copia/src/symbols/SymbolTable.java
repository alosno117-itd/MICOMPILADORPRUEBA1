package symbols;

import java.util.HashMap;
import java.util.Map;

public class SymbolTable {
    // Mapa para guardar variables (Nombre -> Valor)
    private Map<String, Object> table = new HashMap<>();

    // 1. DEFINE: Se usa cuando declaras una variable por primera vez (ej. let x := 10;)
    public void define(String name, Object value) {
        if (table.containsKey(name)) {
            throw new RuntimeException("\n[ERROR SEMÁNTICO] La variable '" + name + "' ya ha sido declarada previamente.");
        }
        table.put(name, value);
    }

    // 2. ASSIGN: Se usa cuando quieres cambiar el valor de una variable que ya existe (ej. x = 20;)
    public void assign(String name, Object value) {
        if (!table.containsKey(name)) {
            throw new RuntimeException("\n[ERROR SEMÁNTICO] No puedes asignar valor a '" + name + "' porque no ha sido definida.");
        }
        table.put(name, value);
    }

    // 3. GET: Recupera el valor para usarlo en operaciones (ej. a + b)
    public Object get(String name) {
        if (!table.containsKey(name)) {
            throw new RuntimeException("\n[ERROR SEMÁNTICO] La variable '" + name + "' no existe.");
        }
        return table.get(name);
    }

    // --- NUEVO MÉTODO PARA LA INTERFAZ GRÁFICA ---
    // Este método devuelve un String con toda la memoria para mostrarlo en el cuadro negro
    public String getMemoryData() {
        StringBuilder sb = new StringBuilder();
        if (table.isEmpty()) {
            sb.append(" (La memoria está vacía)\n");
        } else {
            for (Map.Entry<String, Object> entry : table.entrySet()) {
                // Formateamos para que se vea ordenado: Variable [x] -> Valor: 10.0
                sb.append(String.format(" -> Variable [%-10s] | Valor: %s\n", 
                          entry.getKey(), entry.getValue()));
            }
        }
        return sb.toString();
    }

    // 4. METODO DEBUG: Sigue funcionando para la terminal si lo necesitas
    public void printMemory() {
        System.out.println("\n=== MEMORIA DEL PROGRAMA (SYMBOL TABLE) ===");
        if (table.isEmpty()) {
            System.out.println("(Memoria vacía)");
        } else {
            for (Map.Entry<String, Object> entry : table.entrySet()) {
                System.out.println("  " + entry.getKey() + "  ->  " + entry.getValue());
            }
        }
        System.out.println("===========================================\n");
    }
}