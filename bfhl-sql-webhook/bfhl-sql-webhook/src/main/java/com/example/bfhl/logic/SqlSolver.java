package com.example.bfhl.logic;

public final class SqlSolver {

    private SqlSolver() {
    }

    // Picks which final SQL query to return
    public static String buildFinalQuery(String regNo) {
        int lastTwo = lastTwoDigits(regNo);
        boolean isOdd = (lastTwo % 2 != 0);

        if (isOdd) {
            // Question 1 goes here
            return "SELECT \r\n" + //
                    "    p.AMOUNT AS SALARY,\r\n" + //
                    "    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,\r\n" + //
                    "    TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,\r\n" + //
                    "    d.DEPARTMENT_NAME\r\n" + //
                    "FROM \r\n" + //
                    "    PAYMENTS p\r\n" + //
                    "JOIN \r\n" + //
                    "    EMPLOYEE e ON p.EMP_ID = e.EMP_ID\r\n" + //
                    "JOIN \r\n" + //
                    "    DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID\r\n" + //
                    "WHERE \r\n" + //
                    "    DAY(p.PAYMENT_TIME) <> 1\r\n" + //
                    "ORDER BY \r\n" + //
                    "    p.AMOUNT DESC\r\n" + //
                    "LIMIT 1;\r\n" + //
                    "";
        } else {
            // Question 2 goes here
            return "SELECT \r\n" + //
                    "    e.EMP_ID,\r\n" + //
                    "    e.FIRST_NAME,\r\n" + //
                    "    e.LAST_NAME,\r\n" + //
                    "    d.DEPARTMENT_NAME,\r\n" + //
                    "    COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT\r\n" + //
                    "FROM \r\n" + //
                    "    EMPLOYEES e\r\n" + //
                    "JOIN \r\n" + //
                    "    DEPARTMENTS d ON e.DEPARTMENT_ID = d.DEPARTMENT_ID\r\n" + //
                    "LEFT JOIN \r\n" + //
                    "    EMPLOYEES e2 \r\n" + //
                    "    ON e.DEPARTMENT_ID = e2.DEPARTMENT_ID\r\n" + //
                    "   AND e2.AGE < e.AGE\r\n" + //
                    "GROUP BY \r\n" + //
                    "    e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, d.DEPARTMENT_NAME\r\n" + //
                    "ORDER BY \r\n" + //
                    "    e.EMP_ID DESC;\r\n" + //
                    "";
        }
    }

    // Extract last two digits of the regNo (example: REG12347 → 47)
    static int lastTwoDigits(String regNo) {
        String digits = regNo.replaceAll("\\D+", ""); // keep only numbers
        if (digits.isEmpty())
            return 0;
        String last = digits.length() >= 2 ? digits.substring(digits.length() - 2) : digits;
        return Integer.parseInt(last);
    }
}
