import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AppLembreteAgua extends JFrame {

    private JTextField campoPeso, campoIntervalo;
    private JLabel labelMeta, labelProgresso;
    private JProgressBar barra;
    private int metaDiaria = 0;
    private int totalIngerido = 0;
    private Timer lembreteTimer;

    public AppLembreteAgua() {

        // ---- JANELA ----
        setTitle("💧 Lembrete de Hidratação");
        setSize(420, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Fundo com cor degradê usando JPanel customizado
        JPanel fundo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color c1 = new Color(180, 220, 255);
                Color c2 = new Color(230, 245, 255);
                GradientPaint gp = new GradientPaint(0, 0, c1, 0, getHeight(), c2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        fundo.setLayout(null);
        fundo.setBounds(0, 0, 420, 420);
        add(fundo);

        Font fonteTitulo = new Font("Segoe UI", Font.BOLD, 20);
        Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 15);

        JLabel titulo = new JLabel("💙 Lembrete para Beber Água");
        titulo.setBounds(50, 20, 350, 30);
        titulo.setFont(fonteTitulo);
        fundo.add(titulo);

        JLabel textoPeso = new JLabel("Seu peso (kg):");
        textoPeso.setFont(fontePadrao);
        textoPeso.setBounds(40, 80, 150, 25);
        fundo.add(textoPeso);

        campoPeso = new JTextField();
        campoPeso.setFont(fontePadrao);
        campoPeso.setBounds(180, 80, 80, 28);
        campoPeso.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        fundo.add(campoPeso);

        JLabel textoIntervalo = new JLabel("Lembrete a cada (min):");
        textoIntervalo.setFont(fontePadrao);
        textoIntervalo.setBounds(40, 120, 200, 25);
        fundo.add(textoIntervalo);

        campoIntervalo = new JTextField();
        campoIntervalo.setFont(fontePadrao);
        campoIntervalo.setBounds(220, 120, 60, 28);
        campoIntervalo.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        fundo.add(campoIntervalo);

        JButton botaoCalcular = new JButton("🔄 Calcular Meta");
        estilizarBotao(botaoCalcular);
        botaoCalcular.setBounds(40, 170, 150, 35);
        fundo.add(botaoCalcular);

        JButton botaoBeber = new JButton("💧 Registrar 250 ml");
        estilizarBotao(botaoBeber);
        botaoBeber.setBounds(210, 170, 165, 35);
        fundo.add(botaoBeber);

        labelMeta = new JLabel("Meta diária: 0 ml");
        labelMeta.setFont(fontePadrao);
        labelMeta.setBounds(40, 220, 250, 25);
        fundo.add(labelMeta);

        labelProgresso = new JLabel("Ingerido: 0 ml");
        labelProgresso.setFont(fontePadrao);
        labelProgresso.setBounds(40, 250, 250, 25);
        fundo.add(labelProgresso);

        barra = new JProgressBar();
        barra.setBounds(40, 290, 330, 30);
        barra.setStringPainted(true);
        barra.setFont(new Font("Segoe UI", Font.BOLD, 14));
        barra.setForeground(new Color(0, 128, 255));
        fundo.add(barra);

        botaoCalcular.addActionListener(e -> calcularMeta());
        botaoBeber.addActionListener(e -> registrarAgua());
    }

    // ---------- ESTILIZAÇÃO DOS BOTÕES ----------
    private void estilizarBotao(JButton botao) {
        botao.setFocusPainted(false);
        botao.setBackground(new Color(0, 128, 255));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 14));
        botao.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // ---------- CÁLCULO DA META ----------
    private void calcularMeta() {
        try {
            int peso = Integer.parseInt(campoPeso.getText());
            int intervalo = Integer.parseInt(campoIntervalo.getText());

            metaDiaria = peso * 35;
            totalIngerido = 0;

            labelMeta.setText("Meta diária: " + metaDiaria + " ml");
            labelProgresso.setText("Ingerido: 0 ml");
            barra.setMaximum(metaDiaria);
            barra.setValue(0);

            iniciarLembretes(intervalo);

            JOptionPane.showMessageDialog(this,
                    "Meta calculada! Vou te lembrar a cada " + intervalo + " minutos.",
                    "Meta configurada ✔️",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Digite valores válidos!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ---------- REGISTRAR ÁGUA ----------
    private void registrarAgua() {
        if (metaDiaria == 0) {
            JOptionPane.showMessageDialog(this,
                    "Calcule a meta primeiro!", "Aviso ⚠️", JOptionPane.WARNING_MESSAGE);
            return;
        }

        totalIngerido += 250;

        if (totalIngerido > metaDiaria)
            totalIngerido = metaDiaria;

        barra.setValue(totalIngerido);
        labelProgresso.setText("Ingerido: " + totalIngerido + " ml");

        if (totalIngerido >= metaDiaria) {
            JOptionPane.showMessageDialog(this,
                    "🎉 Parabéns! Você atingiu sua meta diária!",
                    "Meta Completa!", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ---------- LEMBRETES COM SOM ----------
    private void iniciarLembretes(int minutos) {
        if (lembreteTimer != null) {
            lembreteTimer.stop();
        }

        lembreteTimer = new Timer(minutos * 60 * 1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // 🔊 Aviso sonoro
                Toolkit.getDefaultToolkit().beep();

                JOptionPane.showMessageDialog(AppLembreteAgua.this,
                        "💧 Hora de beber água!",
                        "Lembrete 🔔",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        lembreteTimer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AppLembreteAgua().setVisible(true));
    }
}
