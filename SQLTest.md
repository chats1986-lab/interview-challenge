### A table has two columns id and name. write a sql to select id(s) that are having duplicate names.

Table: Family
+----+---------+
| id | name    |
+----+---------+
| 1  | Chethan |
| 2  | Gowri   |
| 3  | Hritvik |
| 4  | Gowri   |
| 5  | Chethan |
+----+---------+

### Solution: Using Subquery (Nested Query)

SELECT id
FROM Family
WHERE name IN (
    SELECT name
    FROM Family
    GROUP BY name
    HAVING COUNT(*) > 1
)

### Execution phase:
### Step1: Inner Query Executes First

SELECT name
FROM FROM Family
GROUP BY name
HAVING COUNT(*) > 1;

This returns 
Chethan
Gowri

### Step2: Outer Query Uses That Result
SELECT id
FROM Family
WHERE name IN ('Chethan', 'Gowri');

### Output: The outer query filters rows whose names exist in that duplicate set.
+----+---------+
| id | name    |
+----+---------+
| 1  | Chethan |
| 2  | Gowri   |
| 4  | Gowri   |
| 5  | Chethan |
+----+---------+

### Note: Hritvik is excluded because it appears only once