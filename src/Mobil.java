public class Mobil {

    String tipe;
    String warna;
    
    public void nyala() {System.out.println("Mobil tipe" + this.tipe + "nyalakan mesin"); }
    public void mati() {System.out.println("Mobil tipe" + this.tipe + "matikan mesin"); }
    public void klakson() {System.out.println("Mobil tipe" + this.tipe + "klakson"); }
    public void info() {System.out.println("Informasi Mobil : tipe = " + this.tipe); }

}