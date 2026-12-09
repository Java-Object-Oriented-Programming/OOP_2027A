package Week03;

import java.util.Arrays;

public class Main {
    static void main() {
        Person p = new Person();
        System.out.println(p.toString());
        p.name = "Barak";
        p.lastName = "Sharabi";
        System.out.println(p.toString());
        System.out.println(p.name);
        System.out.println(p.lastName);

        Person p1 = null;

        Object[] objects = new Object[10];
        objects[0] = p;
        System.out.println();

        Person[] people = new Person[10];
        String[] strings = new String[10];

//        people[0]=new Person();
//        people[1]=new Person();
//        people[2]=new Person();
//        people[3]=new Person();

        for (int i = 0; i < people.length; i++) {
            people[i] = new Person();
            people[i].name = "name-" + i;
            people[i].lastName = "lastName-" + i;
        }
        people[2] = p;
        int[] arr= new int[2];
        System.out.println(arr);
        System.out.println(Arrays.toString(people));
//        p.test();
        // p ==this = true



    }


}

class Person {

    String name;
    String lastName;

    public Person(String name, String lastName){
        this.name=name;
        this.lastName=lastName;
    }
    public Person(String name){
        this.name=name;
    }
    public Person(){

    }

    public void func(Person other){

    }
    public void func(int a){

    }

    public void test(String name){
        System.out.println("Hello"+name +" "+this.name);
        func(this);
    }
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
}