import java.util.HashMap;
import java.util.Map;

public class KontakStasiun {

    public static void main(String[] args) {

        // Membuat HashMap
        HashMap<String, String> kontakStasiun = new HashMap<>();

        // Menambahkan data
        kontakStasiun.put("FATIH - Kepala Stasiun", "081234567890");
        kontakStasiun.put("EGA - Keamanan", "081345678901");
        kontakStasiun.put("WIRA - Customer Service", "081298765432");

        // Menampilkan seluruh kontak
        System.out.println("=== DAFTAR KONTAK STASIUN ===");

        for (Map.Entry<String, String> entry : kontakStasiun.entrySet()) {
            System.out.println(
                    "Nama: " + entry.getKey() +
                            ", Telepon: " + entry.getValue()
            );
        }

        // Mencari kontak
        String namaPetugas = "WIRA - Customer Service";

        System.out.println("\n=== PENCARIAN KONTAK ===");

        if (kontakStasiun.containsKey(namaPetugas)) {
            System.out.println(
                    "Kontak ditemukan: "
                            + namaPetugas
                            + ", Telepon: "
                            + kontakStasiun.get(namaPetugas)
            );
        } else {
            System.out.println("Kontak tidak ditemukan.");
        }

        // Menghapus kontak
        String hapusKontak = "EGA - Keamanan";

        kontakStasiun.remove(hapusKontak);

        System.out.println("\nKontak setelah penghapusan:");
        System.out.println(kontakStasiun);
    }
}