import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private int id;
    private String name;
    private String location;
    private List<Item> menu;

    public Hotel(int id, String name, String location, List<Item> menu) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.menu = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public List<Item> getMenu() { return menu; }

    public void addItemToMenu(Item item) {
        this.menu.add(item);
    }
    
}
