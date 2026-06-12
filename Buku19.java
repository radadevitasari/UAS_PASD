// Class Buku19 digunakan untuk menyimpan data buku
public class Buku19 {
    // Deklarasi atribut untuk menyimpan informasi buku
    String kodeBuku;    // Menyimpan kode buku
    String judul;       // Menyimpan judul buku
    String penulis;     // Menyimpan nama penulis buku
    int tahunTerbit;    // Menyimpan tahun terbit buku

    // Constructor digunakan untuk mengisi nilai atribut ketika objek Buku dibuat
    public Buku19(String kodeBuku, String judul, String penulis, int tahunTerbit) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
        
    // Method tampilInformasi digunakan untuk menampilkan seluruh data buku
    public void tampilInformasi() {
        // Menampilkan kode buku
        System.out.println("Kode Buku : " + kodeBuku);
        // Menampilkan judul buku
        System.out.println("Judul     : " + judul);
        // Menampilkan nama penulis buku
        System.out.println("Penulis   : " + penulis);
        // Menampilkan tahun terbit buku
        System.out.println("Tahun     : " + tahunTerbit);
        // Garis pemisah antar data buku
        System.out.println("----------------------------");
    }
}
    

