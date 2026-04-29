class Shape {
    public double area() { return 0; }
}

class Circle extends Shape {
    private double r;

    public void setRadius(double r) { this.r = r; }

    @Override
    public double area() {
        return Math.PI * r * r;
    }
}

class Rectangle extends Shape {
    private double l, b;

    public void setDimensions(double l, double b) {
        this.l = l; this.b = b;
    }

    @Override
    public double area() {
        return l * b;
    }
}
public class Shape1 {
    public static void main(String[] args) {

        
        Circle c = new Circle();
        c.setRadius(5);
        System.out.println("Circle Area: " + c.area());

        
        Rectangle r = new Rectangle();
        r.setDimensions(4, 6);
        System.out.println("Rectangle Area: " + r.area());
    }
}
