/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.posiljka;

import domain.GenericEntity;
import domain.Posiljka;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class UcitajPosiljkuSO extends AbstractSO {
    
    List<Posiljka> posiljke;

    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        String query = "1=1"; 
        
        List<GenericEntity> rezultat = dbbr.getByQuery(new Posiljka(), query);

        this.posiljke = new ArrayList<>();
            
        for (GenericEntity ge : rezultat) {
            
          this.posiljke.add((Posiljka) ge);
        }
    }

    public List<Posiljka> getPosiljke() {
        return posiljke;
    }
    
}
