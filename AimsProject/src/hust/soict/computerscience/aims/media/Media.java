package hust.soict.computerscience.aims.media;

import java.util.Comparator;
import java.util.Objects;

public abstract class Media implements Comparable<Media> {
    private static int nbMedia = 0;
    private int id;
    private String title;
    private String category;
    private float cost;

    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    public Media() {
        this(null);
    }

    public Media(String title) {
        this(title, null, 0.0f);
    }

    public Media(String title, String category, float cost) {
        this(++nbMedia, title, category, cost);
    }

    public Media(int id, String title, String category, float cost) {
        if (!Float.isFinite(cost) || cost < 0) {
            throw new IllegalArgumentException("Cost must be a finite non-negative number");
        }
        this.id = id;
        if (id > nbMedia) {
            nbMedia = id;
        }
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public float getCost() {
        return cost;
    }

    public boolean isMatch(String title) {
        return this.title != null && title != null && this.title.toLowerCase().contains(title.toLowerCase());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Media)) {
            return false;
        }
        Media other = (Media) o;
        return Objects.equals(this.title, other.title) && Float.compare(cost, other.cost) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, cost);
    }

    @Override
    public int compareTo(Media other) {
        Objects.requireNonNull(other);
        int comparison = Objects.compare(title, other.title, java.util.Comparator.nullsFirst(String::compareTo));
        return comparison != 0 ? comparison : Float.compare(cost, other.cost);
    }
}
