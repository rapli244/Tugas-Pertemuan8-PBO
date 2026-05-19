public class PersegiPanjang extends BangunDatar {

    double panjang;
    double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public void luas() {
        double hasil = panjang * lebar;
        System.out.println("Luas Persegi Panjang = " + hasil);
    }
}