/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.sluzbenik;

import domain.GenericEntity;
import domain.PostanskiSluzbenik;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author anastankovic
 */
public class NadjiSluzbenikaSO extends AbstractSO {
    
    private PostanskiSluzbenik nadjeniSluzbenik;

    @Override
    protected void precondition(Object param) throws Exception {
        if (!(param instanceof PostanskiSluzbenik)) {
            throw new Exception("Sistem nije prepoznao objekat sluzbenika.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        PostanskiSluzbenik ps = (PostanskiSluzbenik) param;
        
        
        String query = "PostanskiSluzbenik.username LIKE '" + ps.getUsername() + "'";
       
        
        List<GenericEntity> lista = dbbr.getByQuery(ps, query);

        if (!lista.isEmpty()) {
            nadjeniSluzbenik = (PostanskiSluzbenik) lista.get(0);
        } else {
            nadjeniSluzbenik = null;
        }
    }

    public PostanskiSluzbenik getNadjeniSluzbenik() {
        return nadjeniSluzbenik;
    }
    
    
    
    
}
