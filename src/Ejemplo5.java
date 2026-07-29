import javax.swing.*;

public class Ejemplo5 {
    public static void main(String[] args) {

        int numero;

        do {
            numero = Integer.parseInt(
                    JOptionPane.showInputDialog("Ingrese un número positivo"));
        } while (numero <= 0);

        JOptionPane.showMessageDialog(null, "Número válido: " + numero);
    }
}

