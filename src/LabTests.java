public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);
        Song s1 = new Song("Track 1", a, 185);
        Song s2 = new Song("Track 2", a, 200);

        check("Normal: Artist fields & isActiveIn",
                a.getName().equals("Aru Nova") && a.isActiveIn(2020));
        check("Normal: Song duration",
                s1.duration().equals("3:05"));
        s1.play();
        s1.play();
        check("Normal: Song like & likeRate",
                s1.like() && s1.likeRate() == 0.5);

        Artist aBound = new Artist("Old", "jazz", 1900);
        check("Boundary: debutYear 1900 valid",
                aBound.getDebutYear() == 1900 && aBound.isActiveIn(1900));
        Song sBound = new Song("Max", a, 3600);
        check("Boundary: 3600 sec valid",
                sBound.getSeconds() == 3600 && sBound.duration().equals("60:00"));
        Playlist pBound = new Playlist("Tiny", 0);
        check("Boundary: capacity < 1 clamped to 1",
                pBound.getCapacity() == 1 && pBound.add(s1) && !pBound.add(s2));

        Artist aInv = new Artist("  ", null, 2050);
        check("Invalid: Artist defaults",
                aInv.getName().equals("Unknown artist")
                        && aInv.getGenre().equals("other")
                        && aInv.getDebutYear() == 0);
        Song sInv = new Song(null, null, -5);
        check("Invalid: Song defaults",
                sInv.getTitle().equals("Untitled")
                        && sInv.getArtist().getName().equals("Unknown artist")
                        && sInv.duration().equals("-:--"));
        Playlist p = new Playlist("Mix", 5);
        p.add(s1);
        check("Invalid: duplicate add, bad remove, bad moveUp",
                !p.add(s1) && p.remove(5) == null && !p.moveUp(0));

        Song[] arr = p.getSongs();
        arr[0] = null;
        check("Copy: getSongs() returns independent copy",
                p.get(0) == s1);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
