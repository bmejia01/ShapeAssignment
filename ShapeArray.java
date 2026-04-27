public class ShapeArray {
public static void main(String[] args) {
Sphere sphere = new Sphere(2.0);
Cylinder cylinder = new Cylinder(3.0, 5.0);
Cone cone = new Cone(4.0, 8.0);
    Object[] shapeArray = {sphere, cylinder, cone};

    for (Object shape : shapeArray) {
        System.out.println(shape.toString());
        System.out.println();
    }
}
}

