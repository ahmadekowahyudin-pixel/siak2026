package com.mycompany.siak2026.Model;

public class Nilai {
    private String idNilai;
    private String idMahasiswa;
    private String kodeMataKuliah;
    private double nilaiAngka;
    private String nilaiHuruf;
    private int semester;

    public Nilai() { }

    public Nilai(String idNilai, String idMahasiswa, String kodeMataKuliah, double nilaiAngka, String nilaiHuruf, int semester) {
        this.idNilai = idNilai;
        this.idMahasiswa = idMahasiswa;
        this.kodeMataKuliah = kodeMataKuliah;
        this.nilaiAngka = nilaiAngka;
        this.nilaiHuruf = nilaiHuruf;
        this.semester = semester;
    }

    public String getIdNilai() { return idNilai; }
    public void setIdNilai(String idNilai) { this.idNilai = idNilai; }

    public String getIdMahasiswa() { return idMahasiswa; }
    public void setIdMahasiswa(String idMahasiswa) { this.idMahasiswa = idMahasiswa; }

    public String getKodeMataKuliah() { return kodeMataKuliah; }
    public void setKodeMataKuliah(String kodeMataKuliah) { this.kodeMataKuliah = kodeMataKuliah; }

    public double getNilaiAngka() { return nilaiAngka; }
    public void setNilaiAngka(double nilaiAngka) { this.nilaiAngka = nilaiAngka; }

    public String getNilaiHuruf() { return nilaiHuruf; }
    public void setNilaiHuruf(String nilaiHuruf) { this.nilaiHuruf = nilaiHuruf; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
}
