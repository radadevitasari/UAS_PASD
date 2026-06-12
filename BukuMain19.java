// Class BukuMain19 digunakan sebagai class utama untuk menjalankan program BST Buku
public class BukuMain19 {
    // Method main adalah method pertama yang dijalankan oleh program Java
    public static void main(String[] args) {
         // Membuat objek BinarySearchTreeBuku19 untuk mengelola data buku
        BinarySearchTreeBuku19 tree = new BinarySearchTreeBuku19();
        // Menambahkan data buku pertama ke dalam tree
        tree.add(new Buku19(
                "BK105",
                "Struktur Data",
                "Andi",
                2020));

        // Menambahkan data buku kedua ke dalam tree
        tree.add(new Buku19(
                "BK102",
                "Algoritma Dasar",
                "Budi",
                2019));

        // Menambahkan data buku ketiga ke dalam tree
        tree.add(new Buku19(
                "BK108",
                "Basis Data",
                "Citra",
                2021));

        // Menambahkan data buku keempat ke dalam tree
        tree.add(new Buku19(
                "BK101",
                "Pemrograman Java",
                "Dewi",
                2018));

        // Menambahkan data buku kelima ke dalam tree
        tree.add(new Buku19(
                "BK104",
                "Sistem Operasi",
                "Eka",
                2022));

        // Menambahkan data buku keenam ke dalam tree
        tree.add(new Buku19(
                "BK107",
                "Jaringan Komputer",
                "Fajar",
                2017));

        // Menampilkan seluruh data buku menggunakan traversal In-Order
        // Urutan traversal: kiri -> root -> kanan
        // Hasilnya kode buku tampil secara ascending
        System.out.println("DATA BUKU IN-ORDER");
        System.out.println("==================");

        tree.traverseInOrder(tree.root);

        // Menampilkan seluruh data buku menggunakan traversal Pre-Order
        // Urutan traversal: root -> kiri -> kanan
        System.out.println("\nDATA BUKU PRE-ORDER");
        System.out.println("===================");

        tree.traversePreOrder(tree.root);

        // Melakukan proses pencarian buku berdasarkan kode BK104
        System.out.println("\nPENCARIAN BUKU");

        // Jika method find mengembalikan true berarti buku ditemukan
        if(tree.find("BK104")) {
            System.out.println("Pencarian BK104 : ditemukan");
        }
        else {
            System.out.println("Pencarian BK104 : tidak ditemukan");
        }
        // Melakukan proses pencarian buku dengan kode BK110
        // Kode ini tidak terdapat dalam tree sehingga hasilnya tidak ditemukan
        if(tree.find("BK110")) {
            System.out.println("Pencarian BK110 : ditemukan");
        }
        else {
            System.out.println("Pencarian BK110 : tidak ditemukan");

        }
        // Menampilkan jumlah seluruh buku yang ada dalam tree
        // Menggunakan method hitungJumlahBuku()
        System.out.println("\nJumlah buku : "
                + tree.hitungJumlahBuku(tree.root));
        // Mencari dan menampilkan buku dengan tahun terbit paling lama
        System.out.println("\nBUKU TERTUA");
        // Memanggil method cariBukuTertua untuk mendapatkan data buku tertua
        Buku19 tertua = tree.cariBukuTertua(tree.root);
        // Mengecek apakah data buku tertua ditemukan
        if(tertua != null) {

            // Menampilkan informasi buku tertua
            tertua.tampilInformasi();
        }
    }
}