public class Magazine extends LibraryItem implements Borrowable {
    private String edition;

    public Magazine(String title, int year, String edition) {
        super(title, year);
        this.edition = edition;
    }

    @Override
    public void showInfo() {
        System.out.println("Majalah: " + title + " (" + year + ")");
    }

    @Override
    public void borrow() {
        if (!borrowed) {
            borrowed = true;
            System.out.println("Majalah \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Majalah ini sudah dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (borrowed) {
            borrowed = false;
            System.out.println("Majalah \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Majalah ini belum dipinjam.");
        }
    }
}
