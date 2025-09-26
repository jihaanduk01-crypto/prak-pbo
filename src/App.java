public class App {
    public static void main(String[] args) {
        Iphone iGold = new Iphone();
        Iphone iGreen = new Iphone();
        Iphone iGrey = new Iphone();
        Iphone iDarkGrey = new Iphone();

        iGold.color = "Gold";
        iGreen.color = "Green";
        iGrey.color = "Grey";
        iDarkGrey.color = "Dark Grey";

        iGold.storage = "64GB";
        iGreen.storage = "128GB";
        iGrey.storage = "512GB";
        iDarkGrey.storage = "64GB";

        // coba panggil method
        iGold.info();
        iGold.nyala();
        iGreen.info();
        iGreen.berdering();
    }
}
