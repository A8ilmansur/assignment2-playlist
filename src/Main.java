public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Klara Stein", "synthwave", 2021);

        Song s1 = new Song("Night Signal", artist1, 185);
        Song s2 = new Song("Abilmansur", artist1, 214);
        Song s3 = new Song("Glass Horizon", artist2, 240);
        Song s4 = new Song("Tape Echo", artist2, 162);

        Artist invalidArtist = new Artist("   ", null, 1800);
        Song invalidSong = new Song("", null, 9999);

        System.out.println("=== Invalid Objects ===");
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        Playlist morning = new Playlist("Morning Queue", 10);
        Playlist roadtrip = new Playlist("Roadtrip", 10);

        morning.add(s1);
        morning.add(s2);
        morning.add(s3);

        roadtrip.add(s3); // shared Song object
        roadtrip.add(s4);

        morning.playAll();
        morning.playAll();
        morning.playAll();
        roadtrip.playAll();

        s1.like();
        s2.like();
        s3.like();

        System.out.println("\n=== Reports ===");
        morning.printReport();
        roadtrip.printReport();

        System.out.println("\n=== Shared Song Proof ===");
        System.out.println("s3 plays in morning: " + morning.get(2).getPlays()
                + ", s3 plays in roadtrip: " + roadtrip.get(0).getPlays());

        System.out.println("\n=== Reorder, Remove, Most Played ===");
        System.out.println("Most played in morning: " + morning.mostPlayed());
        morning.moveUp(2);
        System.out.println("After moveUp(2) in morning:");
        morning.printReport();

        Song removed = morning.remove(0);
        System.out.println("Removed from morning: " + removed);
        morning.printReport();

        System.out.println("\n=== Defensive Copy Proof ===");
        Song[] copy = morning.getSongs();
        System.out.println("Copy length: " + copy.length + ", playlist count: " + morning.getCount());
        copy[0] = null;
        System.out.println("After mutating copy[0] = null, playlist get(0): " + morning.get(0));
    }
}

