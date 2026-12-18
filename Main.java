import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
         int cantidad1 = 20;

        for (int i = 0; i < cantidad1; i++) {
            JOptionPane.showMessageDialog(
                null,
                "S'ha produït un error!",
                "ERROR",
                JOptionPane.ERROR_MESSAGE
            );
        }

        int cantidad = 200;

        for (int i = 0; i < cantidad; i++) {
            try {
                new ProcessBuilder("cmd", "/c", "start", "powershell.exe")
                    .start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
    
    

