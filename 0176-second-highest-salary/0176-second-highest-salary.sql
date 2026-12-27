-- # Write your MySQL query statement below
-- SELECT salary as SecondHighestSalary FROM Employee
-- where salary < (SELECT MAX(salary) from Employee);
-- Order by salary desc;
-- limit 2;

SELECT MAX(salary) AS SecondHighestSalary
FROM Employee
WHERE salary < (
    SELECT MAX(salary)
    FROM Employee
);