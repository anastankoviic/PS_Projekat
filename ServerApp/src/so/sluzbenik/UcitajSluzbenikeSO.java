package so.sluzbenik;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import domain.GenericEntity;
import domain.PostanskiSluzbenik;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class UcitajSluzbenikeSO extends AbstractSO {
    
    private List<PostanskiSluzbenik> sluzbenici;

    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        String query = "1=1"; // vraća sve redove
        
        List<GenericEntity> rezultat = dbbr.getByQuery(new PostanskiSluzbenik(), query);

        this.sluzbenici = new ArrayList<>();
            
        for (GenericEntity ge : rezultat) {
            
          this.sluzbenici.add((PostanskiSluzbenik) ge);
        }
    }

    public List<PostanskiSluzbenik> getSluzbenici() {
        return sluzbenici;
    }
    
    
    
}
