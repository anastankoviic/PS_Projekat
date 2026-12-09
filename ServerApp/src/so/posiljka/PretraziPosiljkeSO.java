/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.posiljka;

import domain.GenericEntity;
import domain.Posiljka;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class PretraziPosiljkeSO extends AbstractSO {
    
    private List<Posiljka> posiljke;

    @Override
    protected void precondition(Object param) throws Exception {
        
        if (!(param instanceof Map)) {
            throw new Exception("Sistem nije prepoznao objekat posiljke.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        
        Map<String, Object> kriterijumi = (Map<String, Object>) param;
        
        Long idSluzbenik = (Long) kriterijumi.get("idSluzbenik");
        Long idKlijent = (Long) kriterijumi.get("idKlijent");
        
        List<String> uslovi = new ArrayList<>();
        
        if (idSluzbenik != null) {
            uslovi.add("idSluzbenik = " + idSluzbenik);
        }
        if (idKlijent != null) {
            uslovi.add("idKlijent = " + idKlijent);
        }
        
        String query = uslovi.isEmpty() ? "1=1" : String.join(" AND ", uslovi);
        
        System.out.println("--- DEBUG PRETRAGE POSILJKI ---");
        System.out.println("Konacan uslov: " + query);
        
        Posiljka p = new Posiljka();
        List<GenericEntity> lista = dbbr.getByQuery(p, query);
        
        posiljke = new ArrayList<>();
        
        for (GenericEntity ge : lista) {
            posiljke.add((Posiljka) ge);
        }
    }

    public List<Posiljka> getPosiljke() {
        return posiljke;
    }
    
    
    
}
