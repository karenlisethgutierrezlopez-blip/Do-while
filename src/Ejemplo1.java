import javax.swing.*;

public class Ejemplo1 {
    public static void main(String[] args) {

            int numeroSecreto = 17;
            int numero;
            int intentos = 0;

            do {
                numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número"));
                intentos++;

                if (numero != numeroSecreto) {
                    JOptionPane.showMessageDialog(null, "Número incorrecto");
                }

            } while (numero != numeroSecreto);

            JOptionPane.showMessageDialog(null, "¡Felicidades!\nAdivinaste el número.\nIntentos: " + intentos);
        }
    }
