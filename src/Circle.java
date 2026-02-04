public class Circle {
    private double radius;
    private int x;//x center of the circle
    private int y;// y centerof the circle

    public Circle()
    {
        radius = 1.0;
    }
    public void Circle(double irad)
    {
       radius = irad;
    }

    public Circle(int irad)
    {
        x=0;
        y=0;
        radius =irad;
    }

    public Circle(int xCenter, int yCenter,double irad)
    {
        x=xCenter;
        y=yCenter;
        radius = irad;

    }


    public void print()//instance method(because there is no static)
    {
        System.out.println("circle centered at: (" + x + "," + y +")" );
        System.out.println(radius);
        System.out.println("Circle Eq: (x-" + x + ")^2(y-"+y+")^2="+ radius*radius +"\n");

    }

    public String toString()
    {
        String str = ("Circle centered at: (" + x + " , " + y + ")") ;
        return str;
    }
   // setRadius (double newRad)
    public void setRadius(double newRad)
    {
        radius = newRad;
    }
    public void setCenter(int newX , int newY)
    {
        x = newX;
        y = newY;
    }

    public int getXCenter()
    {
        return x;
    }

    public int getYCenter()
    {
        return y;
    }

    public double getRadius()
    {
        return radius;
    }

    public double getArea()
    {
        return 3.14 * radius * radius;
    }
    public static void main(String[] args)
    {
        Circle bob = new Circle(5);
        Circle bob2 = new Circle(3,2,4);
        System.out.println(bob2);
        bob.print();
        bob2.print();
        System.out.println(bob.getArea());
    }
}
