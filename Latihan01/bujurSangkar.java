package LatihanBidang;

public class bujurSangkar extends bidangDuaDimensi{
    private int sisi;

    public bujurSangkar(String nama, int sisi){
        super(nama);
        this.sisi = sisi;
    }

    void info(){
        System.out.println("Bidang dua dimensi: " + nama);
    }

    void luas(){
        System.out.println("Luas bujur sangkar: " + (sisi * sisi));
    }
}
