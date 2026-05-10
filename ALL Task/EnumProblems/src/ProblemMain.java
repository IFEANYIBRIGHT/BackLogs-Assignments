import java.util.Scanner;

public class ProblemMain {

    public static void main(String[] args) {

        Person person = new Person();

        Scanner input = new Scanner(System.in);

        System.out.println("Enter problem name:");
        String name = input.nextLine();

        System.out.println("Enter description:");
        String description = input.nextLine();

        System.out.println("Enter type (FINANCIAL, SPIRITUAL, EDUCATIONAL, BUSINESS, TECHNICAL):");
        String typeInput = input.nextLine().toUpperCase();

        ProblemType type = ProblemType.valueOf(typeInput);

         Problems problem = new Problems(name, description, type);

         person.addProblems(problem);

        System.out.println("Problem added successfully.");

        System.out.println("Total problems: " + person.countProblem());
    }
}