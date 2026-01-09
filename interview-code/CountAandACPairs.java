public class CountAandACPairs {
    public static void main(String[] args) {
        // Contoh array karakter
        char[] array = {'A', 'B', 'A', 'C', 'D', 'A', 'C', 'A', 'C'};
        
        // Variabel penghitung
        int countA = 0;
        int countAC = 0;
        
        // Iterasi array untuk menghitung kemunculan 'A' dan pasangan 'A' lalu 'C'
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] == 'A') {
                countA++;  // Menghitung kemunculan 'A'
                
                // Mengecek pasangan 'A' lalu 'C'
                if (array[i + 1] == 'C') {
                    countAC++;
                }
            }
        }
        
        // Cek elemen terakhir apakah 'A' karena tidak diperiksa dalam loop
        if (array[array.length - 1] == 'A') {
            countA++;
        }

        // Output hasil
        System.out.println("Jumlah kemunculan 'A': " + countA);
        System.out.println("Jumlah kemunculan pasangan 'A' lalu 'C': " + countAC);
    }
}
