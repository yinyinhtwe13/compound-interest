import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args){
       double principalAmount;
       double interestRate;
       int timesCompounded;
       int year;
       double compoundInterest;

        Scanner input= new Scanner(System.in);

        System.out.print("Enter the principal amount: $");
        principalAmount=input.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        interestRate=input.nextDouble();

        System.out.print("Enter the # of times compounded per year: ");
        timesCompounded=input.nextInt();

        System.out.print("Enter the # of years: ");
        year=input.nextInt();

        compoundInterest=principalAmount*Math.pow(1+interestRate/100.0/timesCompounded,year*timesCompounded);
        System.out.printf("The amount after %d year is $%f",year,compoundInterest);

        input.close();
    }
}
