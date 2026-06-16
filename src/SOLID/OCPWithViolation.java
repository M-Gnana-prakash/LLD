package SOLID;

class Shape {
    String shape;

    public void calculateArea() {
        if (shape.equals("circle")) {
            // circle area calculation
        } else if (shape.equals("square")) {
            // square area calculation
        }
        // Adding Triangle needs modification
    }
}

public class OCPWithViolation {
    public static void main(String[] args) {
        Shape shape = new Shape();
        shape.shape = "circle";

        shape.calculateArea();
    }

}
