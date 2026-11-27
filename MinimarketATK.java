/*
 * ============================================================
 * JUDUL PROYEK
 * ============================================================
 * Sistem Pendataan Peralatan ATK, Perlengkapan dan Bahan di Minimarket
 * menggunakan Java Collection Framework (List, Set, Map, Queue)
 *
 * ============================================================
 * JENIS TUGAS
 * ============================================================
 * Tugas Kelompok - Praktikum Pemrograman Berorientasi Objek
 * Materi: Collection (List dan Set) + Map
 * Tema kelompok: Peralatan ATK
 *
 * ============================================================
 * MENGUMPULKAN INFORMASI
 * ============================================================
 * Data yang disimpan pada minimarket terbagi 3 kelompok:
 *  - Peralatan    : alat tulis dan alat bantu tulis (pulpen, pensil, gunting, dll.)
 *  - Perlengkapan : barang pendukung operasional (buku tulis, kertas HVS, dll.)
 *  - Bahan        : bahan habis pakai/isi ulang (tinta, lem, isi staples)
 *
 * Collection yang dipakai dan alasannya:
 *  1. List (ArrayList)      : urut dan boleh duplikat -> catatan barang
 *                             yang diterima/dibeli (satu nama bisa dicatat
 *                             lebih dari sekali).
 *  2. Set (HashSet, LinkedHashSet, TreeSet) : tidak boleh duplikat ->
 *                             daftar nama unik. HashSet tidak urut,
 *                             LinkedHashSet urut masuk, TreeSet urut A-Z.
 *  3. Map (HashMap, TreeMap): pasangan key-value, key unik -> nama barang
 *                             sebagai key dan jumlah/kategori sebagai value.
 *  4. Queue (LinkedList)    : FIFO -> antrian pengadaan (restock) barang yang harus
 *                             dibeli, yang pertama masuk diproses dulu.
 *  5. Collections           : algoritma sort dan binarySearch.
 *
 * ============================================================
 * KODE PROGRAM
 * ============================================================
 */

import java.util.*;

public class MinimarketATK {

