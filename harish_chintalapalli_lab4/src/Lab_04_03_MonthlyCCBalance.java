public class Lab_04_03_MonthlyCCBalance {
    void main(){
        double interestRate = 0.17;
        double balance = 5000;

        double oneMonthBalance = balance + (balance*interestRate);
        double twoMonthBalance = oneMonthBalance + (oneMonthBalance*interestRate);
        System.out.println("After one month of interest, your credit card balance would be $" + oneMonthBalance);
        System.out.println("After two months of interest, your credit card balance would be $" + twoMonthBalance);
    }
}
