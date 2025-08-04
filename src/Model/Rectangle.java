package Model;

public class Rectangle extends Figure{
    private Double base;
    private Double height;
    
    public Rectangle(String color, Double base, Double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    public Double getBase() {
        return base;
    }

    public Double getHeight() {
        return height;
    }

    @Override
    public Double calculateArea() {
        var area = base * height;
        return area;
    }
}
