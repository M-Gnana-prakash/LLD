package SOLID;

// Open For Extension, Close For Modification
abstract class Shape1 {
    abstract void calculateArea();
}

class Circle extends Shape1 {
    @Override
    void calculateArea() {
        // Circle Area Calculation
    }
}

class Square extends Shape1 {
    @Override
    void calculateArea() {
        // Square Area Calculation
    }
}

class Triangle extends Shape1 {
    @Override
    void calculateArea() {
        // Triangle Area Calculation
    }
}

public class OCPWithoutViolation {
    public static void main(String[] args) {
        Shape1 circle = new Circle();
        Shape1 square = new Square();
        Shape1 triangle = new Triangle();

        circle.calculateArea();
        square.calculateArea();
        triangle.calculateArea();
    }
}
