
//父类继承类型题


//抽象父类
abstract class Shape {
    protected String color;
    static int totalShapes;
    public Shape() {
        color = "red";
        totalShapes++;
    }

    public void displayInfo() {
        System.out.println("形状的Color: " + color);
        System.out.println("形状的Total Shapes: " + totalShapes);
    }

    public abstract void calculateArea();
}

//圆的基本属性
 class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        this.color = color;
        this.radius = radius;
    }

    public void displayInfo() {
        System.out.println("圆的Color: " + color);
        System.out.println("圆的Radius: " + radius);
        final double PI = 3.14;
        double area = PI * radius * radius;
        System.out.println("Area: " + area);
    }

    public void calculateArea() {
        final double PI = 3.14;
        final double zhouchang = PI * radius * 2;
        System.out.println("周长是: " + zhouchang);
    }
}

//四边形的基本属性
class Rectangle extends Shape {
    private double width;
    private double height;
    private double area;

   public Rectangle(String color, double width, double height) {
       this.color = color;
       this.width = width;
       this.height = height;
       this.area = width * height;
   }

    public void calculateArea() {
        System.out.println("矩形面积: " + area);
    }

   public void displayInfo() {
       System.out.println("四边形Color: " + color);
       System.out.println("四边形面积: " + area);
   }

   public void isSquare() {
       if (width == height) {
           System.out.println("是正方形");
       } else {
           System.out.println("不是正方形");
       }
   }
}

public class demo1 {
    public static void main(String[] args) {
        Shape circle = new Circle("蓝色", 5.0);
        Shape rectangle = new Rectangle("白色", 4.0, 6.0);

        System.out.println("=== 测试圆形 ===");
        circle.displayInfo();
        circle.calculateArea();

        System.out.println("\n=== 测试矩形 ===");
        rectangle.displayInfo();
        rectangle.calculateArea();

        System.out.println("\n=== 总图形数量 ===");
        System.out.println("Total Shapes: " + Shape.totalShapes);

        Rectangle rect = (Rectangle) rectangle;
        rect.isSquare();
    }
}
