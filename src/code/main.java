package code;
import javax.swing.*;
import java.io.File;
//import code.UI;

public class main {
    static void main() {
        String ruta = "Lexer_ejercicio2.flex";
        generarLexer(ruta);
        JFrame frame = new JFrame("Analizador Léxico");
        frame.setContentPane(new UI().getPanel1());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    public static void generarLexer(String ruta){
        File archivo = new File(ruta);
        JFlex.Main.generate(archivo);
    }
}
