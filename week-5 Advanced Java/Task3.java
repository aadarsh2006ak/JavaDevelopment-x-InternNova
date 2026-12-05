/**
 * Week 5 - Task 3: Abstract Classes — Shape Calculator (20 Marks)
 *
 * Objective: Create an abstract class 'Shape' containing an abstract method
 * calculateArea() and a normal concrete method displayMessage(). Extend it
 * in Circle and Rectangle classes and display their calculated areas.
 *
 * Explanation of Abstract Classes:
 * 1. An abstract class (declared with 'abstract') cannot be instantiated directly;
 *    it serves as a partial blueprint for subclasses.
 * 2. It can contain both abstract methods (without a body) and concrete/normal methods
 *    (with a full implementation).
 * 3. Child classes use 'extends' and must provide concrete implementations for all
 *    inherited abstract methods.
 * 4. Abstract classes are ideal when closely related classes share common state or logic
 *    while differing in specific computations.
 */
public class Task3 {

    // Abstract parent class
    static abstract class Shape {
        protected String shapeName;

        public Shape(String shapeName) {
            this.shapeName = shapeName;
        }

        // Abstract method (must be implemented by subclasses)
        public abstract double calculateArea();

        // Normal (concrete) method inside the abstract class
        public void displayMessage() {
            System.out.println("Calculating area for shape: " + shapeName);
        }
    }

    // Child Class 1: Circle
    static class Circle extends Shape {
        private double radius;

        public Circle(double radius) {
            super("Circle");
            this.radius = radius;
        }

        @Override
        public double calculateArea() {
            return Math.PI * radius * radius;
        }

        public double getRadius() {
            return radius;
        }
    }

    // Child Class 2: Rectangle
    static class Rectangle extends Shape {
        private double length;
        private double width;

        public Rectangle(double length, double width) {
            super("Rectangle");
            this.length = length;
            this.width = width;
        }

        @Override
        public double calculateArea() {
            return length * width;
        }

        public double getLength() {
            return length;
        }

        public double getWidth() {
            return width;
        }
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("      TASK 3: ABSTRACT CLASSES - SHAPE AREA       ");
        System.out.println("==================================================");

        Circle circle = new Circle(7.0);
        circle.displayMessage();
        System.out.printf("Radius          : %.2f units%n", circle.getRadius());
        System.out.printf("Calculated Area : %.2f sq. units%n", circle.calculateArea());

        System.out.println("--------------------------------------------------");

        Rectangle rectangle = new Rectangle(12.5, 8.0);
        rectangle.displayMessage();
        System.out.printf("Dimensions      : %.2f x %.2f units%n", rectangle.getLength(), rectangle.getWidth());
        System.out.printf("Calculated Area : %.2f sq. units%n", rectangle.calculateArea());

        System.out.println("==================================================");
    }
}
