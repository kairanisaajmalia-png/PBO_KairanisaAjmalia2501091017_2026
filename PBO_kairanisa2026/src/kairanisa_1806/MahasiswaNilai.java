/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kairanisa_1806;

/**
 *
 * @author LAB-SI-PC
 */
public class MahasiswaNilai extends Mahasiswa {
    private Double tugas;
    private Double uts;
    private Double uas;
    private Double NilaiAngka;
    private String NilaiHuruf;
    
    public MahasiswaNilai() {
    }

    public MahasiswaNilai(Double tugas, Double uts, Double uas) {
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    public Double getTugas() {
        return tugas;
    }

    public void setTugas(Double tugas) {
        this.tugas = tugas;
    }

    public Double getUts() {
        return uts;
    }

    public void setUts(Double uts) {
        this.uts = uts;
    }

    public Double getUas() {
        return uas;
    }

    public void setUas(Double uas) {
        this.uas = uas;
    }

    public Double getNilaiAngka() {
        NilaiAngka = (0.3*tugas) + (0.3 * uts) + (0.4 * uas);
        if(NilaiAngka >= 85 ){
            NilaiHuruf = "A";
        }else if(NilaiAngka >= 65){
            NilaiHuruf = "B";
        }else if (NilaiAngka >= 50){
            NilaiHuruf = "C";
        }else if (NilaiAngka >= 40){
            NilaiHuruf = "D";
        }else if (NilaiAngka >= 0){
            NilaiHuruf = "E";
        }
        return NilaiAngka;
    }

    public String getNilaiHuruf() {
        return NilaiHuruf;
    }
    
    
    
}
