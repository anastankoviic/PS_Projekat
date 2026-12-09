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
public class PostanskiSluzbenik implements GenericEntity, Serializable {
    
    private Long id;
    private String ime;
    private String prezime;
    private String username;
    private String password;
    private List<SluzbenikRS> listaSmena= new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setName(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<SluzbenikRS> getListaSmena() {
        return listaSmena;
    }

    public void setListaSmena(List<SluzbenikRS> listaSmena
    ) {
        this.listaSmena = listaSmena;
    }
    
    

    public PostanskiSluzbenik() {
    }

    public PostanskiSluzbenik(Long id, String ime, String prezime, String username, String password) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.username = username;
        this.password = password;
    }

    @Override
    public String toString() {
        return "PostanskiSluzbenik{" + "id=" + id + ", ime=" + ime + ", prezime=" + prezime + ", username=" + username + ", password=" + password + '}';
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
        final PostanskiSluzbenik other = (PostanskiSluzbenik) obj;
        if (this.id != other.id) {
            return false;
        }
        if (!Objects.equals(this.username, other.username)) {
            return false;
        }
        return Objects.equals(this.password, other.password);
    }

    @Override
    public String getTableName() {
        
        return "PostanskiSluzbenik";
    }

    @Override
    public String getInsertValues() {
        
        return "'" + ime + "', '" + prezime + "', '" + username + "', '" + password + "'";
    }

    @Override
    public String getAttributesForInsert() {
        
        return "ime, prezime, username, password";
    }

    @Override
    public void setID(Long id) {
        
        this.id = id;
    }

    @Override
    public String getWhereCondition() {
        
        return "username = '" + username + "' AND password = '" + password + "'";
    }

    @Override
    public String getAttributesForUpdate() {
        
        return "ime='" + ime + "', prezime='" + prezime + "', username='" + username + "', password='" + password + "'";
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
            PostanskiSluzbenik ps = new PostanskiSluzbenik();
            ps.setId(rs.getLong("id")); 
            ps.setName(rs.getString("ime"));
            ps.setPrezime(rs.getString("prezime"));
            ps.setUsername(rs.getString("username"));
            ps.setPassword(rs.getString("password"));
            
            lista.add(ps);
        }
        
        return lista;
    }
    
    
    
}
