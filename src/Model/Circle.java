package Model;

public class Circle extends Figure{
    private Double radio;

    public Circle(String color, Double radio) {
        super(color);
        this.radio = radio;
    }

    public Double getRadio() {
        return radio;
    }

    @Override
    public Double calculateArea() {
        var area = Math.PI * Math.pow(radio, 2);
        return area;
    }
}
