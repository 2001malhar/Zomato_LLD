public class User {
    private String id;
    private String username;
    private String address;
    private Cart cart;

    public User(String id, String username, String address) {
        this.id = id;
        this.username = username;
        this.address = address;
        this.cart = new Cart();
    }

    public User(int i, String username2, String address2) {
        //TODO Auto-generated constructor stub
    }

    public Cart getCart() { return cart; }
    public String getName() { return username; }
    public String getAddress() { return address; }
    public String getId() { return id; }

}
