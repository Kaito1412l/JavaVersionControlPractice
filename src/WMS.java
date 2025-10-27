public class WMS {
    public static void main(String[] args) {
        Warehouse wh = new Warehouse("Central Warehouse", "Downtown");
        wh.addItem("Laptop", 15, 12000000);
        wh.addItem("Keyboard", 50, 250000);
        wh.addItem("Mouse", 40, 175000);


        wh.displayInventory();
        wh.shipItem("Keyboard", 10);
        wh.receiveItem("Laptop", 5);
        wh.calculateInventoryValue();
    }
}

class Warehouse {
    private String name;
    private String location;
    private Inventory inventory; // dapat di-extract sebagai kelas terpisah

    public Warehouse(String name, String location) {
        this.setName(name);
        this.setLocation(location);
        this.setInventory(new Inventory());
    }

    public void addItem(String itemName, int qty, double price) {
        getInventory().addItem(itemName, qty, price);
    }

    public void receiveItem(String itemName, int qty) {
        // Refactor candidate: Extract Method -> updateStock(itemName, qty)
        System.out.println("Receiving " + qty + " units of " + itemName);
        getInventory().updateStock(itemName, qty);
    }

    public void shipItem(String itemName, int qty) {
        // Refactor candidate: Extract Delegate -> ShippingService
        System.out.println("Shipping " + qty + " units of " + itemName);
        getInventory().updateStock(itemName, -qty);
    }

    public void displayInventory() {
        System.out.println("\nWarehouse: " + getName() + " (" + getLocation() + ")");
        getInventory().displayItems();
    }

    public void calculateInventoryValue() {
        System.out.println("Total Inventory Value: Rp " + getInventory().calculateTotalValue());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
}

class Item {
    private String name;
    private int quantity;
    private double price;

    public Item(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getName() { return name; }

    public void changeQuantity(int delta) {
        this.quantity += delta;
    }

    public double getTotalValue() {
        return price * quantity;
    }

    public void displayInfo() {
        System.out.println(name + " - Qty : " + quantity + " | Price: Rp " + price);
    }
}