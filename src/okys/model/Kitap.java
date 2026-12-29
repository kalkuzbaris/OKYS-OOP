package okys.model;

public class Kitap {
    private final String isbn;
    private final String baslik;
    private boolean musait = true;

    public Kitap(String isbn, String baslik) {
        this.isbn = isbn;
        this.baslik = baslik;
    }

    public String getIsbn() { return isbn; }
    public String getBaslik() { return baslik; }
    public boolean isMusait() { return musait; }
    public void setMusait(boolean musait) { this.musait = musait; }
}