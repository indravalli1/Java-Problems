// 3.Salary Breakdown Calculator
import java.util.Scanner;
    public class SalaryBreakdown {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Basic Salary: ");
            double basicSalary = sc.nextDouble();

            double houseRentAllowance = basicSalary * 0.20;
            double dearnessAllowance = basicSalary * 0.10;
            double deductionAmount = basicSalary * 0.08;

            double grossSalary = basicSalary + houseRentAllowance + dearnessAllowance;

            double netSalary = grossSalary - deductionAmount;

            System.out.println("Basic Salary = " + basicSalary);
            System.out.println("House Rent Allowance = " + houseRentAllowance);
            System.out.println("Dearness Allowance = " + dearnessAllowance);
            System.out.println("Gross Salary = " + grossSalary);
            System.out.println("Deduction = " + deductionAmount);
            System.out.println("Net Salary = " + netSalary);
        }
    }

