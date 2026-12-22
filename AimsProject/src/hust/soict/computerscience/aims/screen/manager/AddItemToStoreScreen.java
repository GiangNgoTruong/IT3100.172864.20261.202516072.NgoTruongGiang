package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.store.Store;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AddItemToStoreScreen extends JFrame {
    private final Store store;
    private final String type;
    private final Runnable onAdded;

    public AddItemToStoreScreen(Store store, String type, Runnable onAdded) {
        this.store = store;
        this.type = type;
        this.onAdded = onAdded;
        setTitle("Add " + type + " to Store");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        add(createMenuBar(), BorderLayout.NORTH);
        add(createForm(), BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createMenuBar() {
        JPanel panel = new JPanel(new BorderLayout());
        JButton view = new JButton("View Store");
        view.addActionListener(e -> dispose());
        panel.add(view, BorderLayout.WEST);
        return panel;
    }

    private JPanel createForm() {
        String[] labels = type.equals("Book")
                ? new String[] {"Title", "Category", "Cost", "Authors (comma separated)"}
                : new String[] {"Title", "Category", "Cost", "Director", type.equals("CD") ? "Artist" : "Length"};
        JPanel fields = new JPanel(new GridLayout(labels.length + 1, 2, 6, 6));
        JTextField[] inputs = new JTextField[labels.length];
        for (int i = 0; i < labels.length; i++) {
            fields.add(new JLabel(labels[i]));
            inputs[i] = new JTextField(20);
            fields.add(inputs[i]);
        }
        JButton add = new JButton("Add to Store");
        add.addActionListener(e -> addMedia(inputs));
        fields.add(new JLabel());
        fields.add(add);
        return fields;
    }

    private void addMedia(JTextField[] inputs) {
        try {
            String title = inputs[0].getText().trim();
            String category = inputs[1].getText().trim();
            float cost = Float.parseFloat(inputs[2].getText().trim());
            if (type.equals("Book")) {
                Book book = new Book(title, category, cost);
                for (String author : inputs[3].getText().split(",")) {
                    if (!author.trim().isEmpty()) book.addAuthor(author.trim());
                }
                store.addMedia(book);
            } else if (type.equals("CD")) {
                store.addMedia(new CompactDisc(title, category, inputs[3].getText().trim(), inputs[4].getText().trim(), cost));
            } else {
                int length = Integer.parseInt(inputs[4].getText().trim());
                store.addMedia(new DigitalVideoDisc(title, category, inputs[3].getText().trim(), length, cost));
            }
            onAdded.run();
            dispose();
        } catch (NumberFormatException exception) {
            JOptionPane.showMessageDialog(this, "Cost and length must be valid numbers.", "Invalid input", JOptionPane.ERROR_MESSAGE);
        }
    }
}
