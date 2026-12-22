package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

public class StoreManagerScreen extends JFrame {
    private final Store store;

    public StoreManagerScreen(Store store) {
        this.store = store;
        setTitle("Store Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(createNorth(), BorderLayout.NORTH);
        add(createCenter(), BorderLayout.CENTER);
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar());
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel title = new JLabel("AIMS Store Manager");
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 40));
        title.setForeground(Color.CYAN.darker());
        header.add(title);
        north.add(header);
        return north;
    }

    private JMenuBar createMenuBar() {
        JMenu options = new JMenu("Options");
        JMenuItem view = new JMenuItem("View store");
        view.addActionListener(e -> refresh());
        options.add(view);
        JMenu update = new JMenu("Update Store");
        addScreenItem(update, "Add Book", "Book");
        addScreenItem(update, "Add CD", "CD");
        addScreenItem(update, "Add DVD", "DVD");
        options.add(update);
        JMenuBar bar = new JMenuBar();
        bar.add(options);
        return bar;
    }

    private void addScreenItem(JMenu menu, String label, String type) {
        JMenuItem item = new JMenuItem(label);
        item.addActionListener(e -> new AddItemToStoreScreen(store, type, this::refresh));
        menu.add(item);
    }

    private JPanel createCenter() {
        JPanel center = new JPanel(new GridLayout(0, 3, 4, 4));
        ArrayList<Media> items = store.getItemsInStore();
        for (Media media : items) {
            center.add(new MediaStore(media));
        }
        return center;
    }

    private void refresh() {
        Container content = getContentPane();
        content.removeAll();
        content.setLayout(new BorderLayout());
        content.add(createNorth(), BorderLayout.NORTH);
        content.add(createCenter(), BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }
}
