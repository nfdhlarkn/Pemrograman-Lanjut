package LatihanBidang;

public class App {
    public static void main(String[] args) {
        bidangDuaDimensi bujursangkar1 = new bujurSangkar("Bujur Sangkar 1", 5);
        bujursangkar1.info();
        bujursangkar1.luas();

        bidangDuaDimensi bujursangkar2 = new bujurSangkar("Bujur Sangkar 2", 10);
        bujursangkar2.info();
        bujursangkar2.luas();

        bidangDuaDimensi lingkaran1 = new Lingkaran("Lingkaran 1", 10);
        lingkaran1.info();
        lingkaran1.luas();

        bidangDuaDimensi lingkaran2 = new Lingkaran("Lingkaran 2", 20);
        lingkaran2.info();
        lingkaran2.luas();
    }
}
