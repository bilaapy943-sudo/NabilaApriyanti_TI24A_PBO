public class Book extends LibraryItem implements Borrowable {
    private String author;

    public Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
    }

    @Override
    public void showInfo() {
        System.out.println("Buku: " + title + " (" + year + ")");
    }

    @Override
    public void borrow() {
        if (!borrowed) {
            borrowed = true;
            System.out.println("Buku \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku ini sudah dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (borrowed) {
            borrowed = false;
            System.out.println("Buku \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Buku ini belum dipinjam.");
        }
    }
}
