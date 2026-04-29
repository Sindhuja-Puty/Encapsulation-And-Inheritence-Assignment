class Product{
    private String name;
    private double price;
    public void setDetails(String name , double price){
        this.name = name;
        this.price = price;
    }
    public double getPrice(){
        return price;
    }
}
class discountedProduct extends Product{
    private double discount;
    public void setDiscount(double discount){
        this.discount = discount;
    }
    public double finalPrice(){
        return getPrice() - (getPrice() * discount / 100);
    }
}
public class Product1{
    public static void main(String[] args) {
        discountedProduct p = new discountedProduct();

        p.setDetails("Laptop", 50000);
        p.setDiscount(10);

        System.out.println("Original Price :- " +p.getPrice());
        System.out.println("Final Price after Discount :- " +p.finalPrice());
    }
}
