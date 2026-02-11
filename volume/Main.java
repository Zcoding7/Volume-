abstract class Shape {
    public abstract double getVolume();
}

class Cube extends Shape {
    private double side;
    public Cube(double s) { side = s; }
    public double getVolume() { return side * side * side; }
}

class Cuboid extends Shape {
    private double l, w, h;
    public Cuboid(double l, double w, double h) { this.l = l; this.w = w; this.h = h; }
    public double getVolume() { return l * w * h; }
}

class Cylinder extends Shape {
    private double r, h;
    public Cylinder(double r, double h) { this.r = r; this.h = h; }
    public double getVolume() { return Math.PI * r * r * h; }
}

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Cube(5),
            new Cuboid(4, 3, 2.5),
            new Cylinder(3, 7)
        };
        
        for (Shape s : shapes) {
            System.out.printf("Volume: %.2f%n", s.getVolume());
        }
    }
}