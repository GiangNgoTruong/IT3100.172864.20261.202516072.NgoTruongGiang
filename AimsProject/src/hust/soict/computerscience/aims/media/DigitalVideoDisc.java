package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;

import java.util.Locale;

public class DigitalVideoDisc extends Disc implements Playable {
    private static int nbDigitalVideoDiscs = 0;

    public DigitalVideoDisc() {
        this(null);
    }

    public DigitalVideoDisc(String title) {
        this(title, null, null, 0, 0.0f);
    }

    public DigitalVideoDisc(String title, String category, float cost) {
        this(title, category, null, 0, cost);
    }

    public DigitalVideoDisc(String title, String category, String director, float cost) {
        this(title, category, director, 0, cost);
    }

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(title, category, director, length, cost);
        nbDigitalVideoDiscs++;
    }

    public DigitalVideoDisc(int id, String title, String category, String director, int length, float cost) {
        super(id, title, category, director, length, cost);
        nbDigitalVideoDiscs++;
    }

    public static int getNbDigitalVideoDiscs() {
        return nbDigitalVideoDiscs;
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() <= 0) {
            System.out.println("DVD \"" + this.getTitle() + "\" cannot be played (length <= 0).");
            throw new PlayerException("DVD cannot be played: " + getTitle());
        }
        System.out.println("Playing DVD: " + this.getTitle());
        System.out.println("DVD length: " + this.getLength());
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "DVD - %s - %s - %s - %d: %.2f $",
                getTitle(), getCategory(), getDirector(), getLength(), getCost());
    }
}
