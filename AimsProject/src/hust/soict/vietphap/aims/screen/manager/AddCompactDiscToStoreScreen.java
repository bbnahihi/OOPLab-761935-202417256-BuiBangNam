package hust.soict.vietphap.aims.screen.manager;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import hust.soict.vietphap.aims.media.CompactDisc;
import hust.soict.vietphap.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    public AddCompactDiscToStoreScreen(Store store) {
        super(store);
        setTitle("Add CD");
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
            CompactDisc cd = new CompactDisc();
            cd.setTitle(tfTitle.getText());
            cd.setCategory(tfCategory.getText());
            cd.setCost(Float.parseFloat(tfCost.getText()));
            store.addMedia(cd);
            tfTitle.setText("");
            tfCategory.setText("");
            tfCost.setText("");
        });
        center.add(btnAdd);

        return center;
    }
}