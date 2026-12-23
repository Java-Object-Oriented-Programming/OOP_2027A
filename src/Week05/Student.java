package Week05;

import java.util.Date;

public class Student {
    private static int COUNT;

    private String name;
    private String lName;
    private double age;
    private Date birthday;

    public Student() {
        COUNT++;
    }
    public static int getCount(){
        return COUNT;
    }
    public Student(String name, String lName, double age, Date birthday) {

        this.name = name;
        this.lName = lName;
        this.age = age;
        this.birthday = birthday;
        COUNT++;
    }

    public Student(String name, String lName, double age) {
        this.name = name;
        this.lName = lName;
        this.age = age;
        COUNT++;
    }

    public Student(String name, String lName) {
        this.name = name;
        this.lName = lName;
        COUNT++;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.length() < 2)
            return;
        this.name = name;
    }

    public String getlName() {

        return lName;
    }

    public void setlName(String lName) {
        if (lName.length() < 2)
            return;
        this.lName = lName;
    }

    public double getAge() {
        return age;
    }

    public void setAge(double age) {
        if (age < 0 || age > 120)
            return;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", lName='" + lName + '\'' +
                ", age=" + age +
                ", birthday=" + birthday +
                '}';
    }
}
