public class Soal2_BinarySearch {
    public static void main(String[] args) {
        int[] data = {19, 40, 10, 90, 2, 50, 60, 50, 1};
        int jumlahData = data.length;

        // Menyimpan posisi asli sesuai penomoran pada soal (1 sampai 9),
        // bukan indeks Java (0 sampai 8).
        int[] posisiAsli = new int[jumlahData];
        for (int i = 0; i < jumlahData; i++) {
            posisiAsli[i] = i + 1;
        }

        System.out.println("============================================================");
        System.out.println("DATA AWAL");
        System.out.println("============================================================");
        for (int i = 0; i < jumlahData; i++) {
            System.out.print(data[i]);
            if (i < jumlahData - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        // Binary Search mensyaratkan data terurut.
        // Data diurutkan manual dengan Bubble Sort sambil mempertahankan posisi asli.
        for (int i = 0; i < jumlahData - 1; i++) {
            for (int j = 0; j < jumlahData - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    int sementaraData = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = sementaraData;

                    int sementaraPosisi = posisiAsli[j];
                    posisiAsli[j] = posisiAsli[j + 1];
                    posisiAsli[j + 1] = sementaraPosisi;
                }
            }
        }

        System.out.println("\nData setelah diurutkan untuk proses Binary Search:");
        for (int i = 0; i < jumlahData; i++) {
            System.out.print(data[i]);
            if (i < jumlahData - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        System.out.println("Posisi asli dari setiap data terurut:");
        for (int i = 0; i < jumlahData; i++) {
            System.out.print(posisiAsli[i]);
            if (i < jumlahData - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        int[] testCase = {1, 50, 100};

        for (int t = 0; t < testCase.length; t++) {
            int target = testCase[t];
            int kiri = 0;
            int kanan = jumlahData - 1;
            int ditemukan = -1;
            int langkah = 1;

            System.out.println("\n============================================================");
            System.out.println("TEST CASE " + (t + 1) + " - INPUT: " + target);
            System.out.println("============================================================");

            while (kiri <= kanan) {
                int tengah = kiri + (kanan - kiri) / 2;

                System.out.println(
                    "Langkah " + langkah
                    + ": kiri=" + kiri
                    + ", kanan=" + kanan
                    + ", tengah=" + tengah
                    + ", nilai=" + data[tengah]
                );
                langkah++;

                if (data[tengah] == target) {
                    ditemukan = tengah;
                    break;
                } else if (data[tengah] < target) {
                    kiri = tengah + 1;
                } else {
                    kanan = tengah - 1;
                }
            }

            if (ditemukan == -1) {
                System.out.println("Output : Angka " + target + " tidak ada dalam array");
            } else {
                // Mencari seluruh kemunculan target di sekitar hasil Binary Search,
                // karena nilai 50 muncul dua kali.
                int awal = ditemukan;
                int akhir = ditemukan;

                while (awal > 0 && data[awal - 1] == target) {
                    awal--;
                }

                while (akhir < jumlahData - 1 && data[akhir + 1] == target) {
                    akhir++;
                }

                System.out.print("Output : Angka " + target + " ada di indeks ke ");

                for (int i = awal; i <= akhir; i++) {
                    System.out.print(posisiAsli[i]);

                    if (i < akhir - 1) {
                        System.out.print(", ");
                    } else if (i == akhir - 1) {
                        System.out.print(" dan ");
                    }
                }
                System.out.println();
            }
        }
    }
}
