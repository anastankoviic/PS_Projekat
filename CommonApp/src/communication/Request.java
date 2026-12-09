/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.io.Serializable;

/**
 *
 * @author anastankovic
 */
public class Request implements Serializable {
    
    private Operacija operacija;
    private Object objekat;

    public Request(Operacija operacija, Object objekat) {
        this.operacija = operacija;
        this.objekat = objekat;
    }

    public Request() {
    }

    public Operacija getOperacija() {
        return operacija;
    }

    public void setOperacija(Operacija operacija) {
        this.operacija = operacija;
    }

    public Object getObjekat() {
        return objekat;
    }

    public void setObjekat(Object objekat) {
        this.objekat = objekat;
    }

    @Override
    public String toString() {
        return "Request{" + "operacija=" + operacija + ", objekat=" + objekat + '}';
    }

    

    
}
