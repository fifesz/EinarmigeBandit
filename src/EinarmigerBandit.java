import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class EinarmigerBandit extends JFrame {
    private JLabel lblW1, lblW2, lblW3, lblGuthaben;
    private JButton btnStart;
    private int guthaben = 100;
    private Random random = new Random();

    public EinarmigerBandit() {
        setTitle("Einarmiger Bandit 🎰");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        lblGuthaben = new JLabel("Guthaben: " + guthaben + " Euro", SwingConstants.CENTER);
        lblGuthaben.setFont(new Font("Broadway", Font.BOLD, 18));
        add(lblGuthaben, BorderLayout.NORTH);

        JPanel panelWuerfel = new JPanel(new GridLayout(1, 3, 10, 10));
        lblW1 = new JLabel();
        lblW2 = new JLabel();
        lblW3 = new JLabel();

        lblW1 = new JLabel("?");
        lblW2 = new JLabel("?");
        lblW3 = new JLabel("?");

        lblW1.setHorizontalAlignment(SwingConstants.CENTER);
        lblW2.setHorizontalAlignment(SwingConstants.CENTER);
        lblW3.setHorizontalAlignment(SwingConstants.CENTER);

        lblW1.setFont(new Font("Castellar", Font.BOLD, 30));
        lblW2.setFont(new Font("Castellar", Font.BOLD, 30));
        lblW3.setFont(new Font("Castellar", Font.BOLD, 30));

        panelWuerfel.add(lblW1);
        panelWuerfel.add(lblW2);
        panelWuerfel.add(lblW3);
        add(panelWuerfel, BorderLayout.CENTER);

        btnStart = new JButton("Start");
        btnStart.setFont(new Font("Broadway", Font.BOLD, 16));
        btnStart.addActionListener(e -> spielen());
        add(btnStart, BorderLayout.SOUTH);

        setSize(400, 300);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void spielen() {
        if (guthaben < 10) {
            JOptionPane.showMessageDialog(this, "Spiel beendet.", "Ende", JOptionPane.INFORMATION_MESSAGE);
            btnStart.setEnabled(false);
            return;
        }
        guthaben -= 10; // Einsatz
        int w1 = random.nextInt(6) + 1;
        int w2 = random.nextInt(6) + 1;
        int w3 = random.nextInt(6) + 1;

        String[] dateien = {"eins.png", "zwei.png", "drei.png", "vier.png", "fuenf.png", "sechs.png"};
        lblW1.setIcon(new ImageIcon("Icons/" + dateien[w1 - 1]));
        lblW2.setIcon(new ImageIcon("Icons/" + dateien[w2 - 1]));
        lblW3.setIcon(new ImageIcon("Icons/" + dateien[w3 - 1]));

        lblW1.setText(null);
        lblW2.setText(null);
        lblW3.setText(null);

        int gewinn = 0;
        if (w1 == w2 && w2 == w3) {
            gewinn = 100;
        } else if (w1 == w2 || w1 == w3 || w2 == w3) {
            gewinn = 20;
        }
        guthaben += gewinn;
        lblGuthaben.setText("Guthaben: " + guthaben + " Euro");

        if (gewinn > 0) {
            JOptionPane.showMessageDialog(this, "Gewinn: " + gewinn + " Euro!", "Glückwunsch", JOptionPane.INFORMATION_MESSAGE);
        }

        if (guthaben <= 0) {
            JOptionPane.showMessageDialog(this, "Kein Guthaben", "Ende", JOptionPane.WARNING_MESSAGE);
            btnStart.setEnabled(false);
        }
    }
}