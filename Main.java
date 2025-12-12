public class Main {
    public static void main(String[] args) {
        Playlist myPlaylist = new Playlist();

        // Menambah lagu ke playlist
        myPlaylist.addSong("Imagine - John Lennon");
        myPlaylist.addSong("Bohemian Rhapsody - Queen");
        myPlaylist.addSong("Stairway to Heaven - Led Zeppelin");
        myPlaylist.addSong("Hotel California - Eagles");

        // Menampilkan playlist
        myPlaylist.displayPlaylist();

        // Tambah satu lagu lagi
        myPlaylist.addSong("Smooth Criminal - Michael Jackson");

        // Menampilkan playlist yang diperbarui
        myPlaylist.displayPlaylist();
    }
}