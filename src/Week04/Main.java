package Week04;

public class Main {
    static void main() {
        Engine engine = new Engine("VW",80);
        engine.setHp(-90);
        Engine engine2 = new Engine("VW",80);
        engine2.setHp(60);
        Student st = new Student(10);
        System.out.println(st);
//        int limit = 4;
//        int iter=0;
//        while(iter<=limit){
//            System.out.println(iter);
//            iter++;
//            if(iter==3)
//            break;
//        }
    }


}


class Student{

    String name;
    int i=5;
    public Student() {
        name="";
        System.out.println("Hello");
        System.out.println("Constructor");
        int limit = 4;
        int iter=0;
        while(iter<=limit){
            System.out.println(iter);
            iter++;
            if(iter==3)
                return;
        }
//        return;
        System.out.println("after");
    }

    public Student(String name) {
        this.name = name;
    }

    public Student(int i) {
        this.i = i;
    }

    public Student(int i, String name) {
        this.i = i;
        this.name = name;
    }

    public Student(String name, int i) {
        this.name = name;
        this.i = i;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", i=" + i +
                '}';
    }
}