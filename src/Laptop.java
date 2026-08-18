public class Laptop {
    int price;
    String modelName;
    Laptop childLeft;
    Laptop childRight;
    public Laptop(int price, String modelName){
        this.childLeft = null;
        this.childRight = null;
        this.price = price;
        this.modelName = modelName;
    }

}
