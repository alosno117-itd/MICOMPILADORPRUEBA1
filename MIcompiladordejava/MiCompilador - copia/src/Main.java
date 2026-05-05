import javax.swing.SwingUtilities;
import javax.swing.UIManager;


public class Main {
    public static void main(String[] args) {
        // --- 1. AJUSTE VISUAL (Look and Feel) ---
        // Esto hace que la ventana use el diseño de Windows/macOS en lugar del de Java antiguo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("[AVISO] Usando interfaz visual por defecto.");
        }

        // --- 2. ENCABEZADO DE CONSOLA PROFESIONAL ---
        imprimirBanner();

        // --- 3. LANZAR INTERFAZ GRÁFICA ---
        SwingUtilities.invokeLater(() -> {
            try {
                System.out.println("[INFO] " + obtenerTimestamp() + " - Iniciando AnalizadorUI...");
                
                AnalizadorUI gui = new AnalizadorUI();
                
                // Ajustes de la ventana
                gui.setLocationRelativeTo(null); // Centra la ventana
                gui.setTitle("Compilador ITD - ");
                gui.setVisible(true);
                
                System.out.println("[OK] Interfaz cargada exitosamente.");
            } catch (Exception e) {
                System.err.println("[CRÍTICO] Error al lanzar la interfaz: " + e.getMessage());
                e.printStackTrace();
            }
        });

        // --- 4. RUNTIME HOOK (Mensaje al cerrar) ---
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n[SISTEMA] Finalizando sesión. Limpiando memoria...");
            System.out.println("[SISTEMA] ¡Hasta luego, equipo!");
        }));
    }

    // Método auxiliar para el banner
    private static void imprimirBanner() {
        System.out.println("##############################################");
        System.out.println("#                                            #");
        System.out.println("#   SISTEMA DE ANÁLISIS LÉXICO Y SINTÁCTICO  #");
        System.out.println("#      Instituto Tecnológico de Durango      #");
        System.out.println("#                                            #");
        System.out.println("##############################################");
        System.out.println("[SISTEMA] Versión 1.0 estable.");
    }

    // Método para simular un log con tiempo
    private static String obtenerTimestamp() {
        return new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date());
    }
}