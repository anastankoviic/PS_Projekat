/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.klijent;

import domain.Klijent;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class IzmeniKlijentaSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        
        if (!(param instanceof Klijent)) {
            throw new Exception("Sistem nije prepoznao objekat klijenta.");
        }

        Klijent klijent = (Klijent) param;

       
        if (klijent.getId() == null || klijent.getId() <= 0) {
            throw new Exception("ID je obavezan!");
        }

        if (klijent.getIme() == null || klijent.getIme().trim().isEmpty()){
           throw new Exception("Ime klijenta je obavezno polje.");
        }
        
        if (klijent.getPrezime() == null || klijent.getPrezime().trim().isEmpty()){
            throw new Exception("Prezime klijenta je obavezno polje.");
        }
        
        if (klijent.getBrTelefona() == null || klijent.getBrTelefona().trim().isEmpty()){
            throw new Exception("Telefon klijenta je obavezno polje.");
        }
        
        if (klijent.getAdresa() == null || klijent.getAdresa().trim().isEmpty()){
            throw new Exception("Adresa klijenta je obavezno polje.");
        }
        
        if (klijent.getMesto() == null) {
            throw new Exception("Mesto je obavezno polje.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        Klijent klijent = (Klijent) param;
        
        dbbr.edit(klijent);
    }
    
}
