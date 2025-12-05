
package produk;

public class Produk {
    String judul;
    String penulis;
    
    public Produk(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }
    
    public String getInfoProduk(){
        return judul + " Oleh : " + penulis;
    }
    
}
