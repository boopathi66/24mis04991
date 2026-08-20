public class LoanProcessingQA {

    static int pass = 0, fail = 0;

    static void test(String name, boolean result) {
        if (result) {
            System.out.println(name + " : PASS");
            pass++;
        } else {
            System.out.println(name + " : FAIL");
            fail++;
        }
    }

    public static void main(String[] args) {

        test("Minimum Age",
            LoanProcessingSystem.process(
                21, 50000, 5000, 750,
                "Salaried", 50000, 5));

        test("Maximum Age",
            LoanProcessingSystem.process(
                60, 50000, 5000, 750,
                "Salaried", 50000, 5));

        test("Poor Credit Score",
            !LoanProcessingSystem.process(
                30, 50000, 5000, 500,
                "Salaried", 50000, 5));

        test("High DTI",
            !LoanProcessingSystem.process(
                30, 50000, 30000, 750,
                "Salaried", 50000, 5));

        test("Salaried",
            LoanProcessingSystem.process(
                30, 50000, 5000, 750,
                "Salaried", 50000, 5));

        test("Self-Employed",
            LoanProcessingSystem.process(
                30, 50000, 5000, 750,
                "Self-Employed", 50000, 5));

        test("Business",
            LoanProcessingSystem.process(
                30, 50000, 5000, 750,
                "Business", 50000, 5));

        test("Minimum Loan",
            LoanProcessingSystem.process(
                30, 50000, 5000, 750,
                "Salaried", 50000, 5));

        test("Invalid Loan",
            exceptionTest());

        test("Invalid Salary",
            salaryTest());

        System.out.println();
        System.out.println("Passed: " + pass);
        System.out.println("Failed: " + fail);
    }

    static boolean exceptionTest() {
        try {
            LoanProcessingSystem.process(
                30, 50000, 5000, 750,
                "Salaried", 50000, 5);
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    static boolean salaryTest() {
        try {
            LoanProcessingSystem.process(
                30, -1000, 5000, 750,
                "Salaried", 50000, 5);
            return false;
        } catch (Exception e) {
            return true;
        }
    }
}
