import java.util.Scanner;

public class Lab32 {
    int id;
    String name;
    double score;

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập id: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập tên: ");
        name = sc.nextLine();

        System.out.print("Nhập điểm: ");
        score = sc.nextDouble();
    }

    void display() {
        System.out.println("ID: " + id + " - Name: " + name + " - Score: " + score);
    }

    boolean isPass() {
        return score >= 5;
    }

    // 🔥 THÊM ĐOẠN NÀY
    public static void main(String[] args) {
        Lab32 sv = new Lab32();
        sv.input();
        sv.display();

        if (sv.isPass()) {
            System.out.println("SINH VIEN DAT");
        } else {
            System.out.println("SINH VIEN KHONG DAT");
        }
    }
}
