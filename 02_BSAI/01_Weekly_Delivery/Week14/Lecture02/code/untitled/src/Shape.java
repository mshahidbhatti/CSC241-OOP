import java.io.Serializable;

public abstract class Shape implements Serializable {
    private String name;



    public Shape(String name) {
        this.name = name;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract double calArea();

    @Override
    public String toString() {
        return String.format("%s %.2f",name,calArea());
    }



}
