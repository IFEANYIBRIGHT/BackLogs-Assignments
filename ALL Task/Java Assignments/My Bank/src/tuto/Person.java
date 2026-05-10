package tuto;

import java.util.Scanner;

import static java.lang.System.out;

public class Person {
    private String name;
    private String age;
    private String guardianName;
    private String getGuardianEmail;

//    public Person() {
//    }

    public Person(String name, String age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    public String getGetGuardianEmail() {
        return getGuardianEmail;
    }

    public void setGetGuardianEmail(String getGuardianEmail) {
        this.getGuardianEmail = getGuardianEmail;
    }

    @Override
    public String toString() {
        return
                "name='" + name + '\'' +
                ", age='" + age ;
    }
}

class Main{
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String name = collectInput(sc, "Enter name: ");
        String age = collectInput(sc, "Enter age: ");
        Person person = new Person(name, age);
        out.println(person.getAge()   b  ,0
        );
    }

    public static String collectInput(Scanner scanner, String prompt){
        out.print(prompt);
        return scanner.nextLine();
    }
}
