
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

enum ShapeType {
    SPHERE, CYLINDER, CUBOID, CUBE
}

class CountUtils {

    public static double sphereVolume(double r) {
        return (4.0 / 3.0) * Math.PI * Math.pow(r, 3);
    }

    public static double sphereArea(double r) {
        return 4 * Math.PI * Math.pow(r, 2);
    }

    public static double cylinderVolume(double r, double h) {
        return Math.PI * Math.pow(r, 2) * h;
    }

    public static double cylinderArea(double r, double h) {
        return 2 * Math.PI * Math.pow(r, 2) + 2 * Math.PI * r * h;
    }

    public static double cuboidVolume(double p, double l, double t) {
        return p * l * t;
    }

    public static double cuboidArea(double p, double l, double t) {
        return 2 * (p * l + l * t + p * t);
    }

    public static double cubeVolume(double s) {
        return Math.pow(s, 3);
    }

    public static double cubeArea(double s) {
        return 6 * Math.pow(s, 2);
    }
}

abstract class Object3D {

    protected String shapeName;

    public Object3D(String shapeName) {
        this.shapeName = shapeName;
    }

    public String getShapeName() {
        return shapeName;
    }

    public abstract double getVolume();

    public abstract double getSurfaceArea();
}

class Sphere extends Object3D {

    double radius;

    public Sphere(double radius) {
        super("Sphere");
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double getVolume() {
        return CountUtils.sphereVolume(radius);
    }

    @Override
    public double getSurfaceArea() {
        return CountUtils.sphereArea(radius);
    }
}

class Cylinder extends Object3D {

    double radius;
    double height;

    public Cylinder(double radius, double height) {
        super("Cylinder");
        this.radius = radius;
        this.height = height;
    }

    public double getRadius() {
        return radius;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double getVolume() {
        return CountUtils.cylinderVolume(radius, height);
    }

    @Override
    public double getSurfaceArea() {
        return CountUtils.cylinderArea(radius, height);
    }
}

class Cuboid extends Object3D {

    double panjang;
    double lebar;
    double tinggi;

    public Cuboid(double sisi) {
        super("Cube");
        this.panjang = sisi;
        this.lebar = sisi;
        this.tinggi = sisi;
    }

    public Cuboid(double panjang, double lebar, double tinggi) {
        super("Cuboid");
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    public double getPanjang() {
        return panjang;
    }

    public double getLebar() {
        return lebar;
    }

    public double getTinggi() {
        return tinggi;
    }

    @Override
    public double getVolume() {
        if (lebar == tinggi && tinggi == panjang) {
            return CountUtils.cubeVolume(panjang);
        }
        return CountUtils.cuboidVolume(panjang, lebar, tinggi);
    }

    @Override
    public double getSurfaceArea() {
        if (lebar == tinggi && tinggi == panjang) {
            return CountUtils.cubeArea(panjang);
        }
        return CountUtils.cuboidArea(panjang, lebar, tinggi);
    }
}

public class StevenWilliamHaryanto_1124017_Quiz1 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<Object3D> shapes = new ArrayList<>();

        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Tambah Bentuk");
            System.out.println("2. Print Semua Bentuk");
            System.out.println("3. Keluar");
            System.out.print("Pilih opsi: ");
            int option = scan.nextInt();

            if (option == 1) {
                System.out.println("Pilih bentuk: 1.Sphere 2.Cylinder 3.Cuboid 4.Cube");
                int pilihan = scan.nextInt();

                switch (pilihan) {
                    case 1:
                        System.out.print("Masukkan radius: ");
                        double r = scan.nextDouble();
                        shapes.add(new Sphere(r));
                        break;
                    case 2:
                        System.out.print("Masukkan radius: ");
                        double r_cylinder = scan.nextDouble();
                        System.out.print("Masukkan height: ");
                        double h_cylinder = scan.nextDouble();
                        shapes.add(new Cylinder(r_cylinder, h_cylinder));
                        break;
                    case 3:
                        System.out.print("Masukkan panjang: ");
                        double panjang = scan.nextDouble();
                        System.out.print("Masukkan lebar: ");
                        double lebar = scan.nextDouble();
                        System.out.print("Masukkan tinggi: ");
                        double tinggi = scan.nextDouble();
                        shapes.add(new Cuboid(panjang, lebar, tinggi));
                        break;
                    case 4:
                        System.out.print("Masukkan sisi cube: ");
                        double sisi = scan.nextDouble();
                        shapes.add(new Cuboid(sisi));
                        break;
                }
            } else if (option == 2) {
                System.out.println("__________________________________________");
                System.out.println("Daftar Bentuk 3D:");
                for (Object3D shape : shapes) {
                    System.out.println(shape.getShapeName() + " | Volume: " + shape.getVolume() + " , Area: " + shape.getSurfaceArea());
                }
                System.out.println("__________________________________________");
            } else if (option == 3) {
                System.out.println("Selesai.");
                break;
            }
        }

        scan.close();
    }
}
