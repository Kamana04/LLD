package factoryPattern;

public class SquareCreator extends ShapeFactoryMethod {

    @Override
    public Shape createShape() {
        return new Square();
    }
}
