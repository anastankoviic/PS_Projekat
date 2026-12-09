/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author anastankovic
 */
public class RadnaSmena implements GenericEntity, Serializable {
    
    private Long id;
    private LocalDate datum;
    private LocalTime pocetakSmene;
    private LocalTime krajSmene;
    private List<SluzbenikRS> radniciUSmeni= new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public LocalTime getPocetakSmene() {
        return pocetakSmene;
    }

    public void setPocetakSmene(LocalTime pocetakSmene) {
        this.pocetakSmene = pocetakSmene;
    }

    public LocalTime getKrajSmene() {
        return krajSmene;
    }

    public void setKrajSmene(LocalTime krajSmene) {
        this.krajSmene = krajSmene;
    }

    public List<SluzbenikRS> getRadniciUSmeni() {
        return radniciUSmeni;
    }

    public void setRadniciUSmeni(List<SluzbenikRS> radniciUSmeni) {
        this.radniciUSmeni = radniciUSmeni;
    }
    
    

    public RadnaSmena() {
    }

    public RadnaSmena(Long id, LocalDate datum, LocalTime pocetakSmene, LocalTime krajSmene) {
        this.id = id;
        this.datum = datum;
        this.pocetakSmene = pocetakSmene;
        this.krajSmene = krajSmene;
    }

    @Override
    public int hashCode() {
        int hash = 3;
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
        final RadnaSmena other = (RadnaSmena) obj;
        
        return this.id.equals(other.id);
    }

    @Override
    public String getTableName() {
        return "RadnaSmena";
    }

    @Override
    public String getInsertValues() {
        return "'" + datum + "', '" + pocetakSmene + "', '" + krajSmene + "'";
    }

    @Override
    public String getAttributesForInsert() {
        return "datum, pocetak, kraj";
    }

    @Override
    public void setID(Long id) {
        this.id = id;
    }

    @Override
    public String getWhereCondition() {
       
        return "id = " + id;
    }

    @Override
    public String getAttributesForUpdate() {
        return "datum='" + datum + "', pocetak='" + pocetakSmene + "', kraj='" + krajSmene + "'";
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
            RadnaSmena r = new RadnaSmena();
            r.setId(rs.getLong("id"));
            r.setDatum(rs.getDate("datum").toLocalDate());
            r.setPocetakSmene(rs.getTime("pocetak").toLocalTime());
            r.setKrajSmene(rs.getTime("kraj").toLocalTime());
            lista.add(r);
        }
        return lista;
    }
    
    
    
    
}
