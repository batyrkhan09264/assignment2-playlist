public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Daulet K", "rock", 2015);

        Song s1 = new Song("Night Drive", a1, 185);
        Song s2 = new Song("Skyline", a1, 210);
        Song s3 = new Song("Batyrkhan", a2, 240);
        Song s4 = new Song("Echoes", a2, 195);

        Artist badArtist = new Artist("  ", null, 1800);
        Song badSong = new Song("", null, 5000);
        System.out.println("=== Invalid Objects ===");
        System.out.println(badArtist);
        System.out.println(badSong);

        Playlist p1 = new Playlist("Road Trip", 5);
        Playlist p2 = new Playlist("Favorites", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s2.like();
        s3.like();

        System.out.println("\n=== Reports ===");
        p1.printReport();
        p2.printReport();

        System.out.println("\n=== Shared Song Plays Proof ===");
        System.out.println("p1 shared song plays: " + p1.get(0).getPlays());
        System.out.println("p2 shared song plays: " + p2.get(0).getPlays());

        System.out.println("\n=== moveUp, remove, mostPlayed ===");
        p1.moveUp(2);
        System.out.println("After moveUp(2):");
        p1.printReport();

        Song removed = p1.remove(1);
        System.out.println("Removed: " + (removed != null ? removed.getTitle() : "null"));
        p1.printReport();

        System.out.println("Most played in p1: " + p1.mostPlayed());

        System.out.println("\n=== getSongs() Copy Proof ===");
        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("p1.get(0): " + p1.get(0));
    }
}