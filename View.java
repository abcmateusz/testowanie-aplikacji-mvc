import javax.swing.*;
import java.awt.*;

public class View extends JFrame {

    private JTextField poleLiczby = new JTextField(10);
    private JButton przyciskOblicz = new JButton("Oblicz");
    private JLabel wynikLabel = new JLabel("Wynik: ");

    public View() {
        setTitle("MVC Swing");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 1));
        panel.add(poleLiczby);
        panel.add(przyciskOblicz);
        panel.add(wynikLabel);

        add(panel);
    }

    public String getLiczbaText() {
        return poleLiczby.getText();
    }

    public void setWynik(String wynik) {
        wynikLabel.setText("Wynik: " + wynik);
    }

    public JButton getPrzyciskOblicz() {
        return przyciskOblicz;
    }
}