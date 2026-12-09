/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domain.RadnaSmena;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author anastankovic
 */
public class ModelTabeleRadneSmene extends AbstractTableModel {
    
    List<RadnaSmena>lista;
    String[] kolone = {"datum","pocetak","kraj"};

    public ModelTabeleRadneSmene(List<RadnaSmena> lista) {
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
        
        RadnaSmena smena = lista.get(rowIndex);
        
        switch(columnIndex){
            case 0: 
                return smena.getDatum();
            case 1:
                return smena.getPocetakSmene();
            case 2:
                return smena.getKrajSmene();        
            default:
                return "N/A";
        }
    }

    public List<RadnaSmena> getLista() {
        return lista;
    }
    
    void osveziPodatke(){
        fireTableDataChanged();
    }
    
}
