public class Lab_04_02_YearlyMaintenanceCost {
    void main(){
        double spring = 100;
        double summer = 150;
        double fall = 100;
        double winter = 200;

        double yearlyCost = spring + summer + fall + winter;

        System.out.print("With a Spring maintenance cost of $" + spring + ", a Summer maintenance cost of $" + summer + ", a Fall maintenance cost of $" + fall + ", and a Winter maintenance cost of $" + winter + ", The total yearly maintenance cost would be $" + yearlyCost);
    };
}
