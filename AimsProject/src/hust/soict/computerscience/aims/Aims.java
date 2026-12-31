package hust.soict.computerscience.aims;

import java.util.Scanner;
import hust.soict.computerscience.aims.exception.PlayerException;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;
import hust.soict.computerscience.aims.screen.manager.StoreManagerScreen;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initStore();

        while (true) {
            showMenu();
            int choice = readInt();
            switch (choice) {
                case 1:
                    viewStore();
                    break;
                case 2:
                    updateStore();
                    break;
                case 3:
                    seeCurrentCart();
                    break;
                case 4:
                    javax.swing.SwingUtilities.invokeLater(() -> new StoreManagerScreen(store));
                    break;
                case 0:
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void initStore() {
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladin", "Animation", 18.99f));

        CompactDisc cd = new CompactDisc("Hybrid Theory", "Rock", "Don Gilmore", "Linkin Park", 15.50f);
        cd.addTrack(new Track("Papercut", 3));
        cd.addTrack(new Track("In the End", 4));
        store.addMedia(cd);

        Book book = new Book("Clean Code", "Programming", 32.00f);
        book.addAuthor("Robert C. Martin");
        store.addMedia(book);
    }

    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("4. Open store manager screen");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
    }

    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static void viewStore() {
        while (true) {
            store.print();
            storeMenu();
            int choice = readInt();
            switch (choice) {
                case 1:
                    seeMediaDetails();
                    break;
                case 2:
                    addMediaToCartFromStore();
                    break;
                case 3:
                    playMediaInStore();
                    break;
                case 4:
                    seeCurrentCart();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void seeMediaDetails() {
        System.out.print("Enter media title: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media not found in store.");
            return;
        }
        System.out.println(media.toString());
        boolean playable = media instanceof Playable;
        while (true) {
            if (playable) {
                mediaDetailsMenu();
            } else {
                System.out.println("Options: ");
                System.out.println("--------------------------------");
                System.out.println("1. Add to cart");
                System.out.println("0. Back");
                System.out.println("--------------------------------");
                System.out.println("Please choose a number: 0-1");
            }
            int choice = readInt();
            if (choice == 1) {
                addToCartAndReport(media);
            } else if (choice == 2 && playable) {
                playSafely((Playable) media);
            } else if (choice == 0) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void addMediaToCartFromStore() {
        System.out.print("Enter media title: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media not found in store.");
            return;
        }
        addToCartAndReport(media);
    }

    private static void addToCartAndReport(Media media) {
        cart.addMedia(media);
        if (media instanceof DigitalVideoDisc) {
            System.out.println("Number of DVDs in current cart: " + cart.countDVDs());
        }
    }

    private static void playMediaInStore() {
        System.out.print("Enter media title: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media not found in store.");
            return;
        }
        if (media instanceof Playable) {
            playSafely((Playable) media);
        } else {
            System.out.println("This media cannot be played.");
        }
    }

    private static void updateStore() {
        while (true) {
            System.out.println("Update store:");
            System.out.println("1. Add a media");
            System.out.println("2. Remove a media");
            System.out.println("0. Back");
            System.out.println("Please choose a number: 0-1-2");
            int choice = readInt();
            switch (choice) {
                case 1:
                    addMediaToStore();
                    break;
                case 2:
                    System.out.print("Enter media title to remove: ");
                    String title = scanner.nextLine().trim();
                    Media media = store.findByTitle(title);
                    if (media == null) {
                        System.out.println("Media not found in store.");
                    } else {
                        store.removeMedia(media);
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addMediaToStore() {
        System.out.println("Choose media type:");
        System.out.println("1. DVD");
        System.out.println("2. CD");
        System.out.println("3. Book");
        int type = readInt();

        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter category: ");
        String category = scanner.nextLine().trim();
        System.out.print("Enter cost: ");
        float cost = readFloat();

        if (type == 1) {
            System.out.print("Enter director: ");
            String director = scanner.nextLine().trim();
            System.out.print("Enter length: ");
            int length = readInt();
            store.addMedia(new DigitalVideoDisc(title, category, director, length, cost));
        } else if (type == 2) {
            System.out.print("Enter director: ");
            String director = scanner.nextLine().trim();
            System.out.print("Enter artist: ");
            String artist = scanner.nextLine().trim();
            CompactDisc cd = new CompactDisc(title, category, director, artist, cost);
            System.out.print("Enter number of tracks: ");
            int numTracks = readInt();
            for (int i = 0; i < numTracks; i++) {
                System.out.print("Enter track " + (i + 1) + " title: ");
                String trackTitle = scanner.nextLine().trim();
                System.out.print("Enter track " + (i + 1) + " length: ");
                int trackLength = readInt();
                cd.addTrack(new Track(trackTitle, trackLength));
            }
            store.addMedia(cd);
        } else if (type == 3) {
            Book book = new Book(title, category, cost);
            System.out.print("Enter number of authors: ");
            int numAuthors = readInt();
            for (int i = 0; i < numAuthors; i++) {
                System.out.print("Enter author " + (i + 1) + ": ");
                book.addAuthor(scanner.nextLine().trim());
            }
            store.addMedia(book);
        } else {
            System.out.println("Invalid media type.");
        }
    }

    private static void seeCurrentCart() {
        while (true) {
            cart.print();
            cartMenu();
            int choice = readInt();
            switch (choice) {
                case 1:
                    filterCart();
                    break;
                case 2:
                    sortCart();
                    break;
                case 3:
                    System.out.print("Enter media title to remove: ");
                    String removeTitle = scanner.nextLine().trim();
                    Media toRemove = cart.findByTitle(removeTitle);
                    if (toRemove == null) {
                        System.out.println("Media not found in cart.");
                    } else {
                        cart.removeMedia(toRemove);
                    }
                    break;
                case 4:
                    System.out.print("Enter media title to play: ");
                    String playTitle = scanner.nextLine().trim();
                    Media toPlay = cart.findByTitle(playTitle);
                    if (toPlay == null) {
                        System.out.println("Media not found in cart.");
                    } else if (toPlay instanceof Playable) {
                        playSafely((Playable) toPlay);
                    } else {
                        System.out.println("This media cannot be played.");
                    }
                    break;
                case 5:
                    System.out.println("An order is created.");
                    cart.clear();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void filterCart() {
        System.out.println("Filter by:");
        System.out.println("1. ID");
        System.out.println("2. Title");
        int choice = readInt();
        if (choice == 1) {
            System.out.print("Enter ID: ");
            int id = readInt();
            cart.searchById(id);
        } else if (choice == 2) {
            System.out.print("Enter title: ");
            String title = scanner.nextLine().trim();
            cart.searchByTitle(title);
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private static void sortCart() {
        System.out.println("Sort by:");
        System.out.println("1. Title");
        System.out.println("2. Cost");
        int choice = readInt();
        if (choice == 1) {
            cart.sortByTitle();
        } else if (choice == 2) {
            cart.sortByCost();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private static void playSafely(Playable media) {
        try {
            media.play();
        } catch (PlayerException exception) {
            System.err.println(exception.getMessage());
        }
    }

    private static int readInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private static float readFloat() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Float.parseFloat(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
