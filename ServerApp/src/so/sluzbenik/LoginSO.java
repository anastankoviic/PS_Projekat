/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.sluzbenik;

import domain.GenericEntity;
import domain.PostanskiSluzbenik;
import java.util.List;
import logic.Controller;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class LoginSO extends AbstractSO {
    
    private PostanskiSluzbenik sluzbenik;

    @Override
    protected void precondition(Object param) throws Exception {
        
        if (!(param instanceof PostanskiSluzbenik)) {
            throw new Exception("Sistem nije prepoznao korisnika.");
        }
        
        PostanskiSluzbenik ps = (PostanskiSluzbenik) param;
        
         if (ps.getUsername() == null || ps.getUsername().trim().isEmpty()) {
            throw new Exception("Korisničko ime ne sme biti prazno.");
        }
        if (ps.getPassword() == null || ps.getPassword().trim().isEmpty()) {
            throw new Exception("Lozinka ne sme biti prazna.");
        }
        
        for (PostanskiSluzbenik ulogovan : Controller.getInstance().getUlogovaniSluzbenici()) {
            if (ulogovan.getUsername().equals(ps.getUsername())) {
                throw new Exception("Korisnik " + ps.getUsername() + " je već ulogovan.");
            }
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        PostanskiSluzbenik ps = (PostanskiSluzbenik) param;
        
        
        String upit = "username = '" + ps.getUsername() + "' AND password = '" + ps.getPassword() + "'";
        
        
        List<GenericEntity> rezultat = dbbr.getByQuery(ps, upit);
        
       
        if (rezultat.isEmpty()) {
            throw new Exception("Pogrešno korisnicko ime ili lozinka.");
        }
        
       
        this.sluzbenik = (PostanskiSluzbenik) rezultat.get(0);
    }

    
    public PostanskiSluzbenik getSluzbenik() {
        return sluzbenik;
    }
 }
    

