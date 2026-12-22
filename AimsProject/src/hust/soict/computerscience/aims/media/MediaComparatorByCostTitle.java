package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        return Comparator.comparingDouble(Media::getCost).reversed()
                .thenComparing(Media::getTitle, Comparator.nullsLast(String::compareToIgnoreCase)).compare(m1, m2);
    }
}
