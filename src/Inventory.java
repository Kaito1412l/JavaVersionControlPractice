class Inventory implements I_Inventory {
    private Item[] items;
    private int count;

    public Inventory() {
        items = new Item[100]; // static array → bisa direfactor ke List<after.model.Item>
        count = 0;
    }

    @Override
    public void addItem(String name, int qty, double price) {
        items[count++] = new Item(name, qty, price);
    }

    @Override
    public void updateStock(String name, int qtyChange) {
        for (int i = 0; i < count; i++) {
            if (items[i].getName().equals(name)) {
                items[i].changeQuantity(qtyChange);
            }
        }
    }

    @Override
    public void displayItems() {
        System.out.println("=== Inventory List ===");
        for (int i = 0; i < count; i++) {
            items[i].displayInfo();
        }
    }

    @Override
    public double calculateTotalValue() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total = getTotal(total, i);
        }
        return total;
    }

    private double getTotal(double total, int i) {
        total += items[i].getTotalValue();
        return total;
    }
}
