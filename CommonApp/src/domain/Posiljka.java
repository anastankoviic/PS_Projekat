/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.sql.Timestamp;
import java.time.LocalDate;

/**
 *
 * @author anastankovic
 */
public class Posiljka implements GenericEntity, Serializable {
    
    private Long id;
    private LocalDate datumKreiranja;
    private String adresaIsporuke;
    private String mestoIsporuke;
    private double tezina;
    private Kategorija kategorija;
    private StatusPosiljke status;
    private double ukupanIznos;
    private List<StavkaPosiljke> stavke = new ArrayList<>();
    private PostanskiSluzbenik sluzbenik;
    private Klijent klijent;
    private int pbIsporuke;
    private String imePrimaoca;
    private String prezimePrimaoca;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDatumKreiranja() {
        return datumKreiranja;
    }

    public void setDatumKreiranja(LocalDate datumKreiranja) {
        this.datumKreiranja = datumKreiranja;
    }

    public double getTezina() {
        return tezina;
    }

    public void setTezina(double tezina) {
        this.tezina = tezina;
    }

    public Kategorija getKategorija() {
        return kategorija;
    }

    public void setKategorija(Kategorija kategorija) {
        this.kategorija = kategorija;
    }

    public StatusPosiljke getStatus() {
        return status;
    }

    public void setStatus(StatusPosiljke status) {
        this.status = status;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public List<StavkaPosiljke> getStavke() {
        return stavke;
    }

    public void setItems(List<StavkaPosiljke> stavke) {
        this.stavke = stavke;
    }

    public PostanskiSluzbenik getSluzbenik() {
        return sluzbenik;
    }

    public void setSluzbenik(PostanskiSluzbenik sluzbenik) {
        this.sluzbenik = sluzbenik;
    }

    public String getMestoIsporuke() {
        return mestoIsporuke;
    }

    public void setMestoIsporuke(String mestoIsporuke) {
        this.mestoIsporuke = mestoIsporuke;
    }

    public String getAdresaIsporuke() {
        return adresaIsporuke;
    }
    
    public void setAdresaIsporuke(String adresaIsporuke){
        this.adresaIsporuke=adresaIsporuke;
    }

    public int getPbIsporuke() {
        return pbIsporuke;
    }

    public void setPbIsporuke(int pbIsporuke) {
        this.pbIsporuke = pbIsporuke;
    }

    public String getImePrimaoca() {
        return imePrimaoca;
    }

    public void setImePrimaoca(String imePrimaoca) {
        this.imePrimaoca = imePrimaoca;
    }

    public String getPrezimePrimaoca() {
        return prezimePrimaoca;
    }

    public void setPrezimePrimaoca(String prezimePrimaoca) {
        this.prezimePrimaoca = prezimePrimaoca;
    }
    
    
    
    

    public Posiljka() {
    }

    public Posiljka(Long id, LocalDate datumKreiranja, String adresaIsporuke, String mestoIsporuke, double tezina, Kategorija kategorija, StatusPosiljke status, double ukupanIznos, PostanskiSluzbenik sluzbenik, Klijent klijent, int pbIsporuke, String imePrimaoca, String prezimePrimaoca) {
        this.id = id;
        this.datumKreiranja = datumKreiranja;
        this.adresaIsporuke = adresaIsporuke;
        this.mestoIsporuke = mestoIsporuke;
        this.tezina = tezina;
        this.kategorija = kategorija;
        this.status = status;
        this.ukupanIznos = ukupanIznos;
        this.sluzbenik = sluzbenik;
        this.klijent = klijent;
        this.pbIsporuke = pbIsporuke;
        this.imePrimaoca = imePrimaoca;
        this.prezimePrimaoca = prezimePrimaoca;
    }

    
    

  
    public Klijent getKlijent() {
        return klijent;
    }

    public void setKlijent(Klijent klijent) {
        this.klijent = klijent;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + Objects.hashCode(this.id);
        hash = 67 * hash + Objects.hashCode(this.datumKreiranja);
        hash = 67 * hash + Objects.hashCode(this.adresaIsporuke);
        hash = 67 * hash + Objects.hashCode(this.mestoIsporuke);
        hash = 67 * hash + (int) (Double.doubleToLongBits(this.tezina) ^ (Double.doubleToLongBits(this.tezina) >>> 32));
        hash = 67 * hash + Objects.hashCode(this.kategorija);
        hash = 67 * hash + Objects.hashCode(this.status);
        hash = 67 * hash + (int) (Double.doubleToLongBits(this.ukupanIznos) ^ (Double.doubleToLongBits(this.ukupanIznos) >>> 32));
        hash = 67 * hash + Objects.hashCode(this.stavke);
        hash = 67 * hash + Objects.hashCode(this.sluzbenik);
        hash = 67 * hash + Objects.hashCode(this.klijent);
        hash = 67 * hash + this.pbIsporuke;
        hash = 67 * hash + Objects.hashCode(this.imePrimaoca);
        hash = 67 * hash + Objects.hashCode(this.prezimePrimaoca);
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
        final Posiljka other = (Posiljka) obj;
        if (Double.doubleToLongBits(this.tezina) != Double.doubleToLongBits(other.tezina)) {
            return false;
        }
        if (Double.doubleToLongBits(this.ukupanIznos) != Double.doubleToLongBits(other.ukupanIznos)) {
            return false;
        }
        if (this.pbIsporuke != other.pbIsporuke) {
            return false;
        }
        if (!Objects.equals(this.adresaIsporuke, other.adresaIsporuke)) {
            return false;
        }
        if (!Objects.equals(this.mestoIsporuke, other.mestoIsporuke)) {
            return false;
        }
        if (!Objects.equals(this.imePrimaoca, other.imePrimaoca)) {
            return false;
        }
        if (!Objects.equals(this.prezimePrimaoca, other.prezimePrimaoca)) {
            return false;
        }
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        if (!Objects.equals(this.datumKreiranja, other.datumKreiranja)) {
            return false;
        }
        if (this.kategorija != other.kategorija) {
            return false;
        }
        if (this.status != other.status) {
            return false;
        }
        if (!Objects.equals(this.stavke, other.stavke)) {
            return false;
        }
        if (!Objects.equals(this.sluzbenik, other.sluzbenik)) {
            return false;
        }
        return Objects.equals(this.klijent, other.klijent);
    }

    @Override
    public String toString() {
        return "Posiljka{" + "id=" + id + ", datumKreiranja=" + datumKreiranja + ", adresaIsporuke=" + adresaIsporuke + ", mestoIsporuke=" + mestoIsporuke + ", tezina=" + tezina + ", kategorija=" + kategorija + ", status=" + status + ", ukupanIznos=" + ukupanIznos + ", stavke=" + stavke + ", sluzbenik=" + sluzbenik + ", klijent=" + klijent + ", pbIsporuke=" + pbIsporuke + ", imePrimaoca=" + imePrimaoca + ", prezimePrimaoca=" + prezimePrimaoca + '}';
    }

    

    
    

    @Override
    public String getTableName() {
        return "Posiljka";
    }

    @Override
    public String getInsertValues() {
        
        String datumStr = (datumKreiranja != null) ? "'" + java.sql.Date.valueOf(datumKreiranja) + "'" : "NULL";
        String mesto = (mestoIsporuke != null) ? "'" + mestoIsporuke + "'" : "NULL";
        Long idSluzbenik = (sluzbenik != null) ? sluzbenik.getId() : null;
        Long idKlijent = (klijent != null) ? klijent.getId() : null; 

        return datumStr + ", '" + adresaIsporuke + "', " + mesto + ", " + pbIsporuke + ", " + tezina + ", '" 
            + kategorija + "', '" + status + "', " + ukupanIznos + ", '" + imePrimaoca + "', '" + prezimePrimaoca 
            + "', " + idSluzbenik + ", " + idKlijent;
    }

    @Override
    public String getAttributesForInsert() {
        
      return "datumKreiranja, adresaIsporuke, mestoIsporuke, pbIsporuke, tezina, kategorija, status, ukupanIznos, imePrimaoca, prezimePrimaoca, idSluzbenik, idKlijent";
    }

    @Override
    public void setID(Long id) {
        this.id = id;
    }

    @Override
    public String getWhereCondition() {
        
         return "Posiljka.id = " + id;
    }

    @Override
    public String getAttributesForUpdate() {
        
        String mesto = (mestoIsporuke != null) ? "'" + mestoIsporuke + "'" : "NULL";
    
        return "adresaIsporuke='" + adresaIsporuke + "', mestoIsporuke=" + mesto 
            + ", pbIsporuke=" + pbIsporuke + ", tezina=" + tezina 
            + ", kategorija='" + kategorija + "', status='" + status + "', ukupanIznos=" + ukupanIznos
            + ", imePrimaoca='" + imePrimaoca + "', prezimePrimaoca='" + prezimePrimaoca + "'";
           
    }

    @Override
    public String getJoinCondition() {
        
        return "p JOIN PostanskiSluzbenik ps ON p.idSluzbenik = ps.id "
             + " JOIN Klijent k ON p.idKlijent = k.id";
    }

    @Override
    public String getWhereConditionForDelete() {
        
         return "id = " + id;
    }

    @Override
    public List<GenericEntity> getResultSet(ResultSet rs) throws SQLException {
        
        List<GenericEntity> lista = new ArrayList<>();
        
        while (rs.next()) {
            Posiljka p = new Posiljka();
            p.setId(rs.getLong("p.id"));
            
           
            Date ts = rs.getDate("p.datumKreiranja");
            if (ts != null) {
                p.setDatumKreiranja(ts.toLocalDate());
            }
            
            p.setAdresaIsporuke(rs.getString("p.adresaIsporuke"));
            p.setTezina(rs.getDouble("p.tezina"));
            p.setUkupanIznos(rs.getDouble("p.ukupanIznos"));
            p.setMestoIsporuke(rs.getString("p.mestoIsporuke"));
            p.setPbIsporuke(rs.getInt("p.pbIsporuke"));
            p.setImePrimaoca(rs.getString("p.imePrimaoca"));
            p.setPrezimePrimaoca(rs.getString("p.prezimePrimaoca"));
            
            
            String katStr = rs.getString("p.kategorija");
            if (katStr != null) {
                p.setKategorija(Kategorija.valueOf(katStr));
            }
            
            String statStr = rs.getString("p.status");
            if (statStr != null) {
                p.setStatus(StatusPosiljke.valueOf(statStr));
            }

            PostanskiSluzbenik ps = new PostanskiSluzbenik();
            ps.setId(rs.getLong("ps.id"));
            ps.setName(rs.getString("ps.ime"));
            ps.setPrezime(rs.getString("ps.prezime"));
            p.setSluzbenik(ps);

            
            Klijent k = new Klijent();
            k.setId(rs.getLong("k.id")); 
            k.setIme(rs.getString("k.ime"));
            k.setPrezime(rs.getString("k.prezime"));
            p.setKlijent(k);

            lista.add(p);
        }
        
        return lista;
    }

    

   
    
    
    
    
    
}
