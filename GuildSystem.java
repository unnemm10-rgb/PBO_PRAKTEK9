import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

public class GuildSystem {
    public static void main(String[] args) {
        // Implementasi Set untuk mencegah ID dobel
        HashSet<String> registeredID = new HashSet<>();
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // duplikat, otomatis ditolak oleh HashSet

        // Implementasi List untuk catatan login
        ArrayList<String> loginHistory = new ArrayList<>();
        loginHistory.add("A01 login");
        loginHistory.add("A02 logged in");

        // Implementasi Map untuk database cepat
        HashMap<String, String> memberJob = new HashMap<>();
        memberJob.put("A01", "Penembak jitu");
        memberJob.put("A02", "Penyembuh");

        // Output ke terminal
        System.out.println("Jumlah ID terdaftar (unik): " + registeredID.size()); 
        // hasilnya 2, bukan 3

        System.out.println("\nRiwayat Login:");
        for (String log : loginHistory) {
            System.out.println(log);
        }

        // Mengambil data Job dari ID "A02"
        String jobA02 = memberJob.get("A02"); 
        // 👉 // Memanggil method get() dari HashMap untuk mengambil nilai (Job) berdasarkan key (ID)
        System.out.println("\nJob dari A02: " + jobA02);
    }
}
