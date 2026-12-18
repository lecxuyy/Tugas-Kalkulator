package TugasKalkulator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KalkulatorApp extends JFrame implements ActionListener {
    private final KalkulatorScientific calc = new KalkulatorScientific();

    private final JLabel lblMode;
    private final JTextField txtLayar;

    private double angkaPertama = 0;
    private String operator = "";
    private boolean mulaiBaru = true;

    public KalkulatorApp() {
        setTitle("Kalkulator Scientific");
        setSize(420, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Color bgUtama = new Color(18, 20, 26);
        Color bgLayar = new Color(27, 30, 38);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(bgUtama);
        root.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        lblMode = new JLabel(calc.getInfoMode());
        lblMode.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblMode.setForeground(new Color(140, 150, 175));

        JPanel panelLayar = new JPanel(new BorderLayout());
        panelLayar.setBackground(bgLayar);
        panelLayar.setBorder(BorderFactory.createEmptyBorder(18, 14, 18, 14));

        txtLayar = new JTextField("0");
        txtLayar.setFont(new Font("SansSerif", Font.BOLD, 36));
        txtLayar.setHorizontalAlignment(SwingConstants.RIGHT);
        txtLayar.setEditable(false);
        txtLayar.setBackground(bgLayar);
        txtLayar.setForeground(Color.WHITE);
        txtLayar.setBorder(null);

        panelLayar.add(txtLayar, BorderLayout.CENTER);

        JPanel bagianAtas = new JPanel(new BorderLayout(8, 8));
        bagianAtas.setBackground(bgUtama);
        bagianAtas.add(lblMode, BorderLayout.NORTH);
        bagianAtas.add(panelLayar, BorderLayout.CENTER);

        String[] tombol = {
            "sin", "cos", "tan", "C",
            "log", "ln",  "√",   "⌫",
            "x²",  "x^y", "n!",  "/",
            "7",   "8",   "9",   "*",
            "4",   "5",   "6",   "-",
            "1",   "2",   "3",   "+",
            "%",   "0",   ".",   "="
        };

        JPanel panelTombol = new JPanel(new GridLayout(7, 4, 8, 8));
        panelTombol.setBackground(bgUtama);

        for (String t : tombol) {
            panelTombol.add(buatTombol(t));
        }

        root.add(bagianAtas, BorderLayout.NORTH);
        root.add(panelTombol, BorderLayout.CENTER);
        add(root);
    }

    private JButton buatTombol(String teks) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);

        if (teks.equals("=")) {
            btn.setBackground(new Color(255, 138, 0));
            btn.setForeground(Color.WHITE);
        } else if (teks.equals("C") || teks.equals("⌫")) {
            btn.setBackground(new Color(168, 50, 62));
            btn.setForeground(Color.WHITE);
        } else if (teks.matches("[+\\-*/]")) {
            btn.setBackground(new Color(48, 54, 70));
            btn.setForeground(new Color(255, 180, 75));
        } else if (teks.matches("[0-9.]|%")) {
            btn.setBackground(new Color(38, 42, 54));
            btn.setForeground(Color.WHITE);
        } else {
            btn.setBackground(new Color(30, 33, 44));
            btn.setForeground(new Color(160, 195, 255));
        }

        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            if (cmd.matches("[0-9]")) {
                if (mulaiBaru || txtLayar.getText().equals("0")) {
                    txtLayar.setText(cmd);
                    mulaiBaru = false;
                } else {
                    txtLayar.setText(txtLayar.getText() + cmd);
                }
            } else if (cmd.equals(".")) {
                if (mulaiBaru) {
                    txtLayar.setText("0.");
                    mulaiBaru = false;
                } else if (!txtLayar.getText().contains(".")) {
                    txtLayar.setText(txtLayar.getText() + ".");
                }
            } else if (cmd.equals("C")) {
                txtLayar.setText("0");
                angkaPertama = 0;
                operator = "";
                mulaiBaru = true;
            } else if (cmd.equals("⌫")) {
                String teks = txtLayar.getText();
                if (teks.length() > 1 && !mulaiBaru) {
                    txtLayar.setText(teks.substring(0, teks.length() - 1));
                } else {
                    txtLayar.setText("0");
                    mulaiBaru = true;
                }
            } else if (cmd.matches("[+\\-*/]") || cmd.equals("x^y")) {
                angkaPertama = Double.parseDouble(txtLayar.getText());
                operator = cmd.equals("x^y") ? "^" : cmd;
                mulaiBaru = true;
            } else if (cmd.equals("=")) {
                if (!operator.isEmpty()) {
                    double angkaKedua = Double.parseDouble(txtLayar.getText());
                    double hasil = 0;

                    switch (operator) {
                        case "+": hasil = calc.tambah(angkaPertama, angkaKedua); break;
                        case "-": hasil = calc.kurang(angkaPertama, angkaKedua); break;
                        case "*": hasil = calc.kali(angkaPertama, angkaKedua); break;
                        case "/": hasil = calc.bagi(angkaPertama, angkaKedua); break;
                        case "^": hasil = calc.pangkat(angkaPertama, angkaKedua); break;
                    }

                    txtLayar.setText(formatAngka(hasil));
                    operator = "";
                    mulaiBaru = true;
                }
            } else {
                double val = Double.parseDouble(txtLayar.getText());
                double hasil = 0;

                switch (cmd) {
                    case "%":   hasil = calc.persen(val); break;
                    case "x²":  hasil = calc.kuadrat(val); break;
                    case "√":   hasil = calc.akarKuadrat(val); break;
                    case "sin": hasil = calc.sin(val); break;
                    case "cos": hasil = calc.cos(val); break;
                    case "tan": hasil = calc.tan(val); break;
                    case "log": hasil = calc.logaritma(val); break;
                    case "ln":  hasil = calc.ln(val); break;
                    case "n!":
                        if (val != Math.floor(val)) {
                            throw new IllegalArgumentException("Input faktorial harus bilangan bulat");
                        }
                        hasil = calc.faktorial((int) val);
                        break;
                }

                txtLayar.setText(formatAngka(hasil));
                mulaiBaru = true;
            }
        } catch (ArithmeticException | IllegalArgumentException ex) {
            txtLayar.setText("Error");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            operator = "";
            mulaiBaru = true;
        }
    }

    private String formatAngka(double nilai) {
        if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
            throw new ArithmeticException("Hasil tidak terdefinisi");
        }
        if (Math.abs(nilai) < 1e-10) {
            return "0";
        }
        if (nilai == (long) nilai) {
            return String.format("%d", (long) nilai);
        }
        return String.format("%.6f", nilai).replaceAll("0+$", "").replaceAll("\\.$", "");
    }
}