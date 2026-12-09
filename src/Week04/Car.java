package Week04;

import java.util.Arrays;

public class Car {

    String type;
    String color;
    int[] arr;
    Engine engine;


    public Car(String type, String color) {
        this.type = type;
        this.color = color;
        this.arr = new int[]{1, 2, 3, 4, 5};
        //100fff

    }

    public Car(String type, String color, Engine engine) {
        this.type = type;
        this.color = color;
        this.engine = engine;
        this.arr = new int[]{1, 2, 3, 4, 5};
        //100fff

    }

    public Car(String type, String color, String engineType, int hp) {
        this.type = type;
        this.color = color;
        this.engine = new Engine(engineType, hp);
        this.arr = new int[]{1, 2, 3, 4, 5};
        //100fff

    }

    public Car(Car other) {
        this.type = other.type;
        this.color = other.color;
        int[] arr = new int[other.arr.length];
        for (int i = 0; i < other.arr.length; i++) {
            arr[i] = other.arr[i];
        }
        this.arr = arr;
//        this.engine= other.engine;
        if (other.engine != null)
            this.engine = new Engine(other.engine);
//        this.engine = new Engine(other.engine.type, other.engine.hp);
    }

    @Override
    public String toString() {
        return "Car{" +
                "type='" + type + '\'' +
                ", color='" + color + '\'' +
                ", arr=" + Arrays.toString(arr) +
                ", engine=" + engine +
                '}';
    }
}


class Test2 {

    public static void main(String[] args) {
        Car audi = new Car("Audi", "Black");
        System.out.println("audi " + audi);

        Car audi2 = new Car(audi);

        System.out.println("audi2 " + audi2);
        audi.type = "Fiat";
        audi.arr[0] = 100;
        System.out.println("audi2 " + audi2);
        System.out.println("audi " + audi);


        System.out.println("---------------------------------");
        Engine engine = new Engine("VW", 80);

        Car audiWithEngine = new Car("Audi", "Black", engine);
        System.out.println("audiWithEngine " + audiWithEngine);
        Car audiWithEngineParam = new Car("Audi", "Black", "VW", 80);
        System.out.println("audiWithEngineParam " + audiWithEngineParam);

        Car audi2WithEngine = new Car(audiWithEngine);

        System.out.println("audi2WithEngine " + audi2WithEngine);
        audiWithEngine.type = "Fiat";
        audiWithEngine.arr[0] = 100;
//        audiWithEngine.engine.hp = 500;
        audiWithEngine.engine.setHp(500);
        System.out.println("audi2WithEngine " + audi2WithEngine);
        System.out.println("audiWithEngine " + audiWithEngine);
//

//
//        Car audiVersion2 = new Car(audi);
//
//        System.out.println(audiVersion2);
//
//        audi.engine.hp=890;
//        System.out.println(audi);
//        System.out.println(audiVersion2);
    }
}
