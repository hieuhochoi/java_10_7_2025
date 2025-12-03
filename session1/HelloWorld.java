import java.util.*;

class HelloWorld {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Student name: ");
        String name = sc.nextLine();
        System.out.println("average score: ");
        int score = sc.nextInt();
        System.out.println("Name is: " + name + ", average score: " + score);
    }
}