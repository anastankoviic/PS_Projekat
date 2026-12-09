/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.posiljka;

import domain.GenericEntity;
import domain.StavkaPosiljke;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class UcitajStavkeSO extends AbstractSO {
    
    private List<StavkaPosiljke> stavke;

    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        Long idPosiljke = (Long) param;
        
        if (idPosiljke == null) {
            throw new Exception("ID pošiljke nije prosleđen!");
        }
        
        String query = "idPosiljka = " + idPosiljke; 
        
        List<GenericEntity> rezultat = dbbr.getByQuery(new StavkaPosiljke(), query);

        this.stavke = new ArrayList<>();
            
        for (GenericEntity ge : rezultat) {
            
          this.stavke.add((StavkaPosiljke) ge);
        }
    }

    public List<StavkaPosiljke> getStavke() {
        return stavke;
    }
    
    
    
}
