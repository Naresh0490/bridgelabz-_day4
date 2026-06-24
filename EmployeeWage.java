package com.bridge;

public class EmployeeWage
{
    public static void main(String[] args)
    {
        System.out.println("Welcome to Employee Wage Computation");

        final int IS_FULL_TIME = 1;
        final int IS_PART_TIME = 2;
        final int EMP_RATE_PER_HOUR = 20;
        final int FULL_DAY_HOUR = 8;
        final int PART_TIME_HOUR = 4;
        final int NUM_OF_WORKING_DAYS = 20;
        final int MAX_HRS_IN_MONTH = 100;

        // UC1
        int attendance = (int)(Math.random() * 2);

        if(attendance == 1)
        {
            System.out.println("Employee Present");
        }
        else
        {
            System.out.println("Employee Absent");
        }

        // UC2
        int dailyWage = FULL_DAY_HOUR * EMP_RATE_PER_HOUR;
        System.out.println("Daily Wage : " + dailyWage);

        // UC3 + UC4
        int empCheck = (int)(Math.random() * 3);
        int empHrs = 0;

        switch(empCheck)
        {
            case IS_FULL_TIME:
                empHrs = FULL_DAY_HOUR;
                System.out.println("Full Time Employee");
                break;

            case IS_PART_TIME:
                empHrs = PART_TIME_HOUR;
                System.out.println("Part Time Employee");
                break;

            default:
                empHrs = 0;
                System.out.println("Employee Absent");
        }

        int wage = empHrs * EMP_RATE_PER_HOUR;
        System.out.println("Employee Wage : " + wage);

        // UC5
        int monthlyWage = 0;

        for(int day = 1; day <= NUM_OF_WORKING_DAYS; day++)
        {
            int random = (int)(Math.random() * 3);
            int hrs = 0;

            switch(random)
            {
                case IS_FULL_TIME:
                    hrs = FULL_DAY_HOUR;
                    break;

                case IS_PART_TIME:
                    hrs = PART_TIME_HOUR;
                    break;

                default:
                    hrs = 0;
            }

            monthlyWage += hrs * EMP_RATE_PER_HOUR;
        }

        System.out.println("Monthly Wage : " + monthlyWage);

        // UC6
        int totalEmpHrs = 0;
        int totalWorkingDays = 0;

        while(totalEmpHrs <= MAX_HRS_IN_MONTH &&
              totalWorkingDays < NUM_OF_WORKING_DAYS)
        {
            totalWorkingDays++;

            int random = (int)(Math.random() * 3);
            int hrs = 0;

            switch(random)
            {
                case IS_FULL_TIME:
                    hrs = FULL_DAY_HOUR;
                    break;

                case IS_PART_TIME:
                    hrs = PART_TIME_HOUR;
                    break;

                default:
                    hrs = 0;
            }

            totalEmpHrs += hrs;
        }

        int totalSalary = totalEmpHrs * EMP_RATE_PER_HOUR;
        System.out.println("Total Wage Till Condition : " + totalSalary);
    }
}