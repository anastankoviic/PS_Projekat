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
public class ObrisiKlijentaSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        
        if (!(param instanceof Klijent)) {
            throw new Exception("Sistem nije prepoznao klijenta.");
        }
        
        Klijent k = (Klijent) param;
        

        if (k.getIme() == null || k.getIme().trim().isEmpty()) {
            throw new Exception("Ime klijenta je obavezno polje.");
        }
        if (k.getPrezime() == null || k.getPrezime().trim().isEmpty()) {
            throw new Exception("Prezime klijenta je obavezno polje.");
        }
        if (k.getAdresa() == null || k.getAdresa().trim().isEmpty()) {
            throw new Exception("Adresa klijenta je obavezno polje.");
        }
        if (k.getBrTelefona()== null || k.getBrTelefona().trim().isEmpty()) {
            throw new Exception("Broj telefona klijenta je obavezno polje.");
        }
        if (k.getEmail()== null || k.getEmail().trim().isEmpty()) {
            throw new Exception("Email klijenta je obavezno polje.");
        }
        if (k.getMesto()== null) {
            throw new Exception("Mesto klijenta je obavezno polje.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        Klijent klijent = (Klijent) param;

        try {
            dbbr.delete(klijent);
        } catch (java.sql.SQLIntegrityConstraintViolationException ex) {
            throw new Exception("Klijent se ne moze obrisati jer ima povezane posiljke.");
        }

    }
    
}
