package hust.soict.computerscience.aims.media;

import java.util.Comparator;
import java.util.Objects;

public abstract class Media {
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
        return Objects.equals(this.title, other.title);
    }
}
