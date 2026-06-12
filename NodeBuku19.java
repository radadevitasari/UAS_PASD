// Class NodeBuku19 digunakan untuk membuat node pada struktur Binary Search Tree
public class NodeBuku19 {
    // Variabel data digunakan untuk menyimpan objek Buku19 pada setiap node
    Buku19 data;
    // Pointer/reference left digunakan untuk menunjuk ke node sebelah kiri
    // Node sebelah kiri berisi data dengan kode buku yang lebih kecil
    NodeBuku19 left;
     // Pointer/reference right digunakan untuk menunjuk ke node sebelah kanan
    // Node sebelah kanan berisi data dengan kode buku yang lebih besar
    NodeBuku19 right;

    // Constructor NodeBuku19 digunakan untuk membuat node baru
    // dan menerima data buku sebagai parameter
    public NodeBuku19(Buku19 data) {
        // Mengisi atribut data dengan objek Buku yang dikirimkan
        this.data = data;
        // Saat node baru dibuat, child kiri masih kosong
        left = null;
        // Saat node baru dibuat, child kanan masih kosong
        right = null;
    }
}
    

