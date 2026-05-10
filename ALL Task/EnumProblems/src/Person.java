import java.util.ArrayList;

public class Person {
    private Problems personProb = new Problems("Rent Wahala","Money Never Come",ProblemType.BUSINESS);
    ArrayList<Problems>problems = new ArrayList<>();

public void addProblems(Problems prob){
    problems.add(prob);
    System.out.println("Problem Added");
}
public void solveProblem(String solveProb) {
    for (Problems prob : problems) {
        if (solveProb.equals(problems)) {
            problems.remove(solveProb);
            personProb.isSolved();
        } else {
            System.out.println("problem is not solved ");
        }
    }
}
public int countProblem(){
    return problems.size();
}



}
