import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentRegistrationSystem {
    public static void main(String[] args) {
        StudentRegSystem system = new StudentRegSystem();
        system.showMenu();
    }
}

class Subject implements Serializable {
    private String subjectName;
    private String subjectCode;

    public Subject(String subjectName, String subjectCode) {
        this.subjectName = subjectName;
        this.subjectCode = subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    @Override
    public String toString() {
        return "Subject: " + subjectName + " {Code: " + subjectCode + "}";
    }
}

class Student implements Serializable {
    private String name;
    private int age;
    private String grade;
    private ArrayList<Subject> subjects = new ArrayList<>();

    public Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public void removeSubject(String subjectCode) {
        subjects.removeIf(subject -> subject.getSubjectCode().equalsIgnoreCase(subjectCode));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(name).append(" Age: ").append(age).append(" Grade: ").append(grade).append("\n");
        if (!subjects.isEmpty()) {
            sb.append("Subjects: \n");
            for (Subject subject : subjects) {
                sb.append(" -").append(subject).append("\n");
            }
        } else {
            sb.append("No subject registered \n");
        }
        return sb.toString();
    }

    public void addSubject(Subject subject) {
        if (subject != null) {
            subjects.add(subject);
        } else {
            System.out.println("Subject cannot be null");
        }
    }
}

class StudentRegSystem {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private static final String FILE_NAME = "student.txt";

    public void addStudent() {
        System.out.println("Enter student Name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.println("Name cannot be empty, Please enter a valid name!");
            name = scanner.nextLine().trim();
        }

        int age = 0;
        while (true) {
            try {
                System.out.println("Enter student age: ");
                age = Integer.parseInt(scanner.nextLine().trim());
                if (age <= 0) {
                    System.out.println("Age must be a positive number, Please try again!!");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please Enter a valid number for age");
            }
        }

        System.out.println("Enter student Grade & Section: ");
        String grade = scanner.nextLine().trim();
        while (grade.isEmpty()) {
            System.out.println("Grade and Section can't be empty. Please enter a valid grade & section");
            grade = scanner.nextLine();
        }
        Student student = new Student(name, age, grade);
        addSubjectToStudent(student);
        students.add(student);
        System.out.println("Student added successfully!! ");
    }

    private void addSubjectToStudent(Student student) {
        String[] subjectNames = { "MATH", "SCIENCE", "ENGLISH", "HISTORY", "RELIGION", "HEALTH/PHYSICAL EDUCATION" };
        String[] subjectCodes = { "MATH01", "SCI01", "ENG01", "HIST01", "REL01", "HPE01" };

        for (int i = 0; i < subjectNames.length && i < subjectCodes.length; i++) {
            Subject subject = new Subject(subjectNames[i], subjectCodes[i]);
            student.addSubject(subject);
            System.out.println("Subject added successfully");
        }
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet");
        } else {
            System.out.println("Registered students");
            for (Student student : students) {
                System.out.println("**********************************");
                System.out.println(student);
                System.out.println("**********************************");

            }
        }
    }

    public void updateStudent() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet!");
            return;
        }
        System.out.println("Enter the name of the Student to update");
        String name = scanner.nextLine().trim();
        boolean found = false;

        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                found = true;
                System.out.println("Enter new Name (or press Enter to keep current):");
                String newName = scanner.nextLine();
                if (!newName.isEmpty()) {
                    student.setName(newName);
                }
                while (true) {
                    try {
                        System.out.println("Enter new age (or press Enter to keep current age):");
                        String newAgeInput = scanner.nextLine().trim();
                        if (!newAgeInput.isEmpty()) {
                            int newAge = Integer.parseInt(newAgeInput);
                            if (newAge <= 0) {
                                System.out.println("Age must be a positive number, Please try again!!");
                            } else {
                                student.setAge(newAge);
                                break;
                            }
                        } else {
                            break;
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input. Please enter a valid number for age.");
                    }
                }
                System.out.println("Enter new Grade (or press Enter to keep current grade):");
                String newGrade = scanner.nextLine().trim();
                if (!newGrade.isEmpty()) {
                    student.setGrade(newGrade);
                }
                System.out.println("Student updated successfully!!");
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found!!");
        }
    }

    public void deleteStudent() {
        if (students.isEmpty()) {
            System.out.println("No student registered yet.");
            return;
        }
        System.out.println("Enter the name of the Student to delete");
        String name = scanner.nextLine().trim();
        boolean found = false;

        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                students.remove(student);
                System.out.println("Student deleted successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found!!");
        }
    }

    public void saveStudentToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
            System.out.println("Student saved to file");
        } catch (IOException e) {
            System.out.println("Error saving student data: " + e.getMessage());
        }
    }

    public void loadStudentFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (ArrayList<Student>) ois.readObject();
            System.out.println("Student data loaded from file");
        } catch (FileNotFoundException e) {
            System.out.println("No existing student data found. Starting with an empty list");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading student data: " + e.getMessage());
        }
    }

    public void showMenu() {
        loadStudentFromFile();
        while (true) {
            System.out.println("===================================================");
            System.out.println("Student Registration System");
            System.out.println("Please select an option:");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Save Students to File");
            System.out.println("6. Load Students from File");
            System.out.println("7. Exit");
            System.out.println("===================================================");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        displayStudents();
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        saveStudentToFile();
                        break;
                    case 6:
                        loadStudentFromFile();
                        break;
                    case 7:
                        System.out.println("Exiting the system. Goodbye!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
            } catch (Exception e) {
                // Handle other exceptions
            }
        }
    }
}