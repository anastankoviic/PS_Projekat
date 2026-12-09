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
public class UcitajKlijenteSO extends AbstractSO {
    
    private List<Klijent> klijenti;

    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        String query = "1=1"; // vraća sve redove
        
        List<GenericEntity> rezultat = dbbr.getByQuery(new Klijent(), query);

        this.klijenti = new ArrayList<>();
            
        for (GenericEntity ge : rezultat) {
            
          this.klijenti.add((Klijent) ge);
        }
    }

    public List<Klijent> getKlijenti() {
        return klijenti;
    }
    
    
    
}
