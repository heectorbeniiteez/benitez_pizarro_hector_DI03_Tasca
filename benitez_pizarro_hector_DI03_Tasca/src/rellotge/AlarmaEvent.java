/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rellotge;

import java.util.EventObject;

/**
 *
 * @author Hèctor Benítez
 */
public class AlarmaEvent extends EventObject {
    
    private final int hora;
    private final int minut;
    private final String missatge;
    
    public AlarmaEvent(Object source, int hora, int minut, String missatge) {
        super(source);
        this.hora = hora;
        this.minut = minut;
        this.missatge = missatge;
    }

public int getHora() {
    return hora;
}

public int getMinut() {
    return minut;
}

public String getMissatge() {
    return missatge;
}
}