import java.io.*;
import java.util.*;

public class main {
    static final int SUBJECTS = 5;
    static final String FILE_NAME = "student_record.txt";
    static String studentName = "";
    static int[] marks = new int[SUBJECTS];
    static boolean hasRecord = false;

    public static void main(String[] args) {
        loadFromFile();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\n=== Marks & Grade Calculator ===\n1. Enter Marks\n2. Calculate Result\n3. Highest & Lowest Subject\n4. Sort Marks (High to Low)\n5. Search Mark\n6. Save & Exit\nChoose an option: ");
            if (!sc.hasNextInt()) { System.out.println("Invalid number."); sc.next(); continue; }
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> enterMarks(sc);
                case 2 -> calculateResult();
                case 3 -> findHighestLowest();
                case 4 -> sortMarks();
                case 5 -> searchMark(sc);
                case 6 -> { saveToFile(); System.out.println("Saved and exited."); sc.close(); return; }
                default -> System.out.println("Invalid option. Try 1 to 6.");
            }
        }
    }

    static boolean noRecord() {
        if (!hasRecord) System.out.println("No record found. Enter marks first.");
        return !hasRecord;
    }

    static void enterMarks(Scanner sc) {
        System.out.print("Enter student name: ");
        studentName = sc.nextLine().trim();
        for (int i = 0; i < SUBJECTS; i++) {
            while (true) {
                System.out.print("Enter marks for Subject " + (i + 1) + " (0-100): ");
                if (sc.hasNextInt()) {
                    int m = sc.nextInt(); sc.nextLine();
                    if (m >= 0 && m <= 100) { marks[i] = m; break; }
                } else sc.next();
                System.out.println("Invalid! Enter 0-100.");
            }
        }
        hasRecord = true;
        System.out.println("Marks recorded successfully for " + studentName + ".");
    }

    static void calculateResult() {
        if (noRecord()) return;
        int total = Arrays.stream(marks).sum();
        double pct = (double) total / SUBJECTS;
        System.out.printf("\nStudent: %s | Total: %d/%d | Percentage: %.2f%% | Grade: %s\n", studentName, total, SUBJECTS * 100, pct, getGrade(pct));
    }

    static String getGrade(double p) {
        return p >= 90 ? "A+" : p >= 80 ? "A" : p >= 70 ? "B" : p >= 60 ? "C" : p >= 50 ? "D" : "F";
    }

    static void findHighestLowest() {
        if (noRecord()) return;
        int max = 0, min = 0;
        for (int i = 1; i < SUBJECTS; i++) {
            if (marks[i] > marks[max]) max = i;
            if (marks[i] < marks[min]) min = i;
        }
        System.out.println("Highest: Subject " + (max + 1) + " (" + marks[max] + ") | Lowest: Subject " + (min + 1) + " (" + marks[min] + ")");
    }

    static void sortMarks() {
        if (noRecord()) return;
        int[] copy = Arrays.copyOf(marks, SUBJECTS);
        Arrays.sort(copy);
        System.out.print("Sorted (High to Low): ");
        for (int i = SUBJECTS - 1; i >= 0; i--) System.out.print(copy[i] + (i > 0 ? ", " : "\n"));
    }

    static void searchMark(Scanner sc) {
        if (noRecord()) return;
        System.out.print("Enter mark to search: ");
        if (!sc.hasNextInt()) { sc.next(); return; }
        int target = sc.nextInt(); sc.nextLine();
        boolean found = false;
        for (int i = 0; i < SUBJECTS; i++)
            if (marks[i] == target) { System.out.println("Found in Subject " + (i + 1)); found = true; }
        if (!found) System.out.println("Mark not found.");
    }

    static void saveToFile() {
        if (!hasRecord) return;
        try (PrintWriter pw = new PrintWriter(FILE_NAME)) {
            pw.println(studentName);
            for (int m : marks) pw.print(m + " ");
        } catch (Exception e) { System.out.println("Save error."); }
    }

    static void loadFromFile() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;
        try (Scanner fs = new Scanner(f)) {
            studentName = fs.nextLine().trim();
            for (int i = 0; i < SUBJECTS && fs.hasNextInt(); i++) marks[i] = fs.nextInt();
            hasRecord = true;
        } catch (Exception e) { System.out.println("Load error."); }
    }
}