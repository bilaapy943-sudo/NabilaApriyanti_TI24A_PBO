public class DigitalMedia extends LibraryItem implements Borrowable {
    private double fileSize;
    private String format;

    public DigitalMedia(String title, int year, double fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    public void showInfo() {
        System.out.println("Digital Media: " + title + " (" + year + ")");
    }

    @Override
    public void borrow() {
        if (!borrowed) {
            borrowed = true;
            System.out.println("Digital Media \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("File ini sudah dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (borrowed) {
            borrowed = false;
            System.out.println("Digital Media \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("File ini belum dipinjam.");
        }
    }
}
