/**
 * Updates city from "Mumbai" to "Delhi" for all students in the list.
 *
 * @param students ArrayList of Student objects
 * @return number of students updated
 */

import java.util.ArrayList;


public class TestUpdateStudentCity {
    public static void main(String [] args){
        try {
            ArrayList<Student> students = new ArrayList<>();
            students.add(new Student("Chethan", "Mumbai"));
            students.add(new Student("Gowri", "Bengaluru"));
            students.add(new Student("Hritvik", "Mangalore"));

            // Invoke the city update method
            int count = UpdateStudentCity.updateCity(students);

            // Display result
            System.out.println("Number of students udpated: " + count);
            System.out.println("Updated student list:");
            for(Student s: students){
                System.out.println(s);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }

    }
}

// Helper Class
class Student {
    private String name;
    private String city;

    public Student(String name, String city) {
        this.name = name;
        this.city = city;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for city
    public String getCity() {
        return city;
    }

    // Setter for city
    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', city='" + city + "'}";
    }
}

class UpdateStudentCity {

    public static int updateCity(ArrayList<Student> students) {

        // Validation Check
        if (students == null) {
            throw new IllegalArgumentException("Student list must not be null");
        }

        // Check for empty list
        if (students.isEmpty()) {
            System.out.println("No students to update.");
            return 0;
        }

        // Initialize a counter to track the city updates
        int updatedCount = 0;

        for(Student s : students){
            // If City is "Mumbai", update to "Delhi"
            if("Mumbai".equalsIgnoreCase(s.getCity())){
                s.setCity("Delhi");
                updatedCount++;
            }
        }

        return updatedCount;
    }
    
}


/*
Example of iteration:
Input students:
[Chethan-Mumbai, Gowri-Bengaluru, Hritvik-Mangalore]

Iteration 1: Chethan -> Mumbai => update to Delhi (count=1)
Iteration 2: Gowri -> Bengaluru => no change
Iteration 3: Hritvik -> Mangalore => no change
Final updated count = 1

Time Complexity => O(n) one pass through the list of students
Space Complexity => O(1) Only a counter variable used, list updated in-place
*/