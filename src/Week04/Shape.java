package Week04;

public class Shape {

    final double pi;

    public Shape() {
        this.pi = 3.14;
    }

    public Shape(double pi) {
        this.pi = pi;
    }

//    public void setPi(double pi) {
//        this.pi = pi;
//    }
}

class Example {

    static void main() {
        Shape s = new Shape(3.16);
//        s.pi=50;
    }
}
