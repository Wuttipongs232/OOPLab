public class lab1_055 {

    public static void main(String[] args) {

        String name = "Nick";
        int mid = 40;
        int finalterm = 30;

        int sum = mid + finalterm;
        System.out.println("คะแนนของ" + name + " = " + sum);

        if (sum >= 80) {
            System.out.println("Grade A");
        } else if (sum >= 70) {
            System.out.println("Grade B");
        } else if (sum >= 60) {
            System.out.println("Grade C");
        } else if (sum >= 50) {
            System.out.println("Grade D");
        } else if (sum < 50) {
            System.out.println("Grade F");
        }

    }
}