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
public class Klijent implements GenericEntity, Serializable {
    
    private Long id;
    private String ime;
    private String prezime;
    private String adresa;
    private Mesto mesto;
    private String email;
    private String brTelefona;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBrTelefona() {
        return brTelefona;
    }

    public void setBrTelefona(String brTelefona) {
        this.brTelefona = brTelefona;
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }
    
    

    public Klijent() {
    }

    public Klijent(Long id, String ime, String prezime, String adresa, String email, String brTelefona, Mesto mesto) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.adresa = adresa;
        this.email = email;
        this.brTelefona = brTelefona;
        this.mesto=mesto;
    }

    @Override
    public String toString() {
        return "Klijent{" + "id=" + id + ", ime=" + ime + ", prezime=" + prezime + ", adresa=" + adresa + ", mesto=" + mesto + ", email=" + email + ", brTelefona=" + brTelefona + '}';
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
        final Klijent other = (Klijent) obj;
        if (!Objects.equals(this.id, other.id)) {
        return false;
        }
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        if (!Objects.equals(this.prezime, other.prezime)) {
            return false;
        }
        if (!Objects.equals(this.adresa, other.adresa)) {
            return false;
        }
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        if (!Objects.equals(this.mesto, other.mesto)) {
            return false;
        }
        return Objects.equals(this.brTelefona, other.brTelefona);
    }

    @Override
    public String getTableName() {
        
        return "Klijent";
    }

    @Override
    public String getInsertValues() {
        
      Long idMesta = (mesto != null) ? mesto.getId() : null;
      
      return "'" + ime + "', '" + prezime + "', '" + adresa + "', '" + email + "', '" + brTelefona + "', " + idMesta;

    }

    @Override
    public String getAttributesForInsert() {
        
        return "ime, prezime, adresa, email, telefon, idMesto";
    }

    @Override
    public void setID(Long id) {
        
        this.id = id;
    }

    @Override
    public String getWhereCondition() {
        return "Klijent.telefon LIKE '" + brTelefona + "'";
    }

    @Override
    public String getAttributesForUpdate() {
        return "ime='" + ime + "', prezime='" + prezime + "', adresa='" + adresa + "', email='" + email + "', telefon='" + brTelefona + "', idMesto=" + mesto.getId();
    }

    @Override
    public String getJoinCondition() {
        return " JOIN Mesto m ON Klijent.idMesto = m.id"; 
    }

    @Override
    public String getWhereConditionForDelete() {
        
        return "id = " + id;
    }

    @Override
    public List<GenericEntity> getResultSet(ResultSet rs) throws SQLException {
        
        List<GenericEntity> lista = new ArrayList<>();
    
        while (rs.next()) {
            Klijent k = new Klijent();
            k.setId(rs.getLong("Klijent.id")); 
            k.setIme(rs.getString("ime"));
            k.setPrezime(rs.getString("prezime"));
            k.setAdresa(rs.getString("adresa"));
            k.setEmail(rs.getString("email"));
            k.setBrTelefona(rs.getString("telefon"));

            Mesto m = new Mesto();
            m.setId(rs.getLong("id")); 
            m.setNaziv(rs.getString("naziv"));            
            m.setPostanskiBroj(rs.getString("postanskiBroj"));

            k.setMesto(m);
            lista.add(k);
        }

        return lista;
    }

    
    
    
}
