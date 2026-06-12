// Class BinarySearchTreeBuku19 digunakan untuk mengelola data buku
// menggunakan konsep Binary Search Tree (BST)
public class BinarySearchTreeBuku19 {
     // Root adalah node pertama atau node paling atas pada tree
    NodeBuku19 root;
     // Method isEmpty digunakan untuk mengecek apakah tree masih kosong
    // Jika root bernilai null berarti belum ada data buku
    public boolean isEmpty() {
        return root == null;
    }
     // Method add digunakan untuk menambahkan data buku baru ke dalam tree
    // Penempatan node berdasarkan kode buku secara ascending
    public void add(Buku19 data) {
         // Membuat node baru yang berisi data buku
        NodeBuku19 baru = new NodeBuku19(data);
        // Jika tree kosong, node baru menjadi root
        if (isEmpty()) {
            root = baru;
        } 
        else {
            // Menunjuk node yang sedang diperiksa mulai dari root
            NodeBuku19 current = root;
            // Perulangan untuk mencari posisi node baru
            while (true) {
                // Membandingkan kode buku baru dengan kode buku pada node sekarang
                // Jika kode lebih kecil, masuk ke cabang kiri
                if (data.kodeBuku.compareTo(current.data.kodeBuku) < 0) {
                    // Jika bagian kiri kosong, node baru dimasukkan di kiri
                    if (current.left == null) {
                        current.left = baru;
                        break;
                    }
                    else {
                        // Jika sudah ada node kiri, lanjut mengecek node tersebut
                        current = current.left;
                    }
                } 
                // Jika kode buku lebih besar, masuk ke cabang kanan
                else {
                     // Jika bagian kanan kosong, node baru dimasukkan di kanan
                    if (current.right == null) {
                        current.right = baru;
                        break;
                    }
                    else {
                        // Jika sudah ada node kanan, lanjut mengecek node tersebut
                        current = current.right;
                    }

                }
            }
        }
    }
    // Method find digunakan untuk mencari buku berdasarkan kode buku
    // Mengembalikan true jika ditemukan dan false jika tidak ditemukan
    public boolean find(String kodeBuku) {
        // Mulai pencarian dari root
        NodeBuku19 current = root;
         // Perulangan selama node masih tersedia
        while(current != null) {
            // Jika kode buku sama dengan node saat ini berarti ditemukan
            if(current.data.kodeBuku.equals(kodeBuku)) {
                return true;
            }
            // Jika kode yang dicari lebih kecil,
            // pencarian dilanjutkan ke cabang kiri
            else if(kodeBuku.compareTo(current.data.kodeBuku) < 0) {
                current = current.left;
            }
            // Jika kode yang dicari lebih besar,
            // pencarian dilanjutkan ke cabang kanan
            else {
                current = current.right;
            }
        }
         // Jika perulangan selesai berarti data tidak ditemukan
        return false;
    }
    // Method traverseInOrder digunakan untuk menampilkan data dengan urutan:
    // kiri -> root -> kanan
    // Hasilnya akan menampilkan kode buku secara ascending
    public void traverseInOrder(NodeBuku19 node) {
        if(node != null) {
             // Mengunjungi cabang kiri terlebih dahulu
            traverseInOrder(node.left);
            // Menampilkan data node saat ini
            node.data.tampilInformasi();
             // Mengunjungi cabang kanan
            traverseInOrder(node.right);
        }
    }
    // Method traversePreOrder digunakan untuk menampilkan data dengan urutan:
    // root -> kiri -> kanan
    public void traversePreOrder(NodeBuku19 node) {
        if(node != null) {
            // Menampilkan node saat ini terlebih dahulu
            node.data.tampilInformasi();
            // Mengunjungi cabang kiri
            traversePreOrder(node.left);
            // Mengunjungi cabang kanan
            traversePreOrder(node.right);
        }
    }
    // Method hitungJumlahBuku digunakan untuk menghitung jumlah node/buku dalam tree
    public int hitungJumlahBuku(NodeBuku19 node) {
         // Jika node kosong maka jumlahnya 0
        if(node == null) {
            return 0;
        }
        // Menghitung node sekarang + jumlah node kiri + jumlah node kanan
        return 1 + hitungJumlahBuku(node.left)
                 + hitungJumlahBuku(node.right);
    }
    // Method cariBukuTertua digunakan untuk mencari buku
    // dengan tahun terbit paling kecil
    public Buku19 cariBukuTertua(NodeBuku19 node) {
        // Jika tree kosong maka tidak ada buku
        if(node == null) {
            return null;
        }
        // Menjadikan data node sekarang sebagai buku tertua sementara
        Buku19 tertua = node.data;
        // Mencari buku tertua pada cabang kiri
        Buku19 kiri = cariBukuTertua(node.left);
         // Mencari buku tertua pada cabang kanan
        Buku19 kanan = cariBukuTertua(node.right);
         // Jika buku pada cabang kiri memiliki tahun lebih lama,
        // maka menjadi buku tertua
        if(kiri != null && kiri.tahunTerbit < tertua.tahunTerbit) {
            tertua = kiri;
        }
         // Jika buku pada cabang kanan memiliki tahun lebih lama,
        // maka menjadi buku tertua
        if(kanan != null && kanan.tahunTerbit < tertua.tahunTerbit) {
            tertua = kanan;
        }
         // Mengembalikan data buku dengan tahun terbit paling lama
        return tertua;

    }

}
    

