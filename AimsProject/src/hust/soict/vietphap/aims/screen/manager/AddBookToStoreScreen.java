package hust.soict.vietphap.aims.screen.manager;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import hust.soict.vietphap.aims.media.Book;
import hust.soict.vietphap.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    public AddBookToStoreScreen(Store store) {
        super(store);
        setTitle("Add Book");
    }

    @Override
    JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(4, 2, 2, 2));

        center.add(new JLabel("Title: "));
        JTextField tfTitle = new JTextField(10);
        center.add(tfTitle);

        center.add(new JLabel("Category: "));
        JTextField tfCategory = new JTextField(10);
        center.add(tfCategory);

        center.add(new JLabel("Cost: "));
        JTextField tfCost = new JTextField(10);
        center.add(tfCost);

        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(e -> {
            Book book = new Book();
            book.setTitle(tfTitle.getText());
            book.setCategory(tfCategory.getText());
            book.setCost(Float.parseFloat(tfCost.getText()));
            store.addMedia(book);
            tfTitle.setText("");
            tfCategory.setText("");
            tfCost.setText("");
        });
        center.add(btnAdd);

        return center;
    }
}