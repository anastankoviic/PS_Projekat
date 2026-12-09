/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.posiljka;

import domain.Posiljka;
import domain.StavkaPosiljke;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class KreirajPosiljkuSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (!(param instanceof Posiljka)) {
            throw new Exception("Sistem nije prepoznao klijenta.");
        }
        
        Posiljka p = (Posiljka) param;
        

        if (p.getAdresaIsporuke()== null || p.getAdresaIsporuke().trim().isEmpty()) {
            throw new Exception("Adresa posiljke je obavezno polje.");
        }
        
        if (p.getDatumKreiranja()== null) {
            throw new Exception("Datum kreiranja posiljke je obavezno polje.");
        }
        
        if (p.getKategorija() == null) {
            throw new Exception("Kategorija posiljke je obavezno polje.");
        }
        
        if (p.getKlijent()== null) {
            throw new Exception("Klijent je obavezno polje.");
        }
        
        if (p.getMestoIsporuke()== null || p.getMestoIsporuke().trim().isEmpty()) {
            throw new Exception("Mesto isporuke posiljke je obavezno polje.");
        }
        
        if (p.getStavke()== null) {
            throw new Exception("Stavke posiljke je obavezno polje.");
        } 
        
        if (p.getTezina() == -1) {
            throw new Exception("Tezina posiljke je obavezno polje.");
        }
        
        if (p.getImePrimaoca() == null || p.getImePrimaoca().trim().isEmpty()) {
            throw new Exception("Ime primaoca je obavezno polje.");
        }
        
        if (p.getPrezimePrimaoca() == null || p.getPrezimePrimaoca().trim().isEmpty()) {
            throw new Exception("Prezime primaoca je obavezno polje.");
        }
    
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        Posiljka p = (Posiljka) param;
        
        dbbr.add(p);
        
        for (StavkaPosiljke sp : p.getStavke()) {
            
            sp.setPosiljka(p);
            dbbr.add(sp);
        }
       
        
    }
    
}
