public class Teacher {
    String name;
    String mpno;
    String branch;

    Teacher(String name, String mpno, String branch) {
        this.name = name;
        this.mpno = mpno;
        this.branch = branch;
    }
}
Course.java

Java

public class Course {
    Teacher teacher;
    String name;
    String code;
    String prefix;
    int note;
    int sozluNotu;
    double sozluEtkisi;

    Course(String name, String code, String prefix, double sozluEtkisi) {
        this.name = name;
        this.code = code;
        this.prefix = prefix;
        this.sozluEtkisi = sozluEtkisi;
    }

    void addTeacher(Teacher teacher) {
        if (this.prefix.equals(teacher.branch)) {
            this.teacher = teacher;
        } else {
            System.out.println(this.name + " dersine bu hoca atanamaz!");
        }
    }
}
Student.java

Java

public class Student {
    Course c1, c2, c3;
    String name, stuNo, classes;
    double average;
    boolean isPass;

    Student(String name, String stuNo, String classes, Course c1, Course c2, Course c3) {
        this.name = name;
        this.stuNo = stuNo;
        this.classes = classes;
        this.c1 = c1;
        this.c2 = c2;
        this.c3 = c3;
    }

    void addBulkExamNote(int n1, int s1, int n2, int s2, int n3, int s3) {
        this.c1.note = n1; this.c1.sozluNotu = s1;
        this.c2.note = n2; this.c2.sozluNotu = s2;
        this.c3.note = n3; this.c3.sozluNotu = s3;
    }

    void isPass() {
        double avg1 = (c1.note * (1 - c1.sozluEtkisi)) + (c1.sozluNotu * c1.sozluEtkisi);
        double avg2 = (c2.note * (1 - c2.sozluEtkisi)) + (c2.sozluNotu * c2.sozluEtkisi);
        double avg3 = (c3.note * (1 - c3.sozluEtkisi)) + (c3.sozluNotu * c3.sozluEtkisi);
        
        this.average = (avg1 + avg2 + avg3) / 3.0;
        if (this.average >= 55) System.out.println("Geçti!");
        else System.out.println("Kaldı!");
    }
}
Main.java

Java

public class Main {
    public static void main(String[] args) {
        Teacher t1 = new Teacher("Mahmut Hoca", "555", "FZK");
        Course fizik = new Course("Fizik", "101", "FZK", 0.20);
        fizik.addTeacher(t1);

        // ... Diğer dersleri ve öğrenciyi buraya ekle
        Student s1 = new Student("Şaban", "1", "4", fizik, fizik, fizik); // Örnek
        s1.addBulkExamNote(50, 80, 50, 80, 50, 80);
        s1.isPass();
    }
}
