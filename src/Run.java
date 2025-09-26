public class Run { 
    public static void main(String[] args) throws Exception {
        Mobil Mobil1 = new Mobil();
        Mobil Mobil2 = new Mobil();

        Mobil1.tipe = "Alphard";
        Mobil2.tipe = "BMW";

        Mobil1.nyala();
        Mobil1.mati(); 
        Mobil1.klakson();

        Mobil2.nyala();
        Mobil2.mati();
        Mobil2.klakson();
    }
}


