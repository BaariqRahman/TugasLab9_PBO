
package produk;

public class main {
    public static void main(String[] args) {
        Komik k = new Komik(" Naruto ", "Masashi Kishimoto");
        Game g = new Game(" GTA V ", " Rockstar ");
        
        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
    
}
