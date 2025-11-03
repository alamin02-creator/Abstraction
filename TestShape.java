
package Abstraction;


abstract class Shape {
    abstract double calculateArea();
    abstract double calculatePerimeter();
}
class Circle extends Shape{
    double radius;
    
    Circle(double radius){
        this.radius = radius;
    }
    @Override
    double calculateArea(){
    
    double Area = Math.PI*radius*radius;
    System.out.println("Area of circle: "+Area);
    return Area;
}
    @Override
    double calculatePerimeter(){
    double Perimeter = 2*Math.PI*radius;
    System.out.println("Perimeter of circle: "+Perimeter);  
    return Perimeter;
}
}
 class Triangle extends Shape{
    double sideA,sideB,sideC;
    Triangle(double sideA,double sideB,double sideC){
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }
    @Override
    double calculateArea(){
    double s = (sideA + sideB + sideC) / 2;
    double area = Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    System.out.println("Area of triangla: "+area);
    return area;
    } 
    @Override
    double calculatePerimeter(){
        double perimeter = sideA + sideB + sideC;
        System.out.println("Perimeter of a triangle: "+perimeter);
        return perimeter;
    }
}

public class TestShape{
    public static void main(String[] args){
        Shape circle = new Circle(5.0);
        circle.calculateArea();
        circle.calculatePerimeter();
        
        Shape triangle = new Triangle(5.0,8.0,10.0);
        triangle.calculateArea();
        triangle.calculatePerimeter();
    }
}
