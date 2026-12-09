/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.klijent;

import domain.GenericEntity;
import domain.Klijent;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class NadjiKlijentaSO extends AbstractSO{
    
    private Klijent nadjeniKlijent;

    @Override
    protected void precondition(Object param) throws Exception {
        if (!(param instanceof Klijent)) {
            throw new Exception("Sistem nije prepoznao objekat klijenta.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Klijent k = (Klijent) param;
        
        
        String query = "Klijent.telefon LIKE '" + k.getBrTelefona() + "'";
        
        System.out.println("--- DIBAG PRETRAGE ---");
        System.out.println("Uneti telefon: [" + k.getBrTelefona() + "]");
        System.out.println("Konačni upit: SELECT * FROM klijent WHERE " + query);
        
        List<GenericEntity> lista = dbbr.getByQuery(k, query);

        if (!lista.isEmpty()) {
            nadjeniKlijent = (Klijent) lista.get(0);
        } else {
            nadjeniKlijent = null;
        }
    }

    public Klijent getNadjeniKlijent() {
        
        return nadjeniKlijent;
    }
    
}
