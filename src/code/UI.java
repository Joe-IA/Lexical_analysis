package code;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UI {
    private JTextArea JTextAreaResultado;
    private JPanel panel1;
    private JTextField JTextFieldEntrada;
    private JButton JButtonGenerar_Analisis;

    public UI() {
        JButtonGenerar_Analisis.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                File archivo = new File("archivo.txt");
                PrintWriter escribir;
                try {
                    escribir = new PrintWriter(archivo);
                    escribir.print(JTextFieldEntrada.getText());
                    escribir.close();
                } catch (FileNotFoundException ex) {
                    Logger.getLogger(UI.class.getName()).log(Level.SEVERE, null, ex);
                }
                try {
                    Reader lector = new BufferedReader(new FileReader("archivo.txt"));
                    Lexer lexer = new Lexer(lector);
                    String resultado = "";
                    while(true){
                        try {
                            Tokens tokens = lexer.yylex();
                            if (tokens == null){
                                resultado += "FIN";
                                JTextAreaResultado.setText(resultado);
                                return;
                            }
                            switch(tokens){
                                case ERROR: {
                                    resultado += "Simbolo no definido \n";
                                    break;
                                }
                                case Private: case Web: case Bus: case Taxi: case Email:
                                    {
                                    resultado += lexer.lexeme + " Es un " + tokens + "\n";
                                    break;
                                }
                                default:{
                                    resultado += "Token: " + tokens+ "\n";
                                    break;
                                }
                            }
                        } catch (IOException ex) {
                            Logger.getLogger(UI.class.getName()).log(Level.SEVERE, null,
                                    ex);
                        }
                    }
                } catch (FileNotFoundException ex) {
                    Logger.getLogger(UI.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    public JPanel getPanel1() {
        return panel1;
    }
}