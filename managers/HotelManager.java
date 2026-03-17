import java.util.ArrayList;
import java.util.List;

public class HotelManager {

    private static HotelManager instance;
    private List<Hotel> hotels;
    private HotelManager() {
        this.hotels = new ArrayList<>();
    }
    public static HotelManager getInstance() {
        if (instance == null) {
            instance = new HotelManager();
        }
        return instance;
    }
    public void addHotel(Hotel hotel) {
        hotels.add(hotel);
    }
    public List<Hotel> getHotels() {
        return hotels;
    }

    
}
