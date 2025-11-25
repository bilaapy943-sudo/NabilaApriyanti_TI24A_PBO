import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        LibraryItem[] items = {
            new Book("Clean Code", 2008, "Author"),
            new Magazine("National Geographic", 2023, "Special"),
            new DigitalMedia("Data Science Series", 2021, 500, "PDF")
        };

        System.out.println("=== Sistem Perpustakaan ===");
        System.out.println("Daftar Item:");
        System.out.println("1. Buku: Clean Code (2008)");
        System.out.println("2. Majalah: National Geographic (2023)");
        System.out.println("3. Digital Media: Data Science Series (2021)");

        System.out.print("\nPilih item (1/2/3): ");
        int pilih = in.nextInt();

        LibraryItem item = items[pilih - 1];
        Borrowable b = (Borrowable) item;

        System.out.println("Aksi:");
        System.out.println("1. Pinjam");
        System.out.println("2. Kembalikan");
        System.out.print("Masukkan pilihan: ");
        int aksi = in.nextInt();

        if (aksi == 1) b.borrow();
        else if (aksi == 2) b.returnItem();
    }
}