    public static void main(String[] args) {

        System.out.println("==================================================");
        System.out.println("  DATA PERALATAN ATK MINIMARKET");
        System.out.println("==================================================");

        // ---------------------------------------------------------
        // 1. LIST (ArrayList) - catatan penerimaan, boleh duplikat
        // ---------------------------------------------------------
        List<String> catatan = new ArrayList<>();
        catatan.add("Pulpen");
        catatan.add("Pensil");
        catatan.add("Penggaris");
        catatan.add("Penghapus");
        catatan.add("Pensil");          // duplikat boleh di List
        catatan.add("Spidol");
        catatan.add("Gunting");
        catatan.add("Penghapus");    // duplikat boleh di List

        System.out.println("\n[1] LIST (ArrayList) - Catatan Peralatan");
        System.out.println("Isi list         : " + catatan);
        System.out.println("Jumlah catatan   : " + catatan.size());
        System.out.println("Indeks ke-0      : " + catatan.get(0));
        System.out.println("Indeks ke-3      : " + catatan.get(3));
        System.out.println("Ada 'Gunting'? : " + catatan.contains("Gunting"));
        catatan.remove("Spidol");
        System.out.println("Setelah hapus 'Spidol' : " + catatan);

        // ---------------------------------------------------------
        // 2. SET - daftar nama peralatan unik
        // ---------------------------------------------------------
        Set<String> hashSet = new HashSet<>(catatan);
        Set<String> linkedSet = new LinkedHashSet<>(catatan);
        Set<String> treeSet = new TreeSet<>(catatan);

        System.out.println("\n[2] SET - Daftar Peralatan Unik");
        System.out.println("HashSet       (tidak urut)   : " + hashSet);
        System.out.println("LinkedHashSet (urutan masuk) : " + linkedSet);
        System.out.println("TreeSet       (urut A-Z)     : " + treeSet);
        System.out.println("Jumlah List vs Set           : " + catatan.size() + " vs " + treeSet.size());

        // ---------------------------------------------------------
        // 3. MAP - peralatan, perlengkapan, bahan beserta jumlahnya
        // ---------------------------------------------------------
        Map<String, Integer> peralatan = new TreeMap<>();
        peralatan.put("Pulpen", 3);
        peralatan.put("Pensil", 20);
        peralatan.put("Penggaris", 10);
        peralatan.put("Penghapus", 30);
        peralatan.put("Gunting", 3);
        peralatan.put("Stapler", 4);

        Map<String, Integer> perlengkapan = new TreeMap<>();
        perlengkapan.put("Buku Tulis", 50);
        perlengkapan.put("Kertas HVS", 500);
        perlengkapan.put("Map Plastik", 200);
        perlengkapan.put("Binder Clip", 12);

        Map<String, Integer> bahan = new TreeMap<>();
        bahan.put("Tinta Spidol", 6);
        bahan.put("Isi Staples", 8);
        bahan.put("Lem Kertas", 25);

        System.out.println("\n[3] MAP (TreeMap) - Data Berdasarkan Kelompok");
        tampilkan("Peralatan", peralatan);
        tampilkan("Perlengkapan", perlengkapan);
        tampilkan("Bahan", bahan);

        // Operasi Map: get, containsKey, put (update), remove
        System.out.println("\nJumlah Pulpen        : " + peralatan.get("Pulpen"));
        System.out.println("Ada 'Penggaris'?      : " + peralatan.containsKey("Penggaris"));
        peralatan.put("Pulpen", peralatan.get("Pulpen") + 1);   // update
        peralatan.remove("Stapler");                               // hapus
        System.out.println("Peralatan setelah update  : " + peralatan);

        // Map kategori -> daftar nama (gabungan)
        Map<String, Set<String>> semua = new HashMap<>();
        semua.put("Peralatan", peralatan.keySet());
        semua.put("Perlengkapan", perlengkapan.keySet());
        semua.put("Bahan", bahan.keySet());
        System.out.println("\nJumlah item per kelompok  :");
        for (String kelompok : new TreeSet<>(semua.keySet())) {
            System.out.println("  " + kelompok + " = " + semua.get(kelompok).size() + " jenis");
        }

        // ---------------------------------------------------------
        // 4. ALGORITHMS - Collections
        // ---------------------------------------------------------
        List<String> urut = new ArrayList<>(peralatan.keySet());
        Collections.sort(urut, Collections.reverseOrder());
        System.out.println("\n[4] ALGORITHMS - Collections");
        System.out.println("Peralatan urut Z-A : " + urut);
        Collections.sort(urut);
        System.out.println("Peralatan urut A-Z : " + urut);
        System.out.println("Posisi 'Pensil' : indeks " + Collections.binarySearch(urut, "Pensil"));

        // ---------------------------------------------------------
        // 5. QUEUE (LinkedList) - antrian pengadaan barang (FIFO)
        // ---------------------------------------------------------
        Queue<String> pengadaan = new LinkedList<>();
        pengadaan.add("Buku Tulis");
        pengadaan.add("Kertas HVS");
        pengadaan.add("Tinta Spidol");

        System.out.println("\n[5] QUEUE (LinkedList) - Antrian Pengadaan Barang");
        System.out.println("Antrian awal : " + pengadaan);
        System.out.println("Dibeli       : " + pengadaan.poll());
        System.out.println("Dibeli       : " + pengadaan.poll());
        System.out.println("Sisa antrian : " + pengadaan);

        System.out.println("\n==================================================");
        System.out.println("                     SELESAI");
        System.out.println("==================================================");
    }

    static void tampilkan(String judul, Map<String, Integer> data) {
        System.out.println(judul + " (" + data.size() + " jenis):");
        for (Map.Entry<String, Integer> e : data.entrySet()) {
            System.out.println("  - " + e.getKey() + " : " + e.getValue());
        }
    }
}

