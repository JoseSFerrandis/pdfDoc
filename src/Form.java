import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;

public class Form {
    public static JFrame frame=new JFrame();

    public static void main(String[] args) {
        frame.setJMenuBar(Menus.setMenu());
        Datos.setDatos();

        JButton button=new JButton("Crear PDF");
        frame.add(button);
        button.addActionListener(e -> {
            try {
                iniciarPDF();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        iniciarFrame();

    }
    public static void iniciarFrame(){
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void iniciarPDF() throws IOException {

        SimpleReport.main(null);
        Desktop.getDesktop().open(new File("src/Students.pdf"));
    }
}
