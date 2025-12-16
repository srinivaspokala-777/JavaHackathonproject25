package java_project;
public class PersonalLoan extends Loan {

    public PersonalLoan(double principal, double annualRate, int months) {
        super(principal, annualRate, months);
    }
    public String getLoanType() {
        return "Personal Loan";
    }
}