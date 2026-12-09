/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.rs;

import domain.RadnaSmena;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class KreirajRadnuSmenuSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        
        if (!(param instanceof RadnaSmena)) {
            throw new Exception("Sistem nije prepoznao radnu smenu.");
        }
        
        RadnaSmena rs = (RadnaSmena) param;
        

        if (rs.getDatum() == null) {
            throw new Exception("Datum radne smene je obavezno polje.");
        }
        if (rs.getPocetakSmene()== null) {
            throw new Exception("Pocetak radne smene je obavezno polje.");
        }
        if (rs.getKrajSmene()== null) {
            throw new Exception("Kraj radne smene je obavezno polje.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        RadnaSmena rs = (RadnaSmena) param;
       
        dbbr.add(rs);
    }
    
}
