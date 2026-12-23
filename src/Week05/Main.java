package Week05;

import java.util.Date;

public class Main {

    static void main() {
//        System.out.println(Student.COUNT);
        System.out.println(Student.getCount());
        Student st = new Student();
        Student.getCount();
        st.getlName();
        System.out.println(Student.getCount());
//        System.out.println(Student.COUNT);
        Student st1 = new Student();
        System.out.println(Student.getCount());
//        System.out.println(Student.COUNT);
        for (int i = 0; i < 100; i++) {
            Student s = new Student();
        }
        System.out.println(Student.getCount());
//        System.out.println(Student.COUNT);
        System.out.println(st);
//        st.name =" Barak";
        st.setName("Barak");
        System.out.println(st1.getName());
        System.out.println(st.getName());
        System.out.println(st);

        st.setBirthday(new Date(2026,10,1));
        System.out.println(st);

        Integer i = 0;
        Integer i1 = 20;
        Integer i2 = 1;

//        Integer.parseInt()
//        Integer integer = new Integer();
//        integer.i=100;
//        i.parseInt("500");
    }
}

//class Integer{
//
//    int i;
//    public static int parseInt(String s){
//        return java.lang.Integer.parseInt(s);
//    }
//}

 class A{
    private int x,y;
    public static int numOfObjects ;
    public static int numOfObjects2 ;
    public static int numOfObjects3 ;
    public static int numOfObjects4 ;
    static{
        numOfObjects =1000;
        numOfObjects2 =1000;
        numOfObjects3=1000;
        numOfObjects4 =1000;

    }
    public A(){
        numOfObjects ++;
    }
}