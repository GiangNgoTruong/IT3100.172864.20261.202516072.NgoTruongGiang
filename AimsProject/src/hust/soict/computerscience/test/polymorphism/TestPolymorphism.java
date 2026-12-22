package hust.soict.computerscience.test.polymorphism;

import java.util.ArrayList;
import java.util.List;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Track;

public class TestPolymorphism {
    public static void main(String[] args) {
        List<Media> media = new ArrayList<Media>();

        CompactDisc cd = new CompactDisc("Hybrid Theory", "Rock", "Don Gilmore", "Linkin Park", 15.50f);
        cd.addTrack(new Track("Papercut", 3));
        cd.addTrack(new Track("In the End", 4));

        DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);

        Book book = new Book("Clean Code", "Programming", 32.00f);
        book.addAuthor("Robert C. Martin");

        media.add(cd);
        media.add(dvd);
        media.add(book);

        for (Media m : media) {
            System.out.println(m.toString());
        }
    }
}
