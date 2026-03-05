import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap danh sach email(nhapchuoi): ");
        String strEmail = sc.nextLine();

        if (strEmail.isEmpty()){
            System.out.println("Loi: Chuoi khong hop le");
            return;
        }
        String[] arrEmail = strEmail.split(";");
        Map<String, Boolean> mapEmail = new HashMap<>();

        int countDone = 0;
        int countFail = 0;

        for (String email : arrEmail) {
            if (email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
                mapEmail.put(email, true);
                countDone ++;
            } else {
                mapEmail.put(email, false);
                countFail ++;
            }
        }
        System.out.println("Tong so email nhap vao: " + arrEmail.length);
        System.out.println("Tong so email hop le: " + countDone);
        System.out.println("So email khong hop le: " + countFail);
        System.out.println("Email duoc sap xep theo alphabet: ");
        for (Map.Entry<String, Boolean> entry : mapEmail.entrySet()) {
            if (entry.getValue()) {
                System.out.println(entry.getKey());
            }
        }
    }
}