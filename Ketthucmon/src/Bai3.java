import java.util.Scanner;
import java.util.Stack;

public class Bai3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap bieu thuc (nhap chuoi): ");
        String str = sc.nextLine();
        if (str.isEmpty()) {
            System.out.println("Loi: Chuoi khong hop le");
            return;
        }
        Stack<Integer> stack = new Stack<>();
        int num = 0;
        char operator = '+';
        for (int i = 0; i < str.length(); i++) {
            char count = str.charAt(i);
            if (Character.isDigit(count)) {
                num = num * 10 + (count - '0');
            }
            if (!Character.isDigit(count) || i == str.length() - 1) {
                if (operator == '+') {
                    stack.push(num);
                } else if (operator == '-') {
                    stack.push(-num);
                }
                operator = count;
                num = 0;
            }
        }
        int result = 0;
        while (!stack.isEmpty()) {
            result += stack.pop();
        }
        System.out.println("Gia tri cua bieu thuc : " + result);
    }
}
