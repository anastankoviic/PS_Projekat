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
public class StavkaPosiljke implements GenericEntity, Serializable {
    
    private int rb;
    private String naziv;
    private String opis;
    private int kolicina;
    private double iznosStavke;
    private double cena;
    private Proizvod proizvod;
    private Posiljka posiljka;

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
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

    

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getIznosStavke() {
        return iznosStavke;
    }

    public void setIznosStavke(double iznosStavke) {
        this.iznosStavke = iznosStavke;
    }

    public Proizvod getProizvod() {
        return proizvod;
    }

    public void setProizvod(Proizvod proizvod) {
        this.proizvod = proizvod;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }
    
    public Posiljka getPosiljka() {
        return posiljka;
    }

    public void setPosiljka(Posiljka posiljka) {
        this.posiljka = posiljka;
    }

    
    
    public StavkaPosiljke() {
    }

    public StavkaPosiljke(int rb, String naziv, String opis, int kolicina, double iznosStavke, double cena, Proizvod proizvod) {
        this.rb = rb;
        this.naziv = naziv;
        this.opis = opis;
        
        this.kolicina = kolicina;
        this.iznosStavke = iznosStavke;
        this.cena = cena;
        this.proizvod = proizvod;
    }

  

    @Override
    public int hashCode() {
        int hash = 5;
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
        final StavkaPosiljke other = (StavkaPosiljke) obj;
        return this.rb == other.rb;
    }

    @Override
    public String toString() {
        return "StavkaPosiljke{" + "naziv=" + naziv + '}';
    }

    
    
    @Override
    public String getTableName() {
        return "StavkaPosiljke";
    }

    @Override
    public String getInsertValues() {
        
        Long idPosiljka = (posiljka != null) ? posiljka.getId() : null;
        Long idProizvod = (proizvod != null) ? proizvod.getId() : null;
        
         return rb + ", " + idPosiljka + ", '" + naziv + "', '" + opis + "', " 
            + kolicina + ", " + iznosStavke + ", " + cena + ", " + idProizvod;
    }

    @Override
    public String getAttributesForInsert() {
        
        return "rb, idPosiljka, naziv, opis, kolicina, iznosStavke, cena, idProizvod";
    }

    @Override
    public void setID(Long id) {
        this.rb = id.intValue();
    }

    @Override
    public String getWhereCondition() {
        Long idPosiljka = (posiljka != null) ? posiljka.getId() : null;
        return "idPosiljka = " + idPosiljka + " AND rb = " + rb;
    }

    @Override
    public String getAttributesForUpdate() {
        Long idProizvod = (proizvod != null) ? proizvod.getId() : null;
        
        return "naziv='" + naziv + "', opis='" + opis + 
                "', kolicina=" + kolicina + ", iznosStavke=" + iznosStavke 
                + ", cena=" + cena + ", idProizvod=" + idProizvod;
    }

    @Override
    public String getJoinCondition() {
        return " sp JOIN Proizvod pr ON sp.idProizvod = pr.id";
    }

    @Override
    public String getWhereConditionForDelete() {
        Long idPosiljka = (posiljka != null) ? posiljka.getId() : null;
        return "idPosiljka = " + idPosiljka + " AND rb = " + rb;
    }

    @Override
    public List<GenericEntity> getResultSet(ResultSet rs) throws SQLException {
        
        List<GenericEntity> lista = new ArrayList<>();
        
        while (rs.next()) {
            StavkaPosiljke sp = new StavkaPosiljke();
            sp.setRb(rs.getInt("rb"));
            sp.setNaziv(rs.getString("naziv"));
            sp.setOpis(rs.getString("opis"));
            
            sp.setKolicina(rs.getInt("kolicina"));
            sp.setIznosStavke(rs.getDouble("iznosStavke"));
            sp.setCena(rs.getDouble("cena"));

            
            if (rs.getObject("idProizvod") != null) {
                Proizvod pr = new Proizvod();
                pr.setId(rs.getLong("idProizvod")); 
                sp.setProizvod(pr);
            }

            lista.add(sp);
        }
        return lista;
    }

    
    
    
    
}
