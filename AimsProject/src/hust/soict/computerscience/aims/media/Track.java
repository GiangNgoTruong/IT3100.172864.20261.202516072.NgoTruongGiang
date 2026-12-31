package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;

import java.util.Objects;

public class Track implements Playable {
    private String title;
    private int length;

    public Track() {
    }

    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    @Override
    public void play() throws PlayerException {
        if (this.length <= 0) {
            System.out.println("Track \"" + this.title + "\" cannot be played (length <= 0).");
            throw new PlayerException("Track cannot be played: " + title);
        }
        System.out.println("Playing track: " + this.title);
        System.out.println("Track length: " + this.length);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Track)) {
            return false;
        }
        Track other = (Track) o;
        return this.length == other.length && Objects.equals(this.title, other.title);
    }

    @Override
    public String toString() {
        return title + " (" + length + ")";
    }
}
