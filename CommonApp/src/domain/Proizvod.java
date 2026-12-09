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

/**
 *
 * @author anastankovic
 */
public class Proizvod implements GenericEntity, Serializable {
    
    private Long id;
    private String naziv;
    private String opis;
    private double vrednost;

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

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getVrednost() {
        return vrednost;
    }

    public void setVrednost(double vrednost) {
        this.vrednost = vrednost;
    }

    public Proizvod() {
    }

    public Proizvod(Long id, String naziv, String opis, double vrednost) {
        this.id = id;
        this.naziv = naziv;
        this.opis = opis;
        this.vrednost = vrednost;
    }

    @Override
    public String toString() {
        return  naziv;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Proizvod other = (Proizvod) obj;
        return this.id.equals(other.id);
    }

    @Override
    public String getTableName() {
        return "Proizvod";
    }

    @Override
    public String getInsertValues() {
        return "'" + naziv + "', '" + opis + "', " + vrednost;
    }

    @Override
    public String getAttributesForInsert() {
        return "naziv, opis, vrednost";
    }

    @Override
    public void setID(Long id) {
        this.id=id;
    }

    @Override
    public String getWhereCondition() {
        return "id = " + id;
    }

    @Override
    public String getAttributesForUpdate() {
      
         return "naziv = '" + naziv + "', opis = '" + opis + "', vrednost = " + vrednost;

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
            Proizvod p = new Proizvod();
            p.setID(rs.getLong("id"));
            p.setNaziv(rs.getString("naziv"));
            p.setOpis(rs.getString("opis"));
            p.setVrednost(rs.getDouble("vrednost"));
            
            lista.add(p);
        }
        return lista;
    }
    
    
    
}
