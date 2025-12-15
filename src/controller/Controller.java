/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import baza.DBBroker;
import java.sql.SQLException;
import java.util.List;
import model.Jezik;
import model.Prevod;
import model.SrpskaRec;

/**
 *
 * @author Marko
 */
public class Controller {
    private static Controller instance;
    private DBBroker dbb;
    
    private Controller(){
        dbb=new DBBroker();
    }
    
    public static Controller getInstance(){
        if(instance == null){
            instance = new Controller();
        }
        return instance;
    }
    
    public List<SrpskaRec> ucitajSveSrpReci(){
        return dbb.ucitajSveSrpReci();
        
        
    }

    public List<Prevod> vratiPrevodeOdredjeneReci(SrpskaRec sr) {
        return dbb.vratiPrevodeOdredjeneReci(sr);
    }

    public List<Jezik> ucitajSveJezike() {
        return dbb.ucitajSveJezike();
    }

    public List<Prevod> vratiSvePrevode(SrpskaRec sr, Jezik j) {
        return dbb.vratiSvePrevode(sr, j);
    }

    public void ubaciPrevod(SrpskaRec sr, Jezik jezik, String prevod) throws SQLException {
        dbb.ubaciPrevod(sr, jezik, prevod);
    }

    public void ubaciSrpRec(String srp_rec) throws SQLException {
        dbb.ubaciSrpRec(srp_rec);
    }

    
}
