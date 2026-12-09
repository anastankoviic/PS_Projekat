/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domain.Klijent;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author anastankovic
 */
public class ModelTabelePrikazKlijenata extends AbstractTableModel{
    
    List<Klijent>lista;
    String[] kolone = {"ime","prezime","adresa","mesto","telefon","email"};

    public ModelTabelePrikazKlijenata(List<Klijent> lista) {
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
        
         Klijent k = lista.get(rowIndex);
        
        switch(columnIndex){
            case 0: 
                return k.getIme();
            case 1:
                return k.getPrezime();
            case 2:
                return k.getAdresa();
            case 3:
                return k.getMesto().getNaziv();
            case 4:
                return k.getBrTelefona();    
            case 5:
                return k.getEmail();
            default:
                return "N/A";
        }
    }

    public List<Klijent> getLista() {
        return lista;
    }
    
    void osveziPodatke(){
        fireTableDataChanged();
    }

    public Klijent getKlijentAt(int red) {
        return lista.get(red);
    }
    
}
