# Write your MySQL query statement below
SELECT D.name as Department, E.name as Employee, E.salary as Salary from
Employee E
join Department D
ON E.departmentId = D.id
Join (
    SELECT departmentId, Max(salary) as maxSal 
        From Employee
        Group By departmentId
    )M
    On E.departmentId = M.departmentId
    And E.salary = M.maxSal;

