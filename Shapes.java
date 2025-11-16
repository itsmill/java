class Shape 
{
void show()
{
System.out.println("This is Shape");
}
}
class Rectangle extends Shape
{
void dis1()
{
System.out.println("This is rectangular shape");
}
}
class Square extends Rectangle
{
void dis2()
{
System.out.println("Square is a rectangle");
}
}
class Circle extends Shape 
{
void dis3()
{
System.out.println("This is circular shape");
}
}
class Shapes{
public static void main(String args[])
{
 Square obj = new Square();
        obj.show();
        obj.dis1();
        obj.dis2();
        Circle obj1 = new Circle();
        obj1.show();
        obj1.dis3();
    }
}