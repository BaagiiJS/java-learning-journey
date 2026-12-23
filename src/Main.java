import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        final String DESCRIPTION  = "=== JAVA LEARNING PROFILE ===";
        final String PROFILE  = "=== YOUR PROFILE ===";

        System.out.println(DESCRIPTION);
        System.out.print("Enter your Full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        System.out.print("Enter your height(cm): ");
        double height = scanner.nextDouble();
        System.out.print("Enter your Daily java study hours: ");
        double javaStudyHours = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("What is your Target career: ");
        String targetCareer = scanner.nextLine();
        System.out.print("Are you studying Java consistently? (true/false)");
        boolean isJavaConsistent = scanner.nextBoolean();
        scanner.nextLine();
        System.out.println("Enter your Developer level (B, I, A) ");
        String input = scanner.nextLine().trim().toUpperCase();
        // Convert developer level input using switch expression.
        String level = switch(input){
            case "B" -> "Beginner";
            case "I" -> "Intermediate";
            case "A" -> "Advanced";
            default ->"Unknown";
        };
        // Display profile using formatted output.
        System.out.println(PROFILE);
        System.out.printf("Name: %s %n",fullName);
        System.out.printf("Age: %d %n",age);
        System.out.printf("Height: %.2fcm %n",height);
        System.out.printf("Study time: %.2f hours/day %n",javaStudyHours);
        System.out.printf("Career goal: %s %n",targetCareer);
        System.out.printf("Consistent: %b %n",isJavaConsistent);
        System.out.printf("Level: %s %n",level);
        System.out.println("Keep learning Java!");

        scanner.close();
    }
}