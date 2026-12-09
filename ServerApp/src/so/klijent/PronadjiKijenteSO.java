/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.klijent;

import domain.GenericEntity;
import domain.Klijent;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class PronadjiKijenteSO extends AbstractSO {

    private ArrayList<Klijent> nadjeniKlijenti;

    @Override
    protected void precondition(Object param) throws Exception {
        if (!(param instanceof Klijent)) {
            throw new Exception("Sistem nije prepoznao objekat klijenta.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Klijent k = (Klijent) param;
        
        List<String> uslovi = new ArrayList<>();

        if (k.getBrTelefona() != null && !k.getBrTelefona().isEmpty()) {
            uslovi.add("Klijent.telefon LIKE '%" + k.getBrTelefona() + "%'");
        }

        if (k.getMesto() != null && k.getMesto().getNaziv() != null && !k.getMesto().getNaziv().isEmpty()) {
            uslovi.add("m.naziv LIKE '%" + k.getMesto().getNaziv() + "%'");
        }

        String query = uslovi.isEmpty() ? "1=1" : String.join(" AND ", uslovi);
        
        System.out.println("--- DIBAG PRETRAGE ---");
        System.out.println("Uslov: " + query);
        
        List<GenericEntity> lista = dbbr.getByQuery(k, query);

        
        this.nadjeniKlijenti = new ArrayList<>();
        
        if (!lista.isEmpty()) {
            for (GenericEntity ge : lista) {
                nadjeniKlijenti.add((Klijent) ge);
            }
        } else {
            nadjeniKlijenti = null;
        }
    }

    public ArrayList<Klijent> getNadjeniKlijenti() {
        return nadjeniKlijenti;
    }
    
    
    
}
