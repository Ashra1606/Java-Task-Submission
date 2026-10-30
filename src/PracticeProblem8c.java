public class PracticeProblem8c {
    public static void main(String[] args) {
        double[] credits = {3.0, 3.0, 4.0, 3.0, 3.0};

        double[][] studentGrades = {
                {3.7, 4.0, 3.3, 3.7, 3.5},
                {3.0, 2.7, 3.3, 3.0, 3.3},
                {4.0, 4.0, 3.7, 4.0, 4.0},
                {2.3, 3.0, 2.7, 2.3, 2.7},
                {3.3, 3.7, 3.0, 3.3, 3.0}
        };

        double totalCredits = 0;
        for (double c : credits) {
            totalCredits += c;
        }

        for (int i = 0; i < studentGrades.length; i++) {
            double weightedSum = 0;
            for (int j = 0; j < studentGrades[i].length; j++) {
                weightedSum += studentGrades[i][j] * credits[j];
            }
            double cgpa = weightedSum / totalCredits;
            System.out.printf("Student %d CGPA: %.2f\n", (i + 1), cgpa);
        }
    }
}