/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.sluzbenik;

import domain.PostanskiSluzbenik;
import java.util.List;
import logic.Controller;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class LogoutSO extends AbstractSO{
    
  
    @Override
    protected void precondition(Object param) throws Exception {
        
        if (param == null || !(param instanceof PostanskiSluzbenik)) {
            
            throw new Exception("Sistem ne može da odjavi nepostojećeg službenika!");
        }

    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        PostanskiSluzbenik sluzbenik = (PostanskiSluzbenik) param;
        
        Controller.getInstance().getUlogovaniSluzbenici()
            .removeIf(u -> u.getUsername().equals(sluzbenik.getUsername()));
        
     
    }
    
}
