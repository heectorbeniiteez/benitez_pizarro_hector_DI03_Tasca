package rellotge;

import java.awt.Color;
import java.awt.Font;
import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 * Component rellotge digital amb alarma.
 * Es un JLabel, així es pot posar a qualsevol formulari.
 */
public class RellotgeDigital extends JLabel implements Serializable {

    private boolean format24Hores = true;
    private boolean alarmaActiva = false;
    private int horaAlarma = 0;
    private int minutAlarma = 0;
    private String missatgeAlarma = "Alarma!";

    // temporitzador que fa avançar el rellotge cada segon
    private transient Timer temporitzador;

    // per no disparar l'alarma a cada segon del minut programat
    private boolean alarmaDisparada = false;

    // Constructor sense arguments, obligatori en un JavaBean
    public RellotgeDigital() {
        // aspecte del rellotge
        setHorizontalAlignment(SwingConstants.CENTER);
        setFont(new Font("Monospaced", Font.BOLD, 32));
        setOpaque(true);
        setBackground(Color.BLACK);
        setForeground(Color.GREEN);

        // mostrem l'hora de seguida i després es refresca cada segon
        actualitzaHora();
        temporitzador = new Timer(1000, e -> {
            actualitzaHora();
            comprovaAlarma();
        });
        temporitzador.start();
    }

    // Posa l'hora actual al JLabel segons el format triat
    private void actualitzaHora() {
        LocalTime ara = LocalTime.now();
        DateTimeFormatter format;
        if (format24Hores) {
            format = DateTimeFormatter.ofPattern("HH:mm:ss");
        } else {
            format = DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);
        }
        setText(ara.format(format));
    }

    // Mira si toca que soni l'alarma. Nomes ha de saltar una vegada per minut
    private void comprovaAlarma() {
        LocalTime ara = LocalTime.now();
        boolean toca = alarmaActiva
                && ara.getHour() == horaAlarma
                && ara.getMinute() == minutAlarma;

        if (toca && !alarmaDisparada) {
            alarmaDisparada = true;
            fireAlarmaActivada();
        } else if (!toca) {
            alarmaDisparada = false;
        }
    }

    // Per apuntar-se i desapuntar-se als avisos de l'alarma
    public void addAlarmaListener(AlarmaListener l) {
        listenerList.add(AlarmaListener.class, l);
    }

    public void removeAlarmaListener(AlarmaListener l) {
        listenerList.remove(AlarmaListener.class, l);
    }

    // Crea l'esdeveniment i l'envia a tots els oients
    private void fireAlarmaActivada() {
        AlarmaEvent evt = new AlarmaEvent(this, horaAlarma, minutAlarma, missatgeAlarma);
        for (AlarmaListener l : listenerList.getListeners(AlarmaListener.class)) {
            l.alarmaActivada(evt);
        }
    }

    public boolean isFormat24Hores() {
        return format24Hores;
    }

    public void setFormat24Hores(boolean format24Hores) {
        boolean anterior = this.format24Hores;
        this.format24Hores = format24Hores;
        actualitzaHora();
        firePropertyChange("format24Hores", anterior, format24Hores);
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        boolean anterior = this.alarmaActiva;
        this.alarmaActiva = alarmaActiva;
        firePropertyChange("alarmaActiva", anterior, alarmaActiva);
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma < 0 || horaAlarma > 23) {
            throw new IllegalArgumentException("L'hora ha de ser entre 0 i 23");
        }
        int anterior = this.horaAlarma;
        this.horaAlarma = horaAlarma;
        firePropertyChange("horaAlarma", anterior, horaAlarma);
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        if (minutAlarma < 0 || minutAlarma > 59) {
            throw new IllegalArgumentException("El minut ha de ser entre 0 i 59");
        }
        int anterior = this.minutAlarma;
        this.minutAlarma = minutAlarma;
        firePropertyChange("minutAlarma", anterior, minutAlarma);
    }

    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }

    public void setMissatgeAlarma(String missatgeAlarma) {
        String anterior = this.missatgeAlarma;
        this.missatgeAlarma = missatgeAlarma;
        firePropertyChange("missatgeAlarma", anterior, missatgeAlarma);
    }
}