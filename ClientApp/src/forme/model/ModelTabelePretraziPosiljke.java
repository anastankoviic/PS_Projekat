/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domain.Posiljka;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author anastankovic
 */
public class ModelTabelePretraziPosiljke extends AbstractTableModel {
    
    List<Posiljka>lista;
    String[] kolone = {"id","datum kreiranja","status","adresa","mesto","prima","salje","sluzbenik"};

    public ModelTabelePretraziPosiljke(List<Posiljka> lista) {
        this.lista = lista;
    }
    
    

    @Override
    public int getRowCount() {
         return lista.size();
    }

    @Override
    public int getColumnCount() {
         return kolone.length;
    }
    
    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        
         Posiljka k = lista.get(rowIndex);
        
        switch(columnIndex){
            case 0: 
                return k.getId();
            case 1:
                return k.getDatumKreiranja();
            case 2:
                return k.getStatus();    
            case 3:
                return k.getAdresaIsporuke();
            case 4:
                return k.getMestoIsporuke();
            case 5:
                return k.getImePrimaoca()+" "+k.getPrezimePrimaoca();
            case 6:
                return k.getKlijent().getIme()+" "+k.getKlijent().getPrezime();
            case 7:
                return k.getSluzbenik().getIme()+" "+k.getSluzbenik().getPrezime();
            default:
                return "N/A";
        }
    }

    public List<Posiljka> getLista() {
        return lista;
    }
    
    void osveziPodatke(){
        fireTableDataChanged();
    }

    public Posiljka getPosiljkaAt(int izabraniRed) {
         return lista.get(izabraniRed);
    }
    
    
}
