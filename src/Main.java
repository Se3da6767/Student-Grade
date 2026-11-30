import java.util.Scanner;

public class Main {
    public static void main(String[] args){

    Scanner input = new Scanner(System.in);
        String[] names = new String[5];
        int[][] grades = new int[5][3];
        int choice;

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter student " + (i + 1) + " name: ");
            names[i] = input.nextLine();
        }

        for (int i = 0; i < names.length; i++) {
            System.out.println("Enter grades for " + names[i]);
            for (int j = 0; j < grades[i].length; j++) {
                int grade;
                do {
                    System.out.print("Subject " + (j + 1) + ": ");
                    grade = input.nextInt();
                    if (grade < 0 || grade > 100) {
                        System.out.println("Invalid grade.");
                    }
                } while (grade < 0 || grade > 100);
                grades[i][j] = grade;
            }
        }

        do {
            System.out.println("----------- Student Grades ------------");
            System.out.println("0- Exit");
            System.out.println("1- Show All Students names");
            System.out.println("2- Show all Students grades in each subject");
            System.out.println("3- Search Student by name");
            System.out.println("4- Count Passed Students");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1 -> {
                    for (int i = 0; i < names.length; i++) {
                        System.out.println(names[i]);
                    }
                }
                case 2 -> {
                    for (int i = 0; i < names.length; i++) {
                        System.out.println(names[i]);
                        for (int j = 0; j < grades[i].length; j++) {
                            int grade = grades[i][j];
                            char letter;
                            if (grade >= 85) {
                                letter = 'A';
                            } else if (grade >= 75) {
                                letter = 'B';
                            } else if (grade >= 65) {
                                letter = 'C';
                            } else if (grade >= 50) {
                                letter = 'D';
                            } else {
                                letter = 'F';
                            }
                            System.out.println("Subject " + (j + 1) + ": " + grade + " (" + letter + ")");
                        }
                    }
                    for (int j = 0; j < grades[0].length; j++) {
                        int sum = 0;
                        int max = grades[0][j];
                        for (int i = 0; i < names.length; i++) {
                            sum += grades[i][j];
                            if (grades[i][j] > max) {
                                max = grades[i][j];
                            }
                        }
                        double average = sum / (double) names.length;
                        System.out.println("Subject " + (j + 1) + " average: " + average);
                        System.out.println("Subject " + (j + 1) + " highest grade: " + max);
                    }
                }
                case 3 -> {
                    input.nextLine();
                    System.out.print("Enter student name: ");
                    String search = input.nextLine();
                    boolean found = false;
                    for (int i = 0; i < names.length; i++) {
                        if (!names[i].equalsIgnoreCase(search)) {
                            continue;
                        }
                        found = true;
                        System.out.println(names[i]);
                        for (int j = 0; j < grades[i].length; j++) {
                            System.out.println("Subject " + (j + 1) + ": " + grades[i][j]);
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found");
                    }
                }
                case 4 -> {
                    int passed = 0;
                    for (int i = 0; i < names.length; i++) {
                        int sum = 0;
                        for (int j = 0; j < grades[i].length; j++) {
                            sum += grades[i][j];
                        }
                        double average = sum / (double) grades[i].length;
                        if (average >= 50) {
                            passed++;
                        }
                    }
                    System.out.println("Passed students (average >= 50): " + passed);
                }
                case 0 -> System.out.println("Goodbye");
                default -> System.out.println("Invalid option");
            }
        } while (choice != 0);
    }
}
