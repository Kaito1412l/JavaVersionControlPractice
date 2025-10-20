public interface I_Inventory {
    void addItem(String name, int qty, double price);

    void updateStock(String name, int qtyChange);

    void displayItems();

    double calculateTotalValue();
}
