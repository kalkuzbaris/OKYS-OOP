package okys.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class OkysArayuz extends JFrame {
    private final JComboBox<String> rolKutusu = new JComboBox<>(new String[]{"OGRENCI", "AKADEMISYEN"});
    private final JTextField kullaniciIdAlani = new JTextField("U1", 8);
    private final JTextField adSoyadAlani = new JTextField("Baris Kalkuz", 16);
    private final JComboBox<String> kitapKutusu = new JComboBox<>(new String[]{
        "ISBN-01 - Clean Code",
        "ISBN-02 - Design Patterns"
    });
    private final JTextField gecikmeAlani = new JTextField("0", 5);
    private final JTextArea logAlani = new JTextArea(10, 50);

    public OkysArayuz() {
        super("OKYS - Kutuphane Yonetim Sistemi");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel ustPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ustPanel.add(new JLabel("Rol:"));
        ustPanel.add(rolKutusu);
        ustPanel.add(new JLabel("ID:"));
        ustPanel.add(kullaniciIdAlani);
        ustPanel.add(new JLabel("Ad Soyad:"));
        ustPanel.add(adSoyadAlani);

        JPanel ortaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ortaPanel.add(new JLabel("Kitap:"));
        ortaPanel.add(kitapKutusu);
        ortaPanel.add(new JLabel("Gecikme (gun):"));
        ortaPanel.add(gecikmeAlani);

        JButton oduncBtn = new JButton("Odunc Ver");
        JButton iadeBtn = new JButton("Iade Al");
        ortaPanel.add(oduncBtn);
        ortaPanel.add(iadeBtn);

        logAlani.setEditable(false);
        add(ustPanel, BorderLayout.NORTH);
        add(ortaPanel, BorderLayout.CENTER);
        add(new JScrollPane(logAlani), BorderLayout.SOUTH);

        oduncBtn.addActionListener(e -> {
            String satir = "[ODUNC] " + rolKutusu.getSelectedItem() + " | " + adSoyadAlani.getText()
                + " -> " + kitapKutusu.getSelectedItem() + System.lineSeparator();
            logAlani.append(satir);
        });

        iadeBtn.addActionListener(e -> {
            String satir = "[IADE] " + kitapKutusu.getSelectedItem()
                + " | Gecikme: " + gecikmeAlani.getText() + " gun" + System.lineSeparator();
            logAlani.append(satir);
        });

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OkysArayuz().setVisible(true));
    }
}