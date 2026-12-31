package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;

import java.util.ArrayList;
import java.util.Locale;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc() {
        super();
    }

    public CompactDisc(String title, String category, String director, String artist, float cost) {
        super(title, category, director, 0, cost);
        this.artist = artist;
    }

    public CompactDisc(int id, String title, String category, String director, String artist, float cost) {
        super(id, title, category, director, 0, cost);
        this.artist = artist;
    }

    public CompactDisc(int id, String title, String category, String director, String artist, float cost,
            ArrayList<Track> tracks) {
        super(id, title, category, director, 0, cost);
        this.artist = artist;
        if (tracks != null) {
            this.tracks = new ArrayList<Track>(tracks);
        }
    }

    public String getArtist() {
        return artist;
    }

    public void addTrack(Track track) {
        if (track == null) {
            return;
        }
        if (tracks.contains(track)) {
            System.out.println("Track already exists: " + track.getTitle());
        } else {
            tracks.add(track);
            System.out.println("Track added: " + track.getTitle());
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Track removed: " + track.getTitle());
        } else {
            System.out.println("Track not found: " + (track != null ? track.getTitle() : "null"));
        }
    }

    @Override
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() <= 0) {
            System.out.println("CD \"" + this.getTitle() + "\" cannot be played (length <= 0).");
            throw new PlayerException("CD cannot be played: " + getTitle());
        }
        System.out.println("Playing CD: " + this.getTitle());
        System.out.println("CD artist: " + this.artist);
        System.out.println("CD length: " + this.getLength());
        for (Track track : tracks) {
            try {
                track.play();
            } catch (PlayerException exception) {
                throw new PlayerException("Cannot play CD: " + getTitle(), exception);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "CD - %s - %s - %s - %s - %d: %.2f $",
                getTitle(), getCategory(), artist, getDirector(), getLength(), getCost()));
        if (!tracks.isEmpty()) {
            sb.append(" | Tracks: ");
            for (int i = 0; i < tracks.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(tracks.get(i).toString());
            }
        }
        return sb.toString();
    }
}
