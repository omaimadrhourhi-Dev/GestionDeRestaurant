import java.util.ArrayList;

public class Category {
    private String name;
    private ArrayList<MenuItem> items = new ArrayList<>();

    public Category(String name) {
        this.name = name;
    }

    public void addItem(String itemName, double price) {
        items.add(new MenuItem(itemName, price));
    }

    public String getName() { return name; }
    public ArrayList<MenuItem> getItems() { return items; }
}
