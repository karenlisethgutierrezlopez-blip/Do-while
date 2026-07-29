import javax.swing.*;

public class Ejemplo3 {
    public static void main(String[] args) {
        double nota;
        double suma = 0;
        double mayor = 0;
        double menor = 5;
        int cantidad = 0;

        do {

            nota = Double.parseDouble(JOptionPane.showInputDialog("Ingrese una nota (0-5)\nDigite -1 para terminar"));

            if (nota >= 0 && nota <= 5) {

                suma += nota;
                cantidad++;

                if (nota > mayor) {
                    mayor = nota;
                }

                if (nota < menor) {
                    menor = nota;
                }

            }

        } while (nota != -1);

        if (cantidad > 0) {

            JOptionPane.showMessageDialog(null, "Cantidad de notas: " + cantidad + "\nPromedio: " + (suma / cantidad) + "\nMayor: " + mayor + "\nMenor: " + menor);

        } else {
            JOptionPane.showMessageDialog(null, "No ingresó notas");
        }

    }
}

