import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Moi ban nhap vao so luong san pham: ");
        n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Loi: So san pham phai > 0 ");
            return;
        }
        List<Double> priceProduct = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap gia san pham " + (i + 1) + ": ");
            double price = sc.nextDouble();
            priceProduct.add((double) price);
        }

        int sumProduct = 0;
        int avgProduct = 0;
        for (int i = 0; i < priceProduct.size(); i++) {
            sumProduct += priceProduct.get(i);
        }
        for (int i = 0; i < priceProduct.size(); i++) {
            avgProduct = sumProduct / priceProduct.size();
        }
        int flag = 0;
        for (int i = 0; i < priceProduct.size(); i++) {
            if (priceProduct.get(i) > 1000000) {
                flag++;
            }
        }
        int flag1 = 0;
        for (int i = 0; i < priceProduct.size(); i++) {
            if (priceProduct.get(i) < 100.000) {
                flag1++;
            }
        }

        Set<Double> setPrice = Set.copyOf(priceProduct);

        System.out.println("Tong gia tri hang hoa la: " + sumProduct);
        System.out.println("Gia tri trung binh: " + avgProduct);
        System.out.println("So san pham co gia > 1.000.000: " + flag);
        System.out.println("So san pham co gia < 100.000: " + flag1);
        System.out.println("Cac muc gia khac nhau la: " + setPrice);
        System.out.println("So muc gia khac nhau la: " + setPrice.size());

    }
}
