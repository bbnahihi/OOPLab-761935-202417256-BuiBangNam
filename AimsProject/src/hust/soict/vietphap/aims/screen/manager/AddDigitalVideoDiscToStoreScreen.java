package hust.soict.vietphap.aims.screen.manager;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import hust.soict.vietphap.aims.media.DigitalVideoDisc;
import hust.soict.vietphap.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store);
        setTitle("Add DVD");
    }

    @Override
    JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(6, 2, 2, 2));

        center.add(new JLabel("Title: "));
        JTextField tfTitle = new JTextField(10);
        center.add(tfTitle);

        center.add(new JLabel("Category: "));
        JTextField tfCategory = new JTextField(10);
        center.add(tfCategory);

        center.add(new JLabel("Director: "));
        JTextField tfDirector = new JTextField(10);
        center.add(tfDirector);

        center.add(new JLabel("Length: "));
        JTextField tfLength = new JTextField(10);
        center.add(tfLength);

        center.add(new JLabel("Cost: "));
        JTextField tfCost = new JTextField(10);
        center.add(tfCost);

        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(e -> {
            DigitalVideoDisc dvd = new DigitalVideoDisc(tfTitle.getText(), tfCategory.getText(), tfDirector.getText(), Integer.parseInt(tfLength.getText()), Float.parseFloat(tfCost.getText()));
            store.addMedia(dvd);
            tfTitle.setText("");
            tfCategory.setText("");
            tfDirector.setText("");
            tfLength.setText("");
            tfCost.setText("");
        });
        center.add(btnAdd);

        return center;
    }
}