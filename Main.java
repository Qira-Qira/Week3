public class Main {
    public static void main(String[] args) {

        Elektronik laptop = new Elektronik("Laptop Asus", 10, 8500000, "Asus", 2);
        Elektronik hp = new Elektronik("HP Samsung", 25, 3200000, "Samsung", 1);
        Makanan indomie = new Makanan("Indomie Goreng", 3500, 100, 10, "Mie Instan");
        Makanan roti = new Makanan("Roti Tawar", 8000, 50, 20, "Roti");

           // --- Overriding - satu nama method untuk semua ------------------------
        System.out.println("====== DAFTAR PRODUK ======");
        laptop.tampilInfo(); // versi Elektronik
        hp.tampilInfo(); // versi Elektronik
        indomie.tampilInfo(); // versi Makanan
        roti.tampilInfo(); // versi Makanan

        
    }
}