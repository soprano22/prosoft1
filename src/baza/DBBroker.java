/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.util.List;
import java.util.ArrayList;
import model.SrpskaRec;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Jezik;
import model.Prevod;

/**
 *
 * @author 
 */
public class DBBroker {
    public List<SrpskaRec> ucitajSveSrpReci()   {
        List<SrpskaRec> lista = new ArrayList<>();
        String upit = "Select * from srb_rec";
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(upit);
            while(rs.next()){
                int id = rs.getInt("id");
                String naziv=rs.getString("naziv");
                
                SrpskaRec sr = new SrpskaRec(id, naziv);
                lista.add(sr); 
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
                
        return lista;
        
    }

    public List<Prevod> vratiPrevodeOdredjeneReci(SrpskaRec sr) {
        List<Prevod> lista = new ArrayList<>();
        try {
            String query = "SELECT  * FROM prevod JOIN jezik ON idJezik=jezik.id WHERE idRec=" + sr.getId();
            System.out.println(query);
            Statement st=Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(query);
            while(rs.next()){
                int idJezika=rs.getInt("jezik.id");
                String nazivJezika = rs.getString("jezik.naziv");
                String skracenica=rs.getString("jezik.skraceni_naziv");
                Jezik j = new Jezik(idJezika, nazivJezika, skracenica);
                
                
                
                String prevod_rec = rs.getString("prevod");
                int idPrevoda = rs.getInt("idPrevod");

                        
                Prevod p=new Prevod(idPrevoda, j, sr, prevod_rec);
                        
                lista.add(p);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    public List<Jezik> ucitajSveJezike() {
        String query = "Select * from jezik";
        List<Jezik> jezici = new ArrayList<>();
        try {
            Statement st = Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(query);
            while(rs.next()){
                int id = rs.getInt("id");
                String skraceni_naziv=rs.getString("skraceni_naziv");
                String naziv = rs.getString("naziv");
                Jezik j=new Jezik(id, naziv, skraceni_naziv);
                jezici.add(j);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return jezici;
    
}

    public List<Prevod> vratiSvePrevode(SrpskaRec sr, Jezik j) {
        List<Prevod> lista = new ArrayList<>();
        try {
            String query = "SELECT  * FROM prevod WHERE idRec=" + sr.getId() + " AND idJezik=" + j.getId();
            System.out.println(query);
            Statement st=Konekcija.getInstance().getConnection().createStatement();
            ResultSet rs = st.executeQuery(query);
            while(rs.next()){
                String prevod_rec =rs.getString("prevod");
                int idPrevoda=rs.getInt("idPrevod");
                Prevod p=new Prevod(idPrevoda, j, sr, prevod_rec);
                lista.add(p);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(DBBroker.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

  
    
    public void ubaciPrevod(SrpskaRec sr, Jezik jezik, String prevod) throws SQLException {
    String sql = "INSERT INTO prevod (idRec, idJezik, prevod) VALUES (?, ?, ?)";
        try (PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(sql)) {
            ps.setInt(1, sr.getId());
            ps.setInt(2, jezik.getId());
            ps.setString(3, prevod);
            
            ps.executeUpdate();
        }
}


    public void ubaciSrpRec(String srpRec) throws SQLException {
    String sql = "INSERT INTO srb_rec VALUES (NULL, '" + srpRec +"')";
        try (PreparedStatement ps = Konekcija.getInstance().getConnection().prepareStatement(sql)) {            
            ps.executeUpdate();
        }
}

}
