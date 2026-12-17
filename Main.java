class Main {

    static int count = 0;

    int studentId;
    String name;

    Main(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        count++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
    }

    public static void main(String[] args) {

        Main s1 = new Main(101, "Ravi");
        Main s2 = new Main(102, "Priya");
        Main s3 = new Main(103, "Kumar");
        Main s4 = new Main(104, "Divya");

        System.out.println("University Student Details");
        System.out.println("---------------------------");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        System.out.println("---------------------------");
        System.out.println("Total Registered Students: " + count);
    }
}
