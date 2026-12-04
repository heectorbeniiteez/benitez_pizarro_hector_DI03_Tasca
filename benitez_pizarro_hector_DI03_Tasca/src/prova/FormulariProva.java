package prova;

import java.awt.EventQueue;
import java.awt.GridLayout;
import java.time.LocalTime;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import rellotge.RellotgeDigital;

/**
 * Formulari de prova del component RellotgeDigital.
 * Posa el rellotge, canvia el format de 12 a 24 hores i programa una alarma.
 */
public class FormulariProva extends JFrame {

    private RellotgeDigital rellotgeDigital1;
    private JCheckBox jCheckBox1;
    private JButton jButton1;
    private JLabel jLabel1;

    public FormulariProva() {
        setTitle("Prova del rellotge");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));

        rellotgeDigital1 = new RellotgeDigital();
        jCheckBox1 = new JCheckBox("Format 24 hores");
        jCheckBox1.setSelected(true);
        jButton1 = new JButton("Programar alarma d'aqui a 1 minut");
        jLabel1 = new JLabel("Alarma no programada");

        add(rellotgeDigital1);
        add(jCheckBox1);
        add(jButton1);
        add(jLabel1);

        // canvia el format del rellotge
        jCheckBox1.addActionListener(e -> rellotgeDigital1.setFormat24Hores(jCheckBox1.isSelected()));

        // programa l'alarma per d'aqui a 1 minut
        jButton1.addActionListener(e -> programaAlarma());

        // quan salta l'alarma, capturem l'esdeveniment i mostrem el missatge
        rellotgeDigital1.addAlarmaListener(evt -> JOptionPane.showMessageDialog(this,
                evt.getMissatge(),
                String.format("Alarma de les %02d:%02d", evt.getHora(), evt.getMinut()),
                JOptionPane.INFORMATION_MESSAGE));

        pack();
        setLocationRelativeTo(null);
    }

    private void programaAlarma() {
        LocalTime alarma = LocalTime.now().plusMinutes(1);
        rellotgeDigital1.setHoraAlarma(alarma.getHour());
        rellotgeDigital1.setMinutAlarma(alarma.getMinute());
        rellotgeDigital1.setMissatgeAlarma("Ha sonat l'alarma!");
        rellotgeDigital1.setAlarmaActiva(true);
        jLabel1.setText(String.format("Alarma programada per les %02d:%02d",
                alarma.getHour(), alarma.getMinute()));
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FormulariProva().setVisible(true));
    }
}
