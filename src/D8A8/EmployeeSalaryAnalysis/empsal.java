package D8A8.EmployeeSalaryAnalysis;

import java.util.Arrays;
import java.util.List;

public class empsal {
    public static void main(String[] args) {
        List<Integer> salaries = Arrays.asList(12000, 35000, 15000, 22000);
        int totalPayroll = salaries.stream()
                .filter(s -> s > 30000)
                .map(s -> s + (s * 10 / 100))
                .reduce(0, Integer::sum);

        System.out.println("Total Payroll After Bonus = " + totalPayroll);
    }
}
