/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rellotge;

import java.io.Serializable;
import javax.swing.JLabel;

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

    // Constructor sense arguments, obligatori en un JavaBean
    public RellotgeDigital() {
    }

    public boolean isFormat24Hores() {
        return format24Hores;
    }

    public void setFormat24Hores(boolean format24Hores) {
        boolean anterior = this.format24Hores;
        this.format24Hores = format24Hores;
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