package LatihanBidang;

public class Lingkaran extends bidangDuaDimensi{
    private int jariJari;

    public Lingkaran(String nama, int jariJari){
        super(nama);
        this.jariJari = jariJari;
    }

    void info(){
        System.out.println("Bidang dua dimensi: " + nama);
    }

    void luas(){
        System.out.println("Luas lingkaran: " + (3.14 * jariJari * jariJari));
    }
}
