
public class GradeTracker {
    public static void main(String[] args) {

        Student student1 = new Student("Saad Ahmad", "24P-3009", 85);
        Student student2 = new Student("Student Two", "24P-3010", 90);
        Student student3 = new Student("Student Three", "24P-3011", 78);

        System.out.println("Student Grade Tracker");
        System.out.println("---------------------");

        System.out.println(student1.getName() + " - Average: " + student1.average());
        System.out.println(student2.getName() + " - Average: " + student2.average());
        System.out.println(student3.getName() + " - Average: " + student3.average());
    }
}
