package com.bfh.qualifier.service;

import org.springframework.stereotype.Service;

@Service
public class ProblemSolverService {

    public String solveProblem(String regNo) {

        // Extract only the numeric part of regNo (ex: REG72226 -> 72226)
        String digits = regNo.replaceAll("\\D+", "");

        // Take the last two digits to select the question
        int lastTwo = Integer.parseInt(digits.substring(digits.length() - 2));

        if (lastTwo % 2 != 0) {
            return solveQuestion1(); // ODD
        } else {
            return solveQuestion2(); // EVEN
        }
    }

    private String solveQuestion1() {
        return "SELECT 'QUESTION 1 RESULT HERE'";
    }

    private String solveQuestion2() {

        return "SELECT d.DEPARTMENT_NAME, " +
               "ROUND(AVG(TIMESTAMPDIFF(YEAR, e.DOB, CURRENT_DATE())), 2) AS AVERAGE_AGE, " +
               "GROUP_CONCAT(CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) " +
               "ORDER BY e.FIRST_NAME LIMIT 10 SEPARATOR ', ') AS EMPLOYEE_LIST " +
               "FROM DEPARTMENT d " +
               "JOIN EMPLOYEE e ON d.DEPARTMENT_ID = e.DEPARTMENT " +
               "JOIN PAYMENTS p ON e.EMP_ID = p.EMP_ID " +
               "WHERE p.AMOUNT > 70000 " +
               "GROUP BY d.DEPARTMENT_ID, d.DEPARTMENT_NAME " +
               "ORDER BY d.DEPARTMENT_ID DESC;";
    }
}
