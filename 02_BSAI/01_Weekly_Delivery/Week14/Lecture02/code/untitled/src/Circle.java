import java.io.Serializable;
import java.util.Comparator;

public class Circle extends Shape implements Serializable, Comparator<Circle> {
    private double radius;

    public Circle(String name, double radius){
        super(name);
        this.radius=radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double calArea(){
        return Math.PI*radius*radius;
    }

    @Override
    public String toString() {
        return String.format("%s %.2f %.2f",super.toString(),radius,calArea());
    }

    @Override
    public int compare(Circle o1, Circle o2) {
        int a=0;
        if(o1.getRadius()<o2.getRadius())
            a=-1;
        if(o1.getRadius()==o2.getRadius())
            a=0;
        if(o1.getRadius()>o2.getRadius())
            a=1;
        return a;
    }
}
