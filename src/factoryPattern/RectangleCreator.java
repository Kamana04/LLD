package factoryPattern;

public class RectangleCreator extends ShapeFactoryMethod {

    @Override
    public Shape createShape() {
        return new Rectangle();
    }
}
