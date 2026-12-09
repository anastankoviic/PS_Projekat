/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.proizvodi;

import domain.GenericEntity;
import domain.Proizvod;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class UcitajProizvodeSO extends AbstractSO {
    
    List<Proizvod> proizvodi;

    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        String query = "1=1"; 
        
        List<GenericEntity> rezultat = dbbr.getByQuery(new Proizvod(), query);

        this.proizvodi = new ArrayList<>();
            
        for (GenericEntity ge : rezultat) {
            
          this.proizvodi.add((Proizvod) ge);
        }
    }

    public List<Proizvod> getProizvodi() {
        return proizvodi;
    }
    
}
