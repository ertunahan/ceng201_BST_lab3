public class LaptopWarehouse {
    Laptop root;
    public LaptopWarehouse(){
        this.root = null;
    }

    public void addLaptop(String modelName, int price){
        Laptop newLaptop = new Laptop(price,modelName);
        if(root==null){
            root = newLaptop;
        }
        else{
            Laptop current = root;
            while(current != null) {
                if (price < current.price) {
                    if(current.childLeft==null){
                        current.childLeft = newLaptop;
                        break;
                    }
                    current = current.childLeft;
                } else {
                    if(current.childRight==null){
                        current.childRight = newLaptop;
                        break;
                    }
                    current = current.childRight;
                }
            }
        }
    }

    public boolean hasLaptop(int price){
        Laptop current = root;
        System.out.println(price+" degerinde laptop araniyor...");
        while(current != null) {
            if (current.price == price) {
                System.out.println("Laptop bulundu! :: " + current.modelName +" ("+ current.price+")");
                return true;
            } else if (price > current.price) {

                current = current.childRight;
            } else {

                current = current.childLeft;
            }

        }
        System.out.println(price+ " degerinde laptop bulunamadi...");
        return false;
    }

    public void printStock(Laptop laptop){
        if (laptop==null){
            return;
        }else{
            printStock(laptop.childLeft);
            System.out.print(laptop.modelName+"("+laptop.price+")"+"->");
            printStock(laptop.childRight);
        }

    }
    public void pre_printStock(Laptop laptop){
        if (laptop==null) {
            return;
        }else{
            System.out.print(laptop.modelName+"("+laptop.price+")"+"->");
            pre_printStock(laptop.childLeft);
            pre_printStock(laptop.childRight);
        }

    }
    public void post_printStock(Laptop laptop){
        if (laptop==null){
            return;
        }else{
            post_printStock(laptop.childLeft);
            post_printStock(laptop.childRight);
            System.out.print(laptop.modelName+"("+laptop.price+")"+"->");
        }

    }
}