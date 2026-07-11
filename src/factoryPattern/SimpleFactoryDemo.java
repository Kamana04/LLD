package factoryPattern;

public class SimpleFactoryDemo {
    public static void main(String[] args) {
        System.out.println("-------Simple Factory Demo-------");

        //set the type you want
        ShapeType shapeType = ShapeType.SQUARE;
        //get the shape
        Shape shape = ShapeFactory.createShapeInstance(shapeType);
        shape.draw();
        shape.computeArea();
    }
}
