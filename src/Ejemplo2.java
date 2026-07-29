import javax.swing.*;

public class Ejemplo2 {
    public static void main(String[] args) {
        double saldo = 500000;
        int opcion;
        double dinero;

        do {

            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "1. Consultar saldo\n" +
                    "2. Retirar dinero\n" +
                    "3. Depositar dinero\n" +
                    "4. Salir"));

            switch (opcion) {

                case 1:
                    JOptionPane.showMessageDialog(null, "Saldo: $" + saldo);
                    break;

                case 2:
                    dinero = Double.parseDouble(JOptionPane.showInputDialog("¿Cuánto desea retirar?"));

                    if (dinero <= saldo) {
                        saldo -= dinero;
                        JOptionPane.showMessageDialog(null, "Retiro exitoso");
                    } else {
                        JOptionPane.showMessageDialog(null, "Saldo insuficiente");
                    }
                    break;

                case 3:
                    dinero = Double.parseDouble(JOptionPane.showInputDialog("¿Cuánto desea depositar?"));
                    saldo += dinero;
                    JOptionPane.showMessageDialog(null, "Depósito realizado");
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null, "Gracias por usar el cajero");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");

            }

        } while (opcion != 4);

    }
}
