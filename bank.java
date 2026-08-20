public class LoanProcessingSystem {

    static double emi(double p, double rate, int years) {
        double r = rate / 1200;
        int n = years * 12;
        return p * r * Math.pow(1 + r, n) /
               (Math.pow(1 + r, n) - 1);
    }

    static boolean process(int age, double salary, double existingLoan,
                           int credit, String job, double loan, int years) {

        if (age < 21 || age > 60)
            throw new IllegalArgumentException("Invalid age");

        if (salary <= 0)
            throw new IllegalArgumentException("Invalid salary");

        if (credit < 300 || credit > 900)
            throw new IllegalArgumentException("Invalid credit score");

        if (!job.equals("Salaried") &&
            !job.equals("Self-Employed") &&
            !job.equals("Business"))
            throw new IllegalArgumentException("Invalid employment");

        if (loan < 50000 || loan > 5000000)
            throw new IllegalArgumentException("Invalid loan amount");

        if (years <= 0 || years > 30)
            throw new IllegalArgumentException("Invalid tenure");

        double dti = existingLoan / salary * 100;

        if (credit < 600 || dti > 50 || existingLoan > salary * 20)
            return false;

        double eligible = salary * 40;

        if (job.equals("Self-Employed"))
            eligible = salary * 35;
        else if (job.equals("Business"))
            eligible = salary * 30;

        return loan <= eligible;
    }

    public static void main(String[] args) {

        int age = 30;
        double salary = 50000;
        double existingLoan = 5000;
        int credit = 750;
        String job = "Salaried";
        double loan = 500000;
        int years = 5;

        double dti = existingLoan / salary * 100;

        System.out.println("DTI: " + dti + "%");
        System.out.println("EMI: " + emi(loan, 8, years));
        System.out.println("Status: " +
                (process(age, salary, existingLoan,
                         credit, job, loan, years)
                        ? "Approved" : "Rejected"));
    }
}
