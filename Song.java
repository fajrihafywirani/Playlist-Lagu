public class Song {
    // Atribut untuk menyimpan judul lagu
    private String title;
    
    // Atribut untuk menunjuk ke lagu berikutnya dalam playlist
    // Ini adalah elemen kunci dari linked list
    private Song next;

    /**
     * Constructor untuk membuat objek Song baru.
     * @param title Judul dari lagu.
     */
    public Song(String title) {
        this.title = title;
        this.next = null; // Awalnya, lagu berikutnya adalah null
    }

    // --- Getters dan Setters ---

    public String getTitle() {
        return title;
    }

    public Song getNext() {
        return next;
    }

    public void setNext(Song next) {
        this.next = next;
    }
}