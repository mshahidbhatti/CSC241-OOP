import java.io.*;
import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {
        Shape shape1=new Circle("Circle",20);
        Shape shape2=new Rectangle("Rectangle", 30,20);
        Shape shape3=new Circle("Circle",40);
        Shape shape4=new Rectangle("Rectangle", 30,20);
        Shape shape5=new Circle("Circle",10);
        Shape shape6=new Rectangle("Rectangle", 30,20);

        ArrayList<Shape> shapes=new ArrayList<>();
        shapes.add(shape1);
        shapes.add(shape2);
        shapes.add(shape3);
        shapes.add(shape4);
        shapes.add(shape5);
        shapes.add(shape6);

        try {
            ObjectOutputStream oout=new ObjectOutputStream(new FileOutputStream("shapesData.nm",true));
            oout.writeObject(shapes);
            oout.close();

        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }


        try {
            ObjectInputStream ooin=new ObjectInputStream(new FileInputStream("shapesData.nm"));
            Object o=ooin.readObject();
            ArrayList<Shape> tempList=(ArrayList<Shape>) o;
            ooin.close();
           // System.out.println(tempList);
            ArrayList<Circle> temp=new ArrayList<>();
            for(Shape s:tempList) {
                  if(s instanceof Circle)
                    temp.add((Circle) s);
            }
            temp.sort(new Circle("s",0));
            //temp.sort(temp.get(0));
            for(Circle c: temp)
                System.out.println(c.toString());



        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }



//        for(Shape s:shapes)
//            System.out.println(s);

    }
}
