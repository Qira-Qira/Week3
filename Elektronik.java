public class Elektronik extends Produk {
    private int garansi;
    public static final double PPN = 0.11;
    public Elektronik(String nama, double harga, int stok, String kategori, int garansi) {
        super(nama, harga, stok, kategori);
        this.garansi = garansi;
    }

    @Override
    public void tampilInfo(){
        System.out.println("Elektronik");
        
        System.out.println("Masa Expired: " + garansi + " Hari");
    }

    

    public void setGaransi(int garansi){
        if(garansi < 1){
            System.out.println("Masa Expired Tidak Boleh Negatif");
        }else{
            this.garansi = garansi;
        }
    }
}
