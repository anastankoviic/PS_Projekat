/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domain.StavkaPosiljke;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author anastankovic
 */
public class ModelTabeleStavkePosiljke extends AbstractTableModel {
    
    List<StavkaPosiljke>lista;
    String[] kolone = {"rb","naziv","cena","kolicina","opis","iznos"};

    public ModelTabeleStavkePosiljke(List<StavkaPosiljke> lista) {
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
        
        StavkaPosiljke stavka = lista.get(rowIndex);
        
        switch(columnIndex){
            case 0: 
                return stavka.getRb();
            case 1:
                return stavka.getNaziv();
            case 2:
                return stavka.getCena(); 
            case 3:
                return stavka.getKolicina();
            case 4:
             return stavka.getOpis();
            case 5:
             return stavka.getIznosStavke(); 
            default:
                return "N/A";
        }
    }

    public List<StavkaPosiljke> getLista() {
        return lista;
    }
    
    void osveziPodatke(){
        fireTableDataChanged();
    }

    public StavkaPosiljke getStavkaAt(int red) {
        return lista.get(red);
    }
    
}
