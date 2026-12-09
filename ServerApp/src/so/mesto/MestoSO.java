/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.mesto;

import domain.GenericEntity;
import domain.Mesto;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class MestoSO extends AbstractSO
{

     private List<Mesto> mesta;
    
    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        String query = "1=1"; // vraća sve redove
        
        List<GenericEntity> rezultat = dbbr.getByQuery(new Mesto(), query);

        this.mesta = new ArrayList<>();
            
        for (GenericEntity ge : rezultat) {
            
          this.mesta.add((Mesto) ge);
        }
        
     }

    
    public List<Mesto> getMesta() {
        
        return mesta;
    }
    
  }
    

