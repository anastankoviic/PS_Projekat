/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author anastankovic
 */
public class Mesto implements GenericEntity, Serializable{
    
    private Long id;
    private String naziv;
    private String postanskiBroj;
    

    public Mesto() {
    }

    public Mesto(Long id, String naziv, String postanskiBroj) {
        this.id = id;
        this.naziv = naziv;
        this.postanskiBroj = postanskiBroj;
    
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getPostanskiBroj() {
        return postanskiBroj;
    }

    public void setPostanskiBroj(String postanskiBroj) {
        this.postanskiBroj = postanskiBroj;
    }

    

    @Override
    public int hashCode() {
        int hash = 7;
        hash = (int) (89 * hash + this.id);
        hash = 89 * hash + Objects.hashCode(this.naziv);
        hash = 89 * hash + Objects.hashCode(this.postanskiBroj);
        
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Mesto other = (Mesto) obj;
        return this.id == other.id;
    }

    @Override
    public String toString() {
        return naziv;
    }
    
    
    
    
    @Override
    public String getTableName() {
        
        return "Mesto";
    }

    @Override
    public String getInsertValues() {
        
         return "'" + naziv + "', '" + postanskiBroj + "'";
    }

    @Override
    public String getAttributesForInsert() {
        
        return "naziv, postanskiBroj";
    }

    @Override
    public void setID(Long id) {
        
        this.id = id;
    }

    @Override
    public String getWhereCondition() {
        
        if (id != null) {
            return "id = " + id;
        }
        if (postanskiBroj != null && !postanskiBroj.isEmpty()) {
            return "postanskiBroj = '" + postanskiBroj + "'";
        }
        
        return "naziv LIKE '" + naziv + "'";
    }

    @Override
    public String getAttributesForUpdate() {
        
        return "naziv='" + naziv + "', postanskiBroj='" + postanskiBroj + "'";
    }

    @Override
    public String getJoinCondition() {
        
        return "";
    }

    @Override
    public String getWhereConditionForDelete() {
        
        return "id = " + id;
    }

    @Override
    public List<GenericEntity> getResultSet(ResultSet rs) throws SQLException {
        
        List<GenericEntity> lista = new ArrayList<>();
        
        while (rs.next()) {
            Mesto m = new Mesto();
            m.setId(rs.getLong("id")); 
            m.setNaziv(rs.getString("naziv"));
            m.setPostanskiBroj(rs.getString("postanskiBroj")); 
            
            lista.add(m);
        }
        
        return lista;
    }
    
}
