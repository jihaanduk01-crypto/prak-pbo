public class Runing { 
    public static void main(String[] args) throws Exception {
        Motor Motor1 = new Motor();
        Motor Motor2 = new Motor();

        Motor1.tipe = "Ninja";
        Motor2.tipe = "Aerox";

        Motor1.nyala();
        Motor1.mati(); 
        Motor1.klakson();

        Motor2.nyala();
        Motor2.mati();
        Motor2.klakson();
    }
}
