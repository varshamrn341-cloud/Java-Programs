
class Student {
    int id;
    String name;

    Student() {
        id = 101;
        name = "Varsha";
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}
