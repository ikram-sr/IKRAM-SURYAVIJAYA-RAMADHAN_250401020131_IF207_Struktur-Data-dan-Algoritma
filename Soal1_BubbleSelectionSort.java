public class Soal1_BubbleSelectionSort {
    public static void main(String[] args) {
        String[] namaAwal = {
            "Fahmi", "Romi", "Andri", "Fadillah",
            "Ruli", "Rudi", "Dendi", "Zaki"
        };

        String[] alamatAwal = {
            "Jakarta", "Solo", "Jakarta", "Banyuwangi",
            "Bandung", "Bali", "Purwokerto", "Madiun"
        };

        int jumlahData = namaAwal.length;

        // Salinan data untuk Bubble Sort dan Selection Sort dibuat secara manual.
        String[] namaBubble = new String[jumlahData];
        String[] alamatBubble = new String[jumlahData];
        String[] namaSelection = new String[jumlahData];
        String[] alamatSelection = new String[jumlahData];

        for (int i = 0; i < jumlahData; i++) {
            namaBubble[i] = namaAwal[i];
            alamatBubble[i] = alamatAwal[i];
            namaSelection[i] = namaAwal[i];
            alamatSelection[i] = alamatAwal[i];
        }

        System.out.println("============================================================");
        System.out.println("DATA AWAL");
        System.out.println("============================================================");
        System.out.printf("%-15s %-15s%n", "Nama", "Alamat");
        for (int i = 0; i < jumlahData; i++) {
            System.out.printf("%-15s %-15s%n", namaAwal[i], alamatAwal[i]);
        }

        // ============================================================
        // BUBBLE SORT MANUAL
        // ============================================================
        System.out.println("\n============================================================");
        System.out.println("PROSES BUBBLE SORT");
        System.out.println("============================================================");

        for (int i = 0; i < jumlahData - 1; i++) {
            boolean adaPertukaran = false;

            for (int j = 0; j < jumlahData - 1 - i; j++) {
                // Membandingkan dua nama secara alfabetis secara manual,
                // tanpa Arrays.sort(), Collections.sort(), compareTo(),
                // atau fungsi sorting bawaan.
                boolean namaKiriLebihBesar = false;
                boolean sudahBerbeda = false;

                int panjangKiri = namaBubble[j].length();
                int panjangKanan = namaBubble[j + 1].length();
                int batas = panjangKiri < panjangKanan ? panjangKiri : panjangKanan;

                for (int k = 0; k < batas; k++) {
                    char kiri = namaBubble[j].charAt(k);
                    char kanan = namaBubble[j + 1].charAt(k);

                    if (kiri != kanan) {
                        namaKiriLebihBesar = kiri > kanan;
                        sudahBerbeda = true;
                        break;
                    }
                }

                if (!sudahBerbeda && panjangKiri > panjangKanan) {
                    namaKiriLebihBesar = true;
                }

                if (namaKiriLebihBesar) {
                    String sementaraNama = namaBubble[j];
                    namaBubble[j] = namaBubble[j + 1];
                    namaBubble[j + 1] = sementaraNama;

                    String sementaraAlamat = alamatBubble[j];
                    alamatBubble[j] = alamatBubble[j + 1];
                    alamatBubble[j + 1] = sementaraAlamat;

                    adaPertukaran = true;
                }
            }

            System.out.print("Pass " + (i + 1) + " : ");
            for (int j = 0; j < jumlahData; j++) {
                System.out.print(namaBubble[j]);
                if (j < jumlahData - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();

            if (!adaPertukaran) {
                break;
            }
        }

        System.out.println("\nHASIL AKHIR BUBBLE SORT");
        System.out.printf("%-15s %-15s%n", "Nama", "Alamat");
        for (int i = 0; i < jumlahData; i++) {
            System.out.printf("%-15s %-15s%n", namaBubble[i], alamatBubble[i]);
        }

        // ============================================================
        // SELECTION SORT MANUAL
        // ============================================================
        System.out.println("\n============================================================");
        System.out.println("PROSES SELECTION SORT");
        System.out.println("============================================================");

        for (int i = 0; i < jumlahData - 1; i++) {
            int indeksTerkecil = i;

            for (int j = i + 1; j < jumlahData; j++) {
                // Membandingkan namaSelection[j] dengan namaSelection[indeksTerkecil]
                // secara alfabetis secara manual.
                boolean kandidatLebihKecil = false;
                boolean sudahBerbeda = false;

                int panjangKandidat = namaSelection[j].length();
                int panjangMinimum = namaSelection[indeksTerkecil].length();
                int batas = panjangKandidat < panjangMinimum
                    ? panjangKandidat
                    : panjangMinimum;

                for (int k = 0; k < batas; k++) {
                    char kandidat = namaSelection[j].charAt(k);
                    char minimum = namaSelection[indeksTerkecil].charAt(k);

                    if (kandidat != minimum) {
                        kandidatLebihKecil = kandidat < minimum;
                        sudahBerbeda = true;
                        break;
                    }
                }

                if (!sudahBerbeda && panjangKandidat < panjangMinimum) {
                    kandidatLebihKecil = true;
                }

                if (kandidatLebihKecil) {
                    indeksTerkecil = j;
                }
            }

            if (indeksTerkecil != i) {
                String sementaraNama = namaSelection[i];
                namaSelection[i] = namaSelection[indeksTerkecil];
                namaSelection[indeksTerkecil] = sementaraNama;

                String sementaraAlamat = alamatSelection[i];
                alamatSelection[i] = alamatSelection[indeksTerkecil];
                alamatSelection[indeksTerkecil] = sementaraAlamat;
            }

            System.out.print("Pass " + (i + 1) + " : ");
            for (int j = 0; j < jumlahData; j++) {
                System.out.print(namaSelection[j]);
                if (j < jumlahData - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }

        System.out.println("\nHASIL AKHIR SELECTION SORT");
        System.out.printf("%-15s %-15s%n", "Nama", "Alamat");
        for (int i = 0; i < jumlahData; i++) {
            System.out.printf("%-15s %-15s%n", namaSelection[i], alamatSelection[i]);
        }
    }
}