/*
 * ============================================================
 * HASIL OUTPUT KODE PROGRAM
 * ============================================================
 * ==================================================
 *   DATA PERALATAN ATK MINIMARKET
 * ==================================================
 * 
 * [1] LIST (ArrayList) - Catatan Peralatan
 * Isi list         : [Pulpen, Pensil, Penggaris, Penghapus, Pensil, Spidol, Gunting, Penghapus]
 * Jumlah catatan   : 8
 * Indeks ke-0      : Pulpen
 * Indeks ke-3      : Penghapus
 * Ada 'Gunting'? : true
 * Setelah hapus 'Spidol' : [Pulpen, Pensil, Penggaris, Penghapus, Pensil, Gunting, Penghapus]
 * 
 * [2] SET - Daftar Peralatan Unik
 * HashSet       (tidak urut)   : [Pulpen, Penghapus, Penggaris, Pensil, Gunting]
 * LinkedHashSet (urutan masuk) : [Pulpen, Pensil, Penggaris, Penghapus, Gunting]
 * TreeSet       (urut A-Z)     : [Gunting, Penggaris, Penghapus, Pensil, Pulpen]
 * Jumlah List vs Set           : 7 vs 5
 * 
 * [3] MAP (TreeMap) - Data Berdasarkan Kelompok
 * Peralatan (6 jenis):
 *   - Gunting : 3
 *   - Penggaris : 10
 *   - Penghapus : 30
 *   - Pensil : 20
 *   - Pulpen : 3
 *   - Stapler : 4
 * Perlengkapan (4 jenis):
 *   - Binder Clip : 12
 *   - Buku Tulis : 50
 *   - Kertas HVS : 500
 *   - Map Plastik : 200
 * Bahan (3 jenis):
 *   - Isi Staples : 8
 *   - Lem Kertas : 25
 *   - Tinta Spidol : 6
 * 
 * Jumlah Pulpen        : 3
 * Ada 'Penggaris'?      : true
 * Peralatan setelah update  : {Gunting=3, Penggaris=10, Penghapus=30, Pensil=20, Pulpen=4}
 * 
 * Jumlah item per kelompok  :
 *   Bahan = 3 jenis
 *   Peralatan = 5 jenis
 *   Perlengkapan = 4 jenis
 * 
 * [4] ALGORITHMS - Collections
 * Peralatan urut Z-A : [Pulpen, Pensil, Penghapus, Penggaris, Gunting]
 * Peralatan urut A-Z : [Gunting, Penggaris, Penghapus, Pensil, Pulpen]
 * Posisi 'Pensil' : indeks 3
 * 
 * [5] QUEUE (LinkedList) - Antrian Pengadaan Barang
 * Antrian awal : [Buku Tulis, Kertas HVS, Tinta Spidol]
 * Dibeli       : Buku Tulis
 * Dibeli       : Kertas HVS
 * Sisa antrian : [Tinta Spidol]
 * 
 * ==================================================
 *                      SELESAI
 * ==================================================
 *
 * ============================================================
 * KESIMPULAN
 * ============================================================
 * 1. List (ArrayList) menyimpan data berurutan dan membolehkan duplikat.
 *    Pada output, 'Pensil' dan 'Penghapus' tercatat dua kali sehingga
 *    List berisi 7 elemen (setelah satu data dihapus).
 * 2. Set tidak membolehkan duplikat, sehingga data yang sama hanya
 *    menghasilkan 5 elemen. HashSet tidak urut, LinkedHashSet mengikuti
 *    urutan masuk, dan TreeSet terurut alfabet (A-Z).
 * 3. Map (TreeMap) menyimpan pasangan key-value sehingga cocok untuk
 *    mencatat nama ATK beserta jumlahnya. Key harus unik dan pada
 *    TreeMap otomatis terurut berdasarkan key.
 * 4. Queue (LinkedList) bekerja FIFO sehingga cocok untuk antrian
 *    pengadaan barang: yang masuk pertama (Buku Tulis) diproses lebih
 *    dulu.
 * 5. Class Collections menyediakan algoritma siap pakai (sort dan
 *    binarySearch) tanpa perlu membuat pengurutan/pencarian manual.
 * 6. Java Collection Framework memudahkan pengelolaan data minimarket
 *    (tambah, hapus, ubah, cari, urutkan) dibanding array biasa.
 */
