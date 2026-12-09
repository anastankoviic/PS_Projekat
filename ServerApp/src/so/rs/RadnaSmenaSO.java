/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.rs;

import domain.GenericEntity;
import domain.RadnaSmena;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class RadnaSmenaSO extends AbstractSO {
    
    private List<RadnaSmena> smene;

    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        String query = "1=1"; 
        
        List<GenericEntity> rezultat = dbbr.getByQuery(new RadnaSmena(), query);

        this.smene = new ArrayList<>();
            
        for (GenericEntity ge : rezultat) {
            
          this.smene.add((RadnaSmena) ge);
        }
    }

    public List<RadnaSmena> getSmene() {
        return smene;
    }
    
    
    
}
