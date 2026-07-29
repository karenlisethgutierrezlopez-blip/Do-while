import javax.swing.*;

public class Ejemplo4 {
    public static void main(String[] args) {

            String clave;

            do {
                clave = JOptionPane.showInputDialog("Ingrese la contraseña:");
            } while (!clave.equals("java123"));

            JOptionPane.showMessageDialog(null, "¡Bienvenido!");
    }
}

