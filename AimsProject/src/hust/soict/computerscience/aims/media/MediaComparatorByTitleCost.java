package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByTitleCost implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        return Comparator.comparing(Media::getTitle, Comparator.nullsLast(String::compareToIgnoreCase))
                .thenComparing(Comparator.comparingDouble(Media::getCost).reversed()).compare(m1, m2);
    }
}
