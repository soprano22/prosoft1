/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Prevod;

/**
 *
 * @author Marko
 */
public class ModelTabelePrevod extends AbstractTableModel {

   String[] kolone = {"jezik", "skracenica", "prevod"};
   private List<Prevod> lista = new ArrayList<>();

    public ModelTabelePrevod() {
    }
   
    public ModelTabelePrevod(List<Prevod> lista){
        this.lista=lista;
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
        Prevod p = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return p.getJezik().getNaziv();
            case 1: 
                return p.getJezik().getSkraceni_naziv();
            case 2: 
                return p.getPrevod_reci();
            default: 
                return "";
        }
    }
   
   
}
    
