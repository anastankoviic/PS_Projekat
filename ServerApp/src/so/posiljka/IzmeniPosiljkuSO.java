/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.posiljka;

import domain.GenericEntity;
import domain.Posiljka;
import domain.StavkaPosiljke;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class IzmeniPosiljkuSO extends AbstractSO {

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
        
        Posiljka posiljka = (Posiljka) param;
        
        List<StavkaPosiljke> listaStavki = posiljka.getStavke();

        
        dbbr.edit(posiljka);

       
        String uslov = "sp.idPosiljka = " + posiljka.getId();
        
        List<GenericEntity> rezultat = dbbr.getByQuery(new StavkaPosiljke(), uslov);

        List<StavkaPosiljke> stavkeUBazi = new ArrayList<>();
        
        for (GenericEntity ge : rezultat) {
            
            stavkeUBazi.add((StavkaPosiljke) ge);
        }
        
        //ako je korisnik obrisao podatke iz tabele na formi
        List<StavkaPosiljke> stavkeZaBrisanje = new ArrayList<>();
        
        for (StavkaPosiljke stavkaUBazi : stavkeUBazi) {
            
            boolean postoji = false;
            
            for (StavkaPosiljke trenutna : listaStavki) {
                
                if (stavkaUBazi.getRb() == trenutna.getRb()) { //da li postoji stavka u bazi koje je jednaka selektovanim stavkama posiljke
                    
                    postoji = true;
                    break;
                }
            }
            
            if (!postoji) {
                stavkeZaBrisanje.add(stavkaUBazi);
            }
        }
        
        for (StavkaPosiljke s : stavkeZaBrisanje) {
            s.setPosiljka(posiljka);
            dbbr.delete(s);
        }

        //dodaje novu stavku u bazu, povecava rb jer nije auto increment
        int maxRb = 0;
        
        for (StavkaPosiljke s : stavkeUBazi) {
            
            if (s.getRb() > maxRb) {
                
                maxRb = s.getRb();
            }
        }

        for (StavkaPosiljke s : listaStavki) {
            
            s.setPosiljka(posiljka);
            
            if (s.getRb() <= 0) { //kada se tek doda stavka rb=0
                
                maxRb++;
                
                s.setRb(maxRb);
                
                dbbr.add(s);
                
            } else {
                dbbr.edit(s);
            }
        }

        
        double ukupanIznos = 0;
        
        for (StavkaPosiljke s : listaStavki) {
            
            ukupanIznos += s.getIznosStavke();
        }
        
        posiljka.setUkupanIznos(ukupanIznos);
        dbbr.edit(posiljka);
    }
}


    
    

