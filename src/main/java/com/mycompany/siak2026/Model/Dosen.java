package com.mycompany.siak2026.Model;

public class Dosen {
    private int id;
    private String nip;        // atau nidn sesuai DB
    private String namaDosen;
    private String alamat;

    public Dosen() {
    }

    public Dosen(String nip, String namaDosen, String alamat) {
        this.nip = nip;
        this.namaDosen = namaDosen;
        this.alamat = alamat;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    // Getter sesuai nama yang dipanggil DAO
    public String getNip() { return nip; }
    public void setNip(String nip) { this.nip = nip; }

    public String getNamaDosen() { return namaDosen; }
    public void setNamaDosen(String namaDosen) { this.namaDosen = namaDosen; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    @Override
    public String toString() {
        return "Dosen{" + "id=" + id + ", nip=" + nip + ", namaDosen=" + namaDosen + ", alamat=" + alamat + '}';
    }
}
