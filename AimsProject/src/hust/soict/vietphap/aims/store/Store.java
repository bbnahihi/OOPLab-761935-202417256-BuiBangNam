package hust.soict.vietphap.aims.store;

import java.util.ArrayList;
import hust.soict.vietphap.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public void addMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
        }
    }

    public void removeMedia(Media media) {
        itemsInStore.remove(media);
    }
    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }
}

