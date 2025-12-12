public class Playlist {
    // Lagu pertama dalam playlist
    private Song head;
    // Lagu terakhir dalam playlist
    private Song tail;

    /**
     * Constructor untuk Playlist.
     */
    public Playlist() {
        this.head = null;
        this.tail = null;
    }

    /**
     * Menambah lagu baru di akhir playlist.
     * Jika playlist kosong, lagu baru menjadi head dan tail.
     * Jika tidak, lagu baru ditambahkan setelah tail, dan menjadi tail baru.
     * @param title Judul lagu yang akan ditambahkan.
     */
    public void addSong(String title) {
        // 1. Buat objek Song baru
        Song newSong = new Song(title);

        // 2. Periksa apakah playlist kosong (head == null)
        if (this.head == null) {
            // Jika kosong, lagu baru adalah head dan tail
            this.head = newSong;
            this.tail = newSong;
            System.out.println("✅ Ditambahkan: " + title + " (Lagu pertama)");
        } else {
            // Jika tidak kosong, tambahkan lagu baru setelah tail saat ini
            this.tail.setNext(newSong);
            // Perbarui tail menjadi lagu baru
            this.tail = newSong;
            System.out.println("✅ Ditambahkan: " + title);
        }
    }

    /**
     * Menampilkan semua lagu dalam playlist secara berurutan.
     * Iterasi dimulai dari head hingga mencapai node null.
     */
    public void displayPlaylist() {
        // Mulai iterasi dari head
        Song current = this.head;
        int count = 1;

        System.out.println("\n--- 🎧 DAFTAR PLAYLIST 🎧 ---");

        // Loop selama current bukan null
        if (current == null) {
            System.out.println("Playlist kosong.");
        } else {
            while (current != null) {
                System.out.println(count + ". " + current.getTitle());
                // Pindah ke lagu berikutnya
                current = current.getNext();
                count++;
            }
        }
        System.out.println("---------------------------");
    }
}