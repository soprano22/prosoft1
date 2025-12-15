/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Marko
 */
public class Prevod {
    private int id;
    private Jezik jezik;
    private SrpskaRec srb_rec;
    private String prevod_reci;

    public Prevod() {
    }

    public Prevod(int id, Jezik jezik, SrpskaRec srb_rec, String prevod_reci) {
        this.id = id;
        this.jezik = jezik;
        this.srb_rec = srb_rec;
        this.prevod_reci = prevod_reci;
    }

    public String getPrevod_reci() {
        return prevod_reci;
    }

    public void setPrevod_reci(String prevod_reci) {
        this.prevod_reci = prevod_reci;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Jezik getJezik() {
        return jezik;
    }

    public void setJezik(Jezik jezik) {
        this.jezik = jezik;
    }

    public SrpskaRec getSrb_rec() {
        return srb_rec;
    }

    public void setSrb_rec(SrpskaRec srb_rec) {
        this.srb_rec = srb_rec;
    }
    
    
}
