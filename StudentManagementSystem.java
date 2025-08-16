package Collection;

import java.util.*;

public class StudentManagementSystem {
    public static void main(String[] args) {

        List<Student> allStudents = new ArrayList<>();

        Student s1 = new Student(1, "Afroza", "Software Engineering");
        Student s2 = new Student(2, "Arishba", "Mechanical Engineering");
        Student s3 = new Student(3, "Rohan", "Electrical Engineering");
        Student s4 = new Student(4, "Aurora", "Physics");
        Student s5 = new Student(5, "Ahaan", "Mathematics");

        Collections.addAll(allStudents, s1, s2, s3, s4, s5);

        System.out.println("all students:");
        for (Student s : allStudents) {
            System.out.println(s);
        }

        Student newStudent = new Student(6, "Mira", "Biology");
        allStudents.add(2, newStudent);
        System.out.println("\nafter adding Mira at index 2:");
        for (Student s : allStudents) {
            System.out.println(s);
        }

        allStudents.remove(4);
        System.out.println("\nafter removing student at index 4:");
        for (Student s : allStudents) {
            System.out.println(s);
        }

        Set<Student> courseEnrollment = new HashSet<>();
        courseEnrollment.add(s1);
        courseEnrollment.add(s2);
        courseEnrollment.add(s3);

        boolean added = courseEnrollment.add(s1);
        System.out.println("\ntrying to add duplicate student (Afroza): " + (added ? " Added" : "Not Added"));

        System.out.println("is Arishba enrolled? " + courseEnrollment.contains(s2));

        System.out.println("\nenrolled students:");
        for (Student s : courseEnrollment) {
            System.out.println(s);
        }

        Map<Integer, Student> studentMap = new HashMap<>();
        for (Student s : allStudents) {
            studentMap.put(s.getStudentId(), s);
        }

        int lookupId = 3;
        Student found = studentMap.get(lookupId);
        System.out.println("\nlooking up student with ID " + lookupId + ":");
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("student not found.");
        }
    }
}

