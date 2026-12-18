public class Exercise11_SalaryCalculator {

    public static void main(String[] args){

        double salary = 2500.0;
        double increasePercentage = 10.0;
        double increase = (salary * increasePercentage) / 100.0;
        double finalSalary = salary + increase;

        System.out.println("Original Salary: " + salary);
        System.out.printf("Increase Percentage:  %.1f%%%n", increasePercentage);
        System.out.println("Increase Amount: " + increase);
        System.out.println("Final Salary: " + finalSalary);

    }
}