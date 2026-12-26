import java.io.Serializable;

public class Rectangle extends Shape implements Serializable {
    private double length;
    private double width;

    public Rectangle(String name, double length, double width) {
        super(name);
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }


    @Override
    public double calArea() {
        return length*width;
    }

    @Override
    public String toString() {
        return String.format("%s %.2f %.2f %.2f",super.toString(),length,width,calArea());
    }
}
