class Mobile {
    private String brand;
    private double price;

    public void setDetails(String b, double p) {
        brand = b; price = p;
    }

    public String getBrand() { return brand; }
    public double getPrice() { return price; }
}

class Smartphone extends Mobile {
    private int ram, storage;

    public void setSpecs(int ram, int storage) {
        this.ram = ram; this.storage = storage;
    }

    public void display() {
        System.out.println(getBrand() + " " + getPrice() + " " + ram + "GB " + storage + "GB");
    }
}
public class Mobile1 {
    public static void main(String[] args) {

        Smartphone s = new Smartphone();

        s.setDetails("Samsung", 25000);
        s.setSpecs(8, 128);

        s.display();
    }
}
