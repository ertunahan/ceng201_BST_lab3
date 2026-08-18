public class Main {
    public static void main(String[] args) {
        LaptopWarehouse warehouse = new LaptopWarehouse();
        warehouse.addLaptop("ASUS TUF", 3000);
        warehouse.addLaptop("Casper Excalibur", 3500);
        warehouse.addLaptop("Apple Macbook", 2000);
        warehouse.addLaptop("HP Notebook", 2500);
        warehouse.addLaptop("MSI Gaming Laptop", 4000);
        boolean exist = warehouse.hasLaptop(4000);
        warehouse.printStock(warehouse.root);
        System.out.println(" ");
        warehouse.pre_printStock(warehouse.root);
        System.out.println(" ");
        warehouse.post_printStock(warehouse.root);
    }
}