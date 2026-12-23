public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("Artist normal fields", a.getName().equals("Aru Nova") && a.getDebutYear() == 2018);
        check("Artist active in 2026", a.isActiveIn(2026));

        Song s = new Song("Orbit", a, 185);
        s.play();
        check("Song duration 3:05", s.duration().equals("3:05"));
        check("Song like after play", s.like() && s.getLikes() == 1);

        // Boundary cases
        Artist edgeArtist = new Artist("Edge", "rock", 1900);
        check("Artist debutYear 1900 kept", edgeArtist.getDebutYear() == 1900);

        Playlist capMin = new Playlist("Min", 0);
        Playlist capMax = new Playlist("Max", 500);
        check("Playlist capacity clamped 1..100", capMin.getCapacity() == 1 && capMax.getCapacity() == 100);

        Song edgeSong = new Song("Limit", a, 3600);
        edgeSong.play();
        boolean firstLike = edgeSong.like();
        check("Song second like without new play fails", firstLike && !edgeSong.like());
        check("Song likeRate double", Math.abs(edgeSong.likeRate() - 1.0) < 1e-9);

        // Invalid cases
        Artist badArtist = new Artist(null, " ", 3000);
        check("Artist invalid defaults", badArtist.getName().equals("Unknown artist")
                && badArtist.getGenre().equals("other")
                && badArtist.getDebutYear() == 0
                && !badArtist.isActiveIn(2026));

        Song badSong = new Song("", null, -5);
        check("Song invalid defaults", badSong.getTitle().equals("Untitled")
                && badSong.getArtist().getName().equals("Unknown artist")
                && badSong.duration().equals("-:--")
                && badSong.likeRate() == 0.0);

        Playlist p = new Playlist("Test", 3);
        check("Playlist rejects null add", !p.add(null));
        p.add(s);
        check("Playlist rejects duplicate reference", !p.add(s));
        check("Playlist bad remove returns null", p.remove(5) == null);
        check("Playlist moveUp at 0 fails", !p.moveUp(0));

        // Copy check
        Song[] snapshot = p.getSongs();
        snapshot[0] = null;
        check("getSongs returns independent copy", p.getCount() == 1 && p.get(0) == s);

        System.out.println("\nSummary: " + passed + " passed, " + failed + " failed");
    }
}
