# דף תרגול – תכנות מונחה עצמים ב־Java

## מחלקות ואובייקטים | Classes and Objects

התרגילים מתייחסים למצגת `Classes and Objects.pdf`, החל מתחילת המצגת ועד שקופית 7, כולל העמסת מתודות (Method Overloading), ולפני תחילת הנושא של משתנים סטטיים (Static Variables).

התרגילים בנויים ברמת קושי עולה, ומשלבים כתיבת מחלקות, מעקב אחר קוד, הבנת אובייקטים והפניות בזיכרון, איתור שגיאות, בנאים והעתקת אובייקטים.

## תוכן עניינים

- [מיפוי החומר והנחיות](#scope)
- [חלק א׳ – מחלקות, אובייקטים והפניות](#part-a)
- [חלק ב׳ – ייצוג אובייקטים והמילה השמורה this](#part-b)
- [חלק ג׳ – בנאים ויצירת אובייקטים](#part-c)
- [חלק ד׳ – הרשאות גישה](#part-d)
- [חלק ה׳ – משתנים מסוג final](#part-e)
- [חלק ו׳ – העמסת מתודות](#part-f)
- [חלק ז׳ – בנאי מעתיק והעתקת אובייקטים](#part-g)
- [חלק ח׳ – תרגילים מסכמים](#part-h)
- [נספח למרצה](#teacher)

<a id="scope"></a>

## מיפוי החומר לתרגילים

| נושא במצגת | שקופית | תרגילים |
|---|---:|---:|
| מחלקות ואובייקטים | 2 | 1–3 |
| אופרטור הנקודה | 2 | 1–3 |
| הפניות ו־`null` | 2 | 2–3 |
| המתודה `toString` | 3 | 4 |
| המילה השמורה `this` | 3–4 | 5–6 |
| בנאים | 4–5 | 7–9 |
| בנאי ברירת מחדל | 5 | 7 |
| האופרטור `new` | 5 | 1–3, 7–9 |
| הרשאות גישה | 6 | 10–11 |
| משתנים מסוג `final` | 6 | 12 |
| העמסת מתודות | 7 | 13–14 |
| בנאי מעתיק והעתקה עמוקה | 5 | 15–16 |
| תרגילים מסכמים | 2–7 | 17–18 |

### הנחיות כלליות לסטודנטים

- יש לפתור את התרגילים בשפת Java.
- בשאלות מעקב יש לענות תחילה ללא הרצת הקוד.
- כאשר נדרש לממש מחלקה, יש ליצור אובייקטים ולבדוק את פעולת המתודות.
- אין להשתמש במשתנים סטטיים או במתודות סטטיות במסגרת המחלקות שמממשים (למעט נקודת הכניסה `main`, אם נדרשת).
- אין צורך להשתמש בהורשה, ממשקים או פולימורפיזם.
- התייחסו לכל תרגיל כיחידה עצמאית, אלא אם הוא מפנה במפורש לתרגיל קודם. קטעי בדיקה מיועדים להרצה בתוך מתודה מתאימה, וכל מחלקה ציבורית תישמר בקובץ נפרד ששמו כשם המחלקה.

---

<a id="part-a"></a>

# חלק א׳ – מחלקות, אובייקטים והפניות

## תרגיל 1 – יצירת מחלקה ראשונה: נקודה

**רמת קושי:** בסיסית.

כתבו מחלקה בשם `Point`, המייצגת נקודה במישור דו־ממדי.

למחלקה שני משתני עצם:

```java
public int x;
public int y;
```

ממשו את המתודות הבאות:

```java
public void move(int dx, int dy)
public void reset()
public boolean isOrigin()
public void print()
```

דרישות:

- המתודה `move` מזיזה את הנקודה בהתאם לערכים שהתקבלו.
- המתודה `reset` מחזירה את הנקודה לראשית הצירים.
- המתודה `isOrigin` בודקת האם הנקודה נמצאת בראשית הצירים.
- המתודה `print` מדפיסה את ערכי הנקודה.

צרו שלושה אובייקטים שונים מהמחלקה, העניקו להם ערכים שונים והפעילו עליהם את המתודות.

האם שינוי של אובייקט אחד משפיע על יתר האובייקטים? הסבירו.

---

## תרגיל 2 – כמה אובייקטים באמת נוצרו?

**רמת קושי:** בינונית | מעקב אחר הפניות.

נתונה המחלקה הבאה:

```java
public class Box {
    public int value;
}
```

ונתון קטע הקוד:

```java
Box a = new Box();
Box b = new Box();

a.value = 10;
b.value = 20;

Box c = a;

c.value = 50;
b = c;
b.value = 100;

System.out.println(a.value);
System.out.println(b.value);
System.out.println(c.value);
```

ענו על השאלות הבאות:

1. כמה משתנים מטיפוס `Box` הוגדרו?
2. כמה אובייקטים מסוג `Box` נוצרו בפועל?
3. מה יהיה הפלט?
4. לאחר איזו פקודה שלושת המשתנים מפנים לאותו אובייקט?
5. מה קרה לאובייקט שאליו הפנה המשתנה `b` בתחילת התוכנית?
6. ציירו תרשים המתאר את האובייקטים וההפניות לאחר כל פעולת השמה.

השתמשו בתרשים במבנה הבא:

![תבנית לתרשים הפניות ואובייקטים](images/02-references.png)

*תבנית להמחשת ההפניות – השלימו את החצים והערכים בכל שלב.*

---

## תרגיל 3 – עבודה עם `null`

**רמת קושי:** בינונית | הבנת שגיאות בזמן ריצה.

בהתבסס על המחלקה `Box` מהתרגיל הקודם, נתון הקוד הבא:

```java
Box a = new Box();
Box b = a;
Box c = null;

a.value = 15;
a = null;

System.out.println(b.value);

c = b;
c.value = 30;

System.out.println(b.value);
System.out.println(a.value);
```

ענו על השאלות:

1. מה יודפס בשתי פקודות ההדפסה הראשונות?
2. האם התוכנית תעבור קומפילציה?
3. האם התוכנית תסתיים בהצלחה?
4. באיזו שורה תתרחש שגיאה ומדוע?
5. האם ההשמה של `null` למשתנה `a` גרמה למחיקת האובייקט?
6. תקנו את פקודת ההדפסה האחרונה כך שתתבצע רק כאשר המשתנה מפנה לאובייקט.

---

<a id="part-b"></a>

# חלק ב׳ – ייצוג אובייקטים והמילה השמורה `this`

## תרגיל 4 – ייצוג של מוצר באמצעות `toString`

**רמת קושי:** בסיסית.

כתבו מחלקה בשם `Product`, המייצגת מוצר בחנות.

משתני העצם:

```java
String name;
double price;
int quantity;
```

ממשו את המתודות:

```java
public double getTotalValue()
public String toString()
```

המתודה הראשונה תחזיר את השווי הכולל של המלאי עבור המוצר, והמתודה השנייה תחזיר מחרוזת המתארת אותו.

לדוגמה, עבור מוצר בשם Laptop שמחירו 2500 ויש ממנו 3 יחידות, יתקבל:

```text
Product: Laptop
Price: 2500.0
Quantity: 3
Total value: 7500.0
```

לאחר המימוש, צרו אובייקט מוצר בשם `p` ובדקו את שתי הפקודות:

```java
System.out.println(p);
System.out.println(p.toString());
```

הסבירו מדוע מתקבלת אותה התוצאה בשני המקרים. האם המתודה `toString` צריכה להדפיס את המידע או להחזיר אותו?

---

## תרגיל 5 – מצאו את הטעות בשימוש במשתנים

**רמת קושי:** בינונית | הסתרת משתני עצם על ידי פרמטרים.

נתונה המחלקה הבאה:

```java
public class Student {
    private String name;
    private int grade;

    public Student(String name, int grade) {
        name = name;
        grade = grade;
    }

    public void setGrade(int grade) {
        grade = grade;
    }

    public String toString() {
        return name + ": " + grade;
    }
}
```

ונתון הקוד:

```java
Student s = new Student("David", 90);

System.out.println(s);

s.setGrade(100);

System.out.println(s);
```

ענו על השאלות:

1. האם המחלקה תעבור קומפילציה?
2. מה יהיה הפלט בפועל?
3. מדוע הבנאי אינו מאתחל את משתני העצם כמצופה?
4. מדוע המתודה `setGrade` אינה משנה את הציון?
5. תקנו את המחלקה באמצעות המילה השמורה `this`.
6. הסבירו מה ההבדל בין `grade` לבין `this.grade`.

---

## תרגיל 6 – העברת האובייקט הנוכחי למתודה אחרת

**רמת קושי:** מתקדמת | שימוש ב־`this` כפרמטר.

במערכת רובוטים קיימת תחנת טעינה שיכולה לרשום רובוט אחד בכל רגע נתון.

נתונה המחלקה:

```java
public class ChargingStation {
    private Robot currentRobot;

    public void register(Robot robot) {
        currentRobot = robot;
    }

    public Robot getCurrentRobot() {
        return currentRobot;
    }
}
```

השלימו את המחלקה הבאה:

```java
public class Robot {
    private String name;

    public Robot(String name) {
        this.name = name;
    }

    public void connectTo(ChargingStation station) {

    }

    public String toString() {
        return name;
    }
}
```

המתודה `connectTo` צריכה לרשום בתחנת הטעינה את הרובוט שעליו הופעלה המתודה.

קטע הבדיקה:

```java
Robot r1 = new Robot("R1");
Robot r2 = new Robot("R2");

ChargingStation station = new ChargingStation();

r1.connectTo(station);
System.out.println(station.getCurrentRobot());

r2.connectTo(station);
System.out.println(station.getCurrentRobot());
```

הפלט המצופה:

```text
R1
R2
```

![שני רובוטים נרשמים באותה תחנת טעינה](images/06-robot-station.png)

*כל רובוט יכול להפעיל את המתודה על עצמו ולהירשם באותה תחנת טעינה.*

הנחיות:

- אין ליצור רובוט חדש בתוך המתודה `connectTo`.
- יש להשתמש באובייקט הנוכחי.
- הסבירו לאיזה אובייקט מתייחסת המילה `this` בכל אחת מהקריאות.
- האם תחנת הטעינה מחזיקה עותק של הרובוט או הפניה לרובוט הקיים?

---

<a id="part-c"></a>

# חלק ג׳ – בנאים ויצירת אובייקטים

## תרגיל 7 – בנאי ברירת מחדל

**רמת קושי:** בסיסית–בינונית.

נתונה המחלקה הבאה:

```java
public class Device {
    public int id;
    public double price;
    public boolean active;
    public String name;
}
```

ונתון קטע הקוד:

```java
Device d = new Device();

System.out.println(d.id);
System.out.println(d.price);
System.out.println(d.active);
System.out.println(d.name);
```

ענו על השאלות:

1. כיצד ניתן ליצור אובייקט למרות שלא הוגדר בנאי במחלקה?
2. מה יודפס בכל אחת מהשורות?
3. מי סיפק את הבנאי שבו השתמשנו?
4. האם ארבעת משתני העצם אותחלו?

כעת הוסיפו למחלקה את הבנאי הבא:

```java
public Device(int id) {
    this.id = id;
}
```

האם הפקודה הבאה עדיין חוקית?

```java
Device d = new Device();
```

הסבירו כיצד ניתן לאפשר את שתי צורות יצירת האובייקטים.

---

## תרגיל 8 – האם זה באמת בנאי?

**רמת קושי:** בינונית | זיהוי שגיאות קומפילציה.

נתונה מחלקה בשם `Car`.

עבור כל אחד מקטעי הקוד הבאים, קבעו האם מדובר בבנאי חוקי, במתודה רגילה או בשגיאת קומפילציה.

יש להתייחס לכל קטע באופן עצמאי.

**קטע א׳**

```java
public Car() {
}
```

**קטע ב׳**

```java
public void Car() {
}
```

**קטע ג׳**

```java
public int Car() {
    return 10;
}
```

**קטע ד׳**

```java
public Car(int speed) {
    return speed;
}
```

**קטע ה׳**

```java
public Car(int speed) {
    return;
}
```

**קטע ו׳**

```java
public car() {
}
```

**קטע ז׳**

```java
public Car(String name) {
    this = new Car();
}
```

בסעיף ז׳, הניחו שקיים גם בנאי תקין ללא פרמטרים, כדי לבודד את השימוש ב־`this`.

נמקו כל תשובה והסבירו מהם הכללים להגדרת בנאי תקין בשפת Java.

---

## תרגיל 9 – מחלקת מלבן עם מספר בנאים

**רמת קושי:** בינונית.

כתבו מחלקה בשם `Rectangle`, המייצגת מלבן.

משתני העצם:

```java
private double width;
private double height;
```

על המחלקה לכלול שלושה בנאים:

| בנאי | תפקיד |
|---|---|
| `Rectangle()` | יוצר מלבן בגודל 1 על 1 |
| `Rectangle(double size)` | יוצר ריבוע |
| `Rectangle(double width, double height)` | יוצר מלבן במידות שהתקבלו |

ממשו את המתודות הבאות:

```java
public double getArea()
public double getPerimeter()
public boolean isSquare()
public void resize(double factor)
public String toString()
```

אם אחד הממדים שהתקבלו בבנאי אינו חיובי, יש לאתחל אותו לערך 1. אם מקדם שינוי הגודל אינו חיובי, אין לשנות את המלבן.

![שלוש דרכים ליצור מלבן באמצעות בנאים](images/09-rectangles.png)

בדקו את המחלקה באמצעות הקוד הבא:

```java
Rectangle r1 = new Rectangle();
Rectangle r2 = new Rectangle(5);
Rectangle r3 = new Rectangle(8, 4);

r2.resize(2);

System.out.println(r1);
System.out.println(r2);
System.out.println(r3);
```

חשבו מה יהיו המידות, השטח וההיקף של כל אחד מהמלבנים לאחר ביצוע הקוד.

---

<a id="part-d"></a>

# חלק ד׳ – הרשאות גישה

## תרגיל 10 – מי רשאי לגשת למשתנה?

**רמת קושי:** בינונית | Access Modifiers.

נתונה המחלקה הבאה:

```java
package school;

public class Student {
    private int grade;
    public String name;
    int age;

    private void updateGrade(int grade) {
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }
}
```

קיימות שלוש מחלקות במערכת:

![מבנה חבילות ומחלקות school ו-app](images/10-access-packages.png)

השלימו את הטבלה הבאה באמצעות כן או לא. התייחסו לגישה ישירה למשתנים ולמתודות דרך אובייקט מתאים.

| משתנה או מתודה | Student | Teacher | Program |
|---|:---:|:---:|:---:|
| `grade` | ? | ? | ? |
| `name` | ? | ? | ? |
| `age` | ? | ? | ? |
| `updateGrade()` | ? | ? | ? |
| `getGrade()` | ? | ? | ? |

בנוסף, הסבירו מה ההבדל בין הרשאת גישה מסוג `private` לבין הרשאת הגישה המתקבלת כאשר לא מציינים הרשאה כלל.

---

## תרגיל 11 – האם אובייקט יכול לגשת למשתנה פרטי של אובייקט אחר?

**רמת קושי:** מתקדמת | שאלת הבנה.

נתונה המחלקה:

```java
public class Wallet {
    private int money;

    public Wallet(int money) {
        this.money = money;
    }

    public void transfer(Wallet other, int amount) {
        this.money -= amount;
        other.money += amount;
    }

    public String toString() {
        return "Money: " + money;
    }
}
```

ונתון הקוד:

```java
Wallet w1 = new Wallet(100);
Wallet w2 = new Wallet(200);

w1.transfer(w2, 30);

System.out.println(w1);
System.out.println(w2);
```

ענו על השאלות:

1. האם הקוד יעבור קומפילציה?
2. האם מותר למתודה לגשת למשתנה `money` של האובייקט `other`, למרות שהוא מוגדר כפרטי?
3. האם הרשאת גישה פרטית מתייחסת למחלקה או לאובייקט מסוים?
4. מה יהיה הפלט?
5. מה יקרה אם נפעיל את הפקודה `w1.transfer(w1, 20)`?
6. מה יקרה אם סכום ההעברה יהיה גדול מהסכום הקיים בארנק?
7. שפרו את המתודה כך שלא יהיה ניתן להעביר סכום שלילי, להעביר יותר כסף מהסכום הקיים או להעביר כסף להפניה שערכה `null`.

---

<a id="part-e"></a>

# חלק ה׳ – משתנים מסוג `final`

## תרגיל 12 – מה באמת אי אפשר לשנות?

**רמת קושי:** בינונית–מתקדמת.

נתונה המחלקה:

```java
public class Employee {
    private final int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}
```

קבעו אילו מהמתודות הבאות ניתן להוסיף למחלקה ללא שגיאת קומפילציה. בדקו כל מתודה בנפרד.

```java
public void changeId(int id) {
    this.id = id;
}
```

```java
public void changeName(String name) {
    this.name = name;
}
```

```java
public void increaseSalary(double amount) {
    this.salary += amount;
}
```

```java
public int getId() {
    return id;
}
```

### סעיף נוסף – הפניה מסוג `final`

בהתבסס על המחלקה `Point` מתרגיל 1, נתון הקוד:

```java
final Point p = new Point();

p.x = 10;
p.y = 20;

p.move(5, 5);

p = new Point();
```

עבור כל אחת מהפקודות, קבעו האם היא חוקית.

![הפניה מסוג final לאובייקט Point](images/12-final-reference.png)

הסבירו האם הגדרת משתנה הפניה כ־`final` מונעת גם את שינוי התוכן של האובייקט שאליו הוא מפנה.

---

<a id="part-f"></a>

# חלק ו׳ – העמסת מתודות (Method Overloading)

## תרגיל 13 – מחלקת מחשבון

**רמת קושי:** בסיסית–בינונית.

כתבו מחלקה בשם `Calculator` הכוללת מספר מתודות בעלות אותו שם.

```java
public int add(int a, int b)

public int add(int a, int b, int c)

public double add(double a, double b)

public int add(int[] numbers)
```

כל מתודה תחזיר את סכום הערכים שקיבלה. עבור מערך ריק יש להחזיר 0. ניתן להניח שהמערך אינו `null`.

בדקו את המתודות באמצעות הקוד הבא:

```java
Calculator c = new Calculator();

System.out.println(c.add(5, 3));
System.out.println(c.add(5, 3, 2));
System.out.println(c.add(2.5, 3.5));

int[] arr = {1, 2, 3, 4};

System.out.println(c.add(arr));
```

ענו על השאלות:

1. כיצד המהדר יודע לאיזו מתודה לפנות?
2. האם מספר הפרמטרים חייב להיות שונה?
3. האם טיפוסי הפרמטרים חייבים להיות שונים?
4. האם ניתן להוסיף מתודה בעלת פרמטרים זהים כאשר רק טיפוס הערך המוחזר שונה?

---

## תרגיל 14 – איזו מתודה תופעל?

**רמת קושי:** מתקדמת | מעקב אחר העמסת מתודות.

נתונה המחלקה הבאה:

```java
public class Test {
    public void show(int x) {
        System.out.println("A");
    }

    public void show(double x) {
        System.out.println("B");
    }

    public void show(int x, int y) {
        System.out.println("C");
    }

    public void show(int x, double y) {
        System.out.println("D");
    }

    public void show(double x, int y) {
        System.out.println("E");
    }

    public void show(String x) {
        System.out.println("F");
    }
}
```

ונתון הקוד:

```java
Test t = new Test();

t.show(5);
t.show(5.0);
t.show(2, 3);
t.show(2, 3.0);
t.show(2.0, 3);
t.show("5");
t.show(10.5, 20.5);
```

בדקו כל קריאה בנפרד. אם קריאה מסוימת אינה מתקמפלת, יש להסיר אותה זמנית כדי להריץ את האחרות.

השלימו את הטבלה:

| קריאה למתודה | פלט או שגיאת קומפילציה |
|---|---|
| `show(5)` | ? |
| `show(5.0)` | ? |
| `show(2, 3)` | ? |
| `show(2, 3.0)` | ? |
| `show(2.0, 3)` | ? |
| `show("5")` | ? |
| `show(10.5, 20.5)` | ? |

כעת נבחן שלוש מתודות נוספות:

```java
public int show(int x) {
    return x;
}
```

```java
public void show(int number) {
    System.out.println(number);
}
```

```java
public void show(double x, double y) {
    System.out.println("G");
}
```

אילו מהן ניתן להוסיף למחלקה המקורית ללא שגיאת קומפילציה? נמקו.

---

<a id="part-g"></a>

# חלק ז׳ – בנאי מעתיק והעתקת אובייקטים

## תרגיל 15 – העתקה או יצירת הפניה נוספת?

**רמת קושי:** בינונית | Copy Constructor.

נתונה המחלקה הבאה:

```java
public class Counter {
    private int value;

    public Counter(int value) {
        this.value = value;
    }

    public Counter(Counter other) {

    }

    public void increase() {
        value++;
    }

    public String toString() {
        return "" + value;
    }
}
```

השלימו את הבנאי המעתיק כך שייווצר אובייקט חדש המכיל את ערך האובייקט שהתקבל.

לאחר מכן, בצעו מעקב אחר הקוד הבא:

```java
Counter c1 = new Counter(10);
Counter c2 = c1;
Counter c3 = new Counter(c1);

c1.increase();
c2.increase();
c3.increase();

System.out.println(c1);
System.out.println(c2);
System.out.println(c3);
```

### אפשרות א׳ – השמת הפניה

![שתי הפניות לאותו אובייקט Counter](images/15a-alias.png)

```java
Counter c2 = c1;
```

### אפשרות ב׳ – שימוש בבנאי מעתיק

![שתי הפניות לשני אובייקטים נפרדים מסוג Counter](images/15b-copy.png)

```java
Counter c3 = new Counter(c1);
```

ענו על השאלות:

1. כמה אובייקטים נוצרו?
2. כמה משתני הפניה קיימים?
3. מה יהיה הפלט?
4. מדוע שינוי `c2` משפיע גם על `c1`?
5. מדוע שינוי `c3` אינו משפיע על `c1`?
6. ציירו את מצב הזיכרון לאחר כל הפעלה של המתודה `increase`.

---

## תרגיל 16 – העתקה שטחית לעומת העתקה עמוקה

**רמת קושי:** גבוהה | Deep Copy.

נתונות שתי המחלקות הבאות:

```java
public class Position {
    public int x;
    public int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Position(Position other) {
        this.x = other.x;
        this.y = other.y;
    }

    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
```

```java
public class Player {
    private String name;
    private Position position;

    public Player(String name, Position position) {
        this.name = name;
        this.position = position;
    }

    public Player(Player other) {
        this.name = other.name;
        this.position = other.position;
    }

    public void move(int dx, int dy) {
        position.x += dx;
        position.y += dy;
    }

    public String toString() {
        return name + ": " + position;
    }
}
```

ונתון הקוד:

```java
Position pos = new Position(2, 3);

Player p1 = new Player("David", pos);
Player p2 = new Player(p1);

p2.move(5, 10);

System.out.println(p1);
System.out.println(p2);
System.out.println(pos);
```

### סעיף א׳ – מעקב אחר המימוש הקיים

1. כמה אובייקטים מסוג `Player` נוצרו?
2. כמה אובייקטים מסוג `Position` נוצרו?
3. מה יהיה הפלט?
4. האם הבנאי המעתיק באמת יצר עותק עצמאי של השחקן?
5. האם שינוי המיקום של השחקן השני משפיע על הראשון?

### סעיף ב׳ – תיקון הבנאי המעתיק

שנו את הבנאי המעתיק של `Player` כך שיבצע העתקה עמוקה של המיקום, באמצעות הבנאי המעתיק של `Position`.

**העתקה שטחית – Shallow Copy**

![העתקה שטחית של אובייקט Player](images/16a-shallow-copy.png)

*שני שחקנים מחזיקים הפניה לאותו אובייקט מיקום.*

**העתקה עמוקה – Deep Copy**

![העתקה עמוקה של אובייקט Player](images/16b-deep-copy.png)

*כל שחקן מחזיק אובייקט מיקום עצמאי.*

### סעיף ג׳ – שאלה לחשיבה

גם לאחר תיקון הבנאי המעתיק, נתון הקוד הבא:

```java
Position pos = new Position(1, 1);

Player p1 = new Player("David", pos);

pos.x = 100;

System.out.println(p1);
```

האם המיקום של השחקן ישתנה?

אם כן, שנו גם את הבנאי הרגיל כך ששינוי חיצוני של האובייקט `pos` לא ישפיע על השחקן.

**מטרת התרגיל:** להבין שלא מספיק ליצור אובייקט חדש באמצעות `new` כדי להבטיח שכל האובייקטים הפנימיים שלו יהיו עצמאיים.

---

<a id="part-h"></a>

# חלק ח׳ – תרגילים מסכמים

## תרגיל 17 – מערכת לניהול חשבונות בנק

**רמת קושי:** גבוהה.

עליכם לממש מחלקה בשם `BankAccount`, המייצגת חשבון בנק ומאפשרת לבצע פעולות בין חשבונות שונים.

### משתני העצם

| משתנה | טיפוס | משמעות |
|---|---|---|
| `accountNumber` | `final int` | מספר החשבון |
| `owner` | `String` | שם בעל החשבון |
| `balance` | `int` | יתרת החשבון |

כל משתני העצם יהיו פרטיים.

### בנאים

```java
public BankAccount(int accountNumber, String owner)

public BankAccount(int accountNumber, String owner, int balance)
```

הבנאי הראשון ייצור חשבון עם יתרה של 0. הבנאי השני ייצור חשבון עם יתרה התחלתית. אם היתרה ההתחלתית שלילית, יש לאתחל אותה ל־0.

### מתודות נדרשות

```java
public int getBalance()

public boolean deposit(int amount)

public boolean deposit(int amount, int times)

public boolean withdraw(int amount)

public boolean transferTo(BankAccount other, int amount)

public boolean hasMoreMoneyThan(BankAccount other)

public String toString()
```

דרישות המימוש:

- הפקדה תתאפשר רק כאשר הסכום חיובי.
- המתודה המועמסת של ההפקדה תפקיד את הסכום מספר פעמים בהתאם לפרמטר השני, שגם הוא חייב להיות חיובי.
- משיכה תתאפשר רק אם קיימת יתרה מספקת והסכום חיובי.
- העברה תתבצע רק כאשר חשבון היעד קיים, שונה מהחשבון הנוכחי והיתרה מספיקה.
- פעולה שנכשלה לא תשנה את מצב החשבון.
- אין לאפשר שינוי של מספר החשבון לאחר יצירתו.
- המתודה המשווה בין היתרות תחזיר `false` כאשר חשבון היעד אינו קיים.
- המתודות המבצעות פעולה ומחזירות ערך בוליאני יחזירו `true` בהצלחה ו־`false` בכישלון. ניתן להניח שהחישובים אינם חורגים מטווח הטיפוס `int`.

### תרחיש בדיקה

```java
BankAccount a = new BankAccount(101, "David", 1000);
BankAccount b = new BankAccount(102, "Dana", 500);

a.transferTo(b, 300);

b.withdraw(100);

a.deposit(50, 3);

System.out.println(a);
System.out.println(b);
```

![ארבעת שלבי תרחיש הבדיקה של חשבונות הבנק](images/17-bank-steps.png)

*המחשת תרחיש הבדיקה בארבעה שלבים, במקום ההמחשה האינטראקטיבית שבצ׳אט.*

| שלב | פעולה | יתרה בחשבון A – David | יתרה בחשבון B – Dana |
|---:|---|---:|---:|
| 1 | מצב התחלתי | 1000 | 500 |
| 2 | העברה של 300 מחשבון A לחשבון B | 700 | 800 |
| 3 | משיכה של 100 מחשבון B | 700 | 700 |
| 4 | שלוש הפקדות של 50 לחשבון A | 850 | 700 |

בדקו בנוסף מה קורה כאשר מנסים להעביר כסף לחשבון שאינו קיים, להעביר סכום גדול מהיתרה או להעביר כסף מהחשבון אל עצמו.

---

## תרגיל 18 – מערכת לניהול דמויות במשחק מחשב

**רמת קושי:** גבוהה | תרגיל אתגר מסכם.

עליכם לבנות מערכת פשוטה לניהול דמויות במשחק מחשב, המשלבת את כל החומר שנלמד עד כה.

המערכת תכלול שתי מחלקות: `Position` ו־`GameCharacter`.

### מחלקה ראשונה – Position

המחלקה מייצגת מיקום של דמות במשחק.

```java
private int x;
private int y;
```

יש לממש את הבנאים:

```java
public Position()

public Position(int x, int y)

public Position(Position other)
```

הבנאי ללא הפרמטרים יאתחל את המיקום לראשית הצירים.

יש לממש את המתודות:

```java
public int getX()

public int getY()

public void move(int dx, int dy)

public void move(int distance)

public boolean samePosition(Position other)

public String toString()
```

המתודה המקבלת מרחק אחד תזיז את הנקודה באותו מרחק בשני הצירים. מתודת ההשוואה תחזיר `false` כאשר ההפניה שהתקבלה אינה מפנה לאובייקט.

### מחלקה שנייה – GameCharacter

המחלקה מייצגת דמות בעלת מיקום, חיים וכוח תקיפה.

```java
private final String name;
private final int maxHealth;
private int health;
private int attackPower;
private Position position;
```

![תרשים מבנה המחלקות GameCharacter ו-Position](images/18a-game-classes.png)

*מבנה המחלקות והקשר בין דמות לבין אובייקט המיקום שלה.*

### דרישות הבנאים

```java
public GameCharacter(String name)

public GameCharacter(String name, int maxHealth, int attackPower)

public GameCharacter(GameCharacter other)
```

ברירת המחדל של דמות חדשה היא:

- 100 נקודות חיים מרביות וחיים נוכחיים מלאים.
- כוח תקיפה של 10.
- מיקום בראשית הצירים.

בבנאי המקבל ערכים, אם כמות החיים המרבית או כוח התקיפה אינם חיוביים, השתמשו בערך ברירת המחדל המתאים. כמות החיים ההתחלתית תהיה שווה לכמות החיים המרבית שנקבעה לדמות.

הבנאי המעתיק ייצור עותק עצמאי לחלוטין של מצב הדמות, לרבות המיקום.

### דרישות המתודות

```java
public boolean isAlive()

public void takeDamage(int damage)

public void heal(int amount)

public void move(int dx, int dy)

public void move(Position newPosition)

public boolean isNear(GameCharacter other)

public boolean attack(GameCharacter other)

public String toString()
```

כללי המשחק:

- כמות החיים לא תהיה שלילית.
- כמות החיים לא תעלה על כמות החיים המרבית.
- נזק או ריפוי שאינם חיוביים לא ישנו את מצב הדמות.
- דמות ללא חיים אינה יכולה לתקוף או לזוז, ובתרגיל זה גם אינה יכולה לחזור לחיים.
- דמות יכולה לתקוף דמות אחרת רק כאשר שתיהן בחיים ונמצאות במרחק של עד משבצת אחת לפי הכלל הבא: סכום הפרשי הקואורדינטות בערך מוחלט אינו עולה על 1.
- דמות אינה יכולה לתקוף את עצמה.
- יש לטפל במצב שבו מתודת השוואה, תקיפה או הזזה מקבלת `null` מבלי לגרום לשגיאת זמן ריצה. השוואה ותקיפה יחזירו `false`, והזזה למיקום שאינו קיים לא תשנה דבר.
- המתודה המקבלת אובייקט מיקום תיצור עותק שלו ולא תשמור את ההפניה המקורית.
- תקיפה מוצלחת תפחית מנקודות החיים של דמות היעד את כוח התקיפה של התוקף ותחזיר `true`. תקיפה שנכשלה תחזיר `false` ולא תשנה את מצב הדמויות.

![לוח משחק המדגים את טווח התקיפה של דמות A](images/18b-game-range.png)

*הדמות A יכולה לתקוף את B, אך לא את C. המשבצות המודגשות בירוק נמצאות בטווח של משבצת אחת מהדמות התוקפת.*

### תרחיש בדיקה

```java
GameCharacter hero = new GameCharacter("Hero", 100, 20);
GameCharacter enemy = new GameCharacter("Enemy", 80, 15);

hero.move(2, 2);
enemy.move(3, 2);

hero.attack(enemy);
enemy.attack(hero);

GameCharacter copy = new GameCharacter(hero);

copy.move(10, 10);
copy.heal(5);

System.out.println(hero);
System.out.println(enemy);
System.out.println(copy);
```

לאחר מימוש המחלקות, ענו על השאלות:

1. מה מצב החיים של כל אחת מהדמויות?
2. מה מיקומה של כל אחת מהדמויות?
3. האם הזזת העותק משפיעה על הדמות המקורית?
4. מדוע לא ניתן לשנות את שם הדמות לאחר יצירתה?
5. היכן במחלקות נעשה שימוש בהעמסת מתודות?
6. היכן נעשה שימוש בבנאי מעתיק?
7. מה יקרה אם ננסה להפעיל את המתודה `hero.attack(hero)`?
8. כיצד ניתן לוודא שהבנאי המעתיק אכן מבצע העתקה עמוקה?

---

<a id="teacher"></a>

# נספח למרצה – מה כל תרגיל נועד לאבחן?

הטבלה הבאה מיועדת למרצה, כדי לזהות לא רק אם הסטודנט הצליח לפתור את השאלה, אלא גם אילו פערים קיימים בהבנה שלו.

| תרגיל | מיומנות נבדקת | טעות המעידה על פער בהבנה |
|---:|---|---|
| 1 | יצירת מחלקות ואובייקטים | חשיבה שכל האובייקטים חולקים את אותם משתני עצם |
| 2 | הפניות בזיכרון | חשיבה שהשמה בין הפניות מעתיקה אובייקט |
| 3 | עבודה עם `null` | בלבול בין הפניה ריקה לבין אובייקט שנמחק |
| 4 | `toString` | הדפסת ערכים במקום החזרת מחרוזת |
| 5 | `this` | בלבול בין פרמטר למשתנה עצם |
| 6 | העברת האובייקט הנוכחי | יצירת אובייקט חדש במקום העברת האובייקט הקיים |
| 7 | בנאי ברירת מחדל | חשיבה שבנאי ברירת המחדל קיים תמיד |
| 8 | חוקי הגדרת בנאים | שימוש ב־`void` כחלק מהגדרת בנאי |
| 9 | ריבוי בנאים | חוסר הבנה כיצד נבחר בנאי מתאים |
| 10 | הרשאות גישה | בלבול בין גישה פרטית לגישה ברמת חבילה |
| 11 | גישה למשתנים פרטיים | חשיבה ש־`private` מוגדר ברמת האובייקט ולא המחלקה |
| 12 | `final` | חשיבה שהפניה קבועה הופכת גם את האובייקט לקבוע |
| 13 | העמסת מתודות | שימוש בשמות שונים במקום חתימות שונות |
| 14 | בחירת מתודה | חשיבה שטיפוס מוחזר מספיק להעמסת מתודות |
| 15 | בנאי מעתיק | חוסר הבחנה בין העתקה להשמת הפניה |
| 16 | העתקה עמוקה | יצירת אובייקט חדש עם הפניות פנימיות משותפות |
| 17 | עבודה בין אובייקטים | ביצוע פעולות שמשאירות אובייקטים במצב לא תקין |
| 18 | שילוב כלל החומר | יכולת לכתוב קוד נקודתי ללא הבנה של התנהגות מערכת אובייקטים |

## חלוקת התרגילים לפי רמות הסטודנטים

| רמה | תרגילים | כמות |
|---|---|---:|
| רמה ראשונה – ידע בסיסי | 1, 4, 7, 8, 9, 13 | 6 |
| רמה שנייה – הבנה ויכולת ניתוח | 2, 3, 5, 10, 12, 14, 15 | 7 |
| רמה שלישית – הבנה מעמיקה | 6, 11, 16, 17, 18 | 5 |

![חלוקת התרגילים לפי שלוש רמות הקושי](images/teacher-levels.png)

**התרגילים המומלצים במיוחד להעברה בכיתה הם 2, 5, 6, 11, 12, 15 ו־16.** אלו תרגילים שיכולים להבחין בצורה טובה בין סטודנט שיודע את התחביר של Java לבין סטודנט שבאמת מבין את המודל של תכנות מונחה עצמים.

את תרגילים 17 ו־18 מומלץ לתת כמטלת בית מסכמת.

לא צורפו פתרונות מלאים, כדי שניתן יהיה להעביר את התרגילים לסטודנטים. הרשאת הגישה `protected` לא נכללה, מכיוון שהמצגת מציינת שהיא תילמד בהמשך במסגרת נושא ההורשה. החומר עוצר לפני הנושא של משתנים סטטיים.

### הערת מקור ועריכה

מקור התרגילים: שקופיות 2–7 במצגת `Classes and Objects.pdf` (ברק שרעבי, הנדסת תוכנה, אוניברסיטת אריאל בשומרון). התרגילים, תרחישי הבדיקה והתרשימים הם חומר תרגול מקורי שנבנה על בסיס הנושאים במצגת. התרשימים מהתשובה המקורית שוחזרו כתמונות PNG מקומיות; ההמחשה האינטראקטיבית של הבנק הומרה לתרשים ארבעה שלבים ולטבלה. נוספו הבהרות נקודתיות להנחיות ההרצה ולדרישות המימוש, בלי להוסיף נושא לימוד חדש.
