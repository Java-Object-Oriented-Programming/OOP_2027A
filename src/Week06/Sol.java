package Week06;

import java.util.Random;

public class Sol {
    static void main() {
//        Point[] points = new Point[3];
//        Random rd = new Random();
//        for (int i = 0; i < 3; i++) {
//            points[i] = new Point();
//            points[i].x = rd.nextInt(0, 10);
//            points[i].y = rd.nextInt(0, 10);
//        }
//
//        for (int i = 0; i < 3; i++) {
//
//            System.out.println("---------------------------------");
//            System.out.println("Print()");
//            points[i].print();
//            int x = rd.nextInt(0, 10);
//            int y = rd.nextInt(0, 10);
//            System.out.printf("new Points -> (%d,%d)\n", x, y);
//            System.out.println("Print()");
//            points[i].print();
//            System.out.println("move(x,y)");
//            points[i].move(x, y);
//            System.out.println("Print()");
//            points[i].print();
//
//            System.out.println("isOrigin " + points[i].isOrigin());
//            System.out.println("Reset");
//            points[i].reset();
//            System.out.println("isOrigin " + points[i].isOrigin());
//            System.out.println("---------------------------------");
//        }
//            //---------------------------------
////            Box a = new Box();
////            Box b = new Box();
////
////            a.value = 10;
////            b.value = 20;
////
////            Box c = a;
////
////            c.value = 50;
////            b = c;
////            b.value = 100;
////
////            System.out.println(a.value);
////            System.out.println(b.value);
////            System.out.println(c.value);
//
//            //---------------------------------
//
//            Box a = new Box();
//            Box b = a;
//            Box c = null;
//
//            a.value = 15;
//            a = new Box();
//
//            System.out.println(b.value);
//
//            c = b;
//            c.value = 30;
//
//            System.out.println(b.value);
//            if (a != null)
//                System.out.println(a.value);
//            // ---------------------------------


        Student s = new Student("David", 90);

        System.out.println(s);
        System.out.println("Hello Omer");
        s.setGrade(100);

        System.out.println(s);


    }

}

class Box {
    public int value;
}

class Point {
    public int x;
    public int y;


    public void move(int dx, int dy) {
        this.x = dx;
        this.y = dy;
    }

    public void reset() {
        this.x = 0;
        this.y = 0;
    }

    public boolean isOrigin() {
        return this.x == 0 && this.y == 0;
    }

    public void print() {
        System.out.printf("(%d,%d)\n", x, y);
    }

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}

class Student {
    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String toString() {
        return name + ": " + grade;
    }
}