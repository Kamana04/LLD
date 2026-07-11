package factoryPattern;

public class CircleCreator extends ShapeFactoryMethod {

    @Override
    public Shape createShape() {
        return new Circle();
    }
}
