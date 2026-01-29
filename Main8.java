package lab3.pkg2;

public class Main8 {
    public static void main(String[] args) {
        bai8 b = new bai8();

        b.input();
        b.display();

        if (b.isExpensive()) {
            System.out.println("Sach ca gia cao");
        }

        if (b.isOldBook()) {
            System.out.println("Sach xuat ban truoc nam 2015");
        }
    }
}
