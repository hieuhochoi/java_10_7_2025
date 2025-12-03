import java.util.*;

public class bai03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap canh 1 cua hinh lap phuong: ");
        int n = sc.nextInt();

        System.out.print("the tich hlp = " + Math.pow(n, 3));
        sc.close();
    }
}