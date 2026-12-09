/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.sluzbenik;

import domain.PostanskiSluzbenik;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class KreirajSluzbenikaSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        
        if (!(param instanceof PostanskiSluzbenik)) {
            throw new Exception("Sistem nije prepoznao sluzbenika.");
        }
        
        PostanskiSluzbenik ps = (PostanskiSluzbenik) param;
        

        if (ps.getIme() == null || ps.getIme().trim().isEmpty()) {
            throw new Exception("Ime sluzbenika je obavezno polje.");
        }
        if (ps.getPrezime() == null || ps.getPrezime().trim().isEmpty()) {
            throw new Exception("Prezime sluzbenika je obavezno polje.");
        }
        if (ps.getUsername()== null || ps.getUsername().trim().isEmpty()) {
            throw new Exception("Username sluzbenika je obavezno polje.");
        }
       
        
        if (ps.getPassword()== null || ps.getPassword().trim().isEmpty()) {
            throw new Exception("Password sluzbenika je obavezno polje.");
        }
        
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        PostanskiSluzbenik ps = (PostanskiSluzbenik) param;
       
        dbbr.add(ps);
    }
    
}
