package Task_3;

public class Item {
    String code;
    String name;
    double price;
    int quantity;

    Item(String code, String name, double price, int quantity) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return code + " | " + name + " | Price: "
                + price + " | Quantity: " + quantity;
    }

}
