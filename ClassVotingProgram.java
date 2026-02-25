import java.util.Scanner;

public class ClassVotingProgram {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        if (age >= 1 && age <= 5) {
            System.out.println("NOT QUALIFIED TO VOTE.");
        } 
        else if (age >= 6) {

            System.out.println("QUALIFIED TO VOTE.\n");

            // PRESIDENT
            System.out.println("Vote for PRESIDENT:");
            System.out.println("1. Alice");
            System.out.println("2. Ben");
            System.out.println("3. Carla");
            System.out.print("Enter choice: ");
            int president = input.nextInt();

            // VICE PRESIDENT
            System.out.println("\nVote for VICE PRESIDENT:");
            System.out.println("1. David");
            System.out.println("2. Ella");
            System.out.println("3. Frank");
            System.out.print("Enter choice: ");
            int vice = input.nextInt();

            // SECRETARY
            System.out.println("\nVote for SECRETARY:");
            System.out.println("1. Grace");
            System.out.println("2. Henry");
            System.out.println("3. Ivy");
            System.out.print("Enter choice: ");
            int secretary = input.nextInt();

            // TREASURER
            System.out.println("\nVote for TREASURER:");
            System.out.println("1. Jack");
            System.out.println("2. Kate");
            System.out.println("3. Leo");
            System.out.print("Enter choice: ");
            int treasurer = input.nextInt();

            // AUDITOR
            System.out.println("\nVote for AUDITOR:");
            System.out.println("1. Mia");
            System.out.println("2. Noah");
            System.out.println("3. Olivia");
            System.out.print("Enter choice: ");
            int auditor = input.nextInt();

            // ESCORT
            System.out.println("\nVote for ESCORT:");
            System.out.println("1. Paul");
            System.out.println("2. Queenie");
            System.out.println("3. Ryan");
            System.out.print("Enter choice: ");
            int escort = input.nextInt();

            System.out.println("\n===== VOTING SUMMARY =====");

            // PRESIDENT RESULT
            if (president == 1)
                System.out.println("President: Alice");
            else if (president == 2)
                System.out.println("President: Ben");
            else
                System.out.println("President: Carla");

            // VICE PRESIDENT RESULT
            if (vice == 1)
                System.out.println("Vice President: David");
            else if (vice == 2)
                System.out.println("Vice President: Ella");
            else
                System.out.println("Vice President: Frank");

            // SECRETARY RESULT
            if (secretary == 1)
                System.out.println("Secretary: Grace");
            else if (secretary == 2)
                System.out.println("Secretary: Henry");
            else
                System.out.println("Secretary: Ivy");

            // TREASURER RESULT
            if (treasurer == 1)
                System.out.println("Treasurer: Jack");
            else if (treasurer == 2)
                System.out.println("Treasurer: Kate");
            else
                System.out.println("Treasurer: Leo");

            // AUDITOR RESULT
            if (auditor == 1)
                System.out.println("Auditor: Mia");
            else if (auditor == 2)
                System.out.println("Auditor: Noah");
            else
                System.out.println("Auditor: Olivia");

            // ESCORT RESULT
            if (escort == 1)
                System.out.println("Escort: Paul");
            else if (escort == 2)
                System.out.println("Escort: Queenie");
            else
                System.out.println("Escort: Ryan");

        } 
        else {
            System.out.println("Invalid age input.");
        }

        input.close();
    }