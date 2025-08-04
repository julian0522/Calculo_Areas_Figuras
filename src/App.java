import Model.Circle;
import Model.Figure;
import Model.Rectangle;
import Model.Triangle;

public class App {
    public static void main(String[] args) throws Exception {
        var circle = new Circle("Red", 5.0 );
        var rectangle = new Rectangle("Blue", 12.0, 13.0);
        var triangle = new Triangle("Black", 35.0, 40.0);

        // Informacion del circulo
        System.out.println("--------Information Circle ---------------");
        System.out.println(circle.getColor());
        System.out.printf("Radio: %.1f %n", circle.getRadio());
        System.out.printf("El area del Circulo es: %.2f %n", circle.calculateArea());

        // Informacion del Rectangulo
        System.out.println("--------Information Rectangle ---------------");
        System.out.println(rectangle.getColor());
        System.out.printf("Base: %.1f %n",rectangle.getBase());
        System.out.printf("Altura: %.1f %n", rectangle.getHeight());
        System.out.printf("El area del Rectangulo es: %.2f %n", rectangle.calculateArea());

        // Informacion del Triangulo
        System.out.println("--------Information Triangle ---------------");
        System.out.println(triangle.getColor());
        System.out.printf("Base: %.1f %n",triangle.getBase());
        System.out.printf("Altura: %.1f %n", triangle.getHeight());
        System.out.printf("El area del Triangulo es: %.2f %n", triangle.calculateArea());
        
        // Demostracioon del Polimorfismo
        Figure figure1 = circle;
        Figure figure2 = rectangle;
        Figure figure3 = triangle;

        System.out.println("--------- Demostracion Polimorfismo ------------");
        System.out.printf("El area del Circulo es: %.2f %n", figure1.calculateArea());
        System.out.printf("El area del Rectangulo es: %.2f %n", figure2.calculateArea());
        System.out.printf("El area del Triangulo es: %.2f %n", figure3.calculateArea());
    }
}
