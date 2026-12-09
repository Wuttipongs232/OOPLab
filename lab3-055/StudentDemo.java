public class StudentDemo {
    public static void main(String[] args) {
        ///////////////////////////////////////////////////////////////////////
        Student student1 = new Student();
        student1.name = "Alice";
        student1.score = 85;

        System.out.println("ชื่อ " + student1.name + " ได้คะแนน " + student1.score);
        System.out.println("ได้เกรด " + student1.calculateGrade());
        ///////////////////////////////////////////////////////////////////////
        Student student2 = new Student();
        student2.name = "Ni";
        student2.score = 70;

        System.out.println("ชื่อ " + student2.name + " ได้คะแนน " + student2.score);
        System.out.println("ได้เกรด " + student2.calculateGrade());
        ///////////////////////////////////////////////////////////////////////
        Student student3 = new Student();
        student3.name = "Nick";
        student3.score = 50;

        System.out.println("ชื่อ " + student3.name + " ได้คะแนน " + student3.score);
        System.out.println("ได้เกรด " + student3.calculateGrade());
        ///////////////////////////////////////////////////////////////////////
    }
}