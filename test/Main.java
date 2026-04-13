import java.util.ArrayList;
import java.util.List;

class Student {
    private String id;
    private String name;
    private double score;

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    // Getter methods (Tính đóng gói trong OOP)
    public String getId() { return id; }
    public String getName() { return name; }
    public double getScore() { return score; }

    // Dùng toString thay cho hàm display()
    @Override
    public String toString() {
        return String.format("ID: %-4s | Name: %-6s | Score: %.1f", id, name, score);
    }
}

class StudentManager {
    private List<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        if (s != null) {
            students.add(s);
        }
    }

    // API public để bên ngoài gọi gọn gàng, không lộ tham số low/high
    public void sortStudentsByScore() {
        if (students != null && students.size() > 1) {
            quickSort(0, students.size() - 1);
        }
    }

    // Hàm quickSort để private vì đây là logic xử lý nội bộ
    private void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    private int partition(int low, int high) {
        double pivot = students.get(high).getScore();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (students.get(j).getScore() > pivot) { // Sắp xếp giảm dần
                i++;
                swap(i, j);
            }
        }
        swap(i + 1, high);
        return i + 1;
    }

    private void swap(int i, int j) {
        Student temp = students.get(i);
        students.set(i, students.get(j));
        students.set(j, temp);
    }

    public void displayRanking() {
        System.out.println("\n=== STUDENT RANKING ===");
        if (students.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        int rank = 1;          // Số đếm tịnh tiến
        int displayRank = 1;   // Thứ hạng thực tế in ra màn hình
        double prevScore = students.get(0).getScore();

        for (Student s : students) {
            // Xử lý những người đồng hạng (cùng điểm)
            if (s.getScore() < prevScore) {
                displayRank = rank;
                prevScore = s.getScore();
            }
            System.out.println("Rank " + displayRank + ": " + s.toString());
            rank++;
        }
    }
    
    public int size() {
        return students.size();
    }
}

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        
        // Thêm dữ liệu
        manager.addStudent(new Student("S01", "An", 8.5));
        manager.addStudent(new Student("S02", "Binh", 9.2));
        manager.addStudent(new Student("S03", "Cuong", 7.8));
        manager.addStudent(new Student("S04", "Dung", 9.5));
        manager.addStudent(new Student("S05", "Hoa", 8.9));
        manager.addStudent(new Student("S06", "Lan", 8.9)); // Cố tình thêm trùng điểm để test đồng hạng

        // Sắp xếp
        manager.sortStudentsByScore();

        // Hiển thị kết quả
        manager.displayRanking();
    }
}
