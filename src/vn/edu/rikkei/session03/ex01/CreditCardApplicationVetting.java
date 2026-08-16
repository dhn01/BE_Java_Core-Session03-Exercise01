package vn.edu.rikkei.session03.ex01;

import java.util.Scanner;

public class CreditCardApplicationVetting {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Nhập vào dữ liệu
        System.out.println("--- HỆ THỐNG THẨM ĐỊNH HỒ SƠ TÍN DỤNG RIKKEI BANK ---");
        System.out.print("Nhập họ tên người nộp đơn: ");
        String fullName = sc.nextLine();
        System.out.print("Nhập độ tuổi: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập thu nhập ròng tháng (VNĐ): ");
        double monthlyIncome = Double.parseDouble(sc.nextLine());
        System.out.print("Khách hàng có nợ xấu không? (true/false): ");
        boolean hasBadDebt =  Boolean.parseBoolean(sc.nextLine());

        // Được chấp nhận
        boolean isApproved = false;

        // Lí do từ chối
        String refusalReason = "";

        if (age < 20 || age > 60) {
            refusalReason = refusalReason + "Ngoài độ tuổi quy định\n";
        } else if (hasBadDebt) {
            refusalReason = refusalReason + "Lịch sử tín dụng có nợ xấu\n";
        } else if (monthlyIncome < 10000000.0) {
            refusalReason = refusalReason + "Thu nhập dưới mức tối thiểu 10 triệu VNĐ";
        } else {
            isApproved = true;
        }

        if (isApproved) {
            // Hạn mức tín dụng
            double creditLimit = monthlyIncome * 3;

            // Kết quả thẩm định
            System.out.printf("""
                    +-------------------------------------------------------+
                    |              KẾT QUẢ THẨM ĐỊNH TÍN DỤNG               |
                    +-------------------------------------------------------+
                    | Người nộp đơn:               %s            |
                    | Tuổi:                        %d tuổi                  |
                    | Thu nhập tháng:              %,.2f VNĐ        |
                    | Trạng thái nợ xấu:           Không có                 |
                    |-------------------------------------------------------|
                    | KẾT QUẢ PHÊ DUYỆT:           ĐẠT YÊU CẦU              |
                    | HẠN MỨC THẺ ĐƯỢC CẤP:        %,.2f VNĐ        |
                    +-------------------------------------------------------+
                    %n""",
                    fullName,
                    age,
                    monthlyIncome,
                    creditLimit);
        } else {
            System.out.printf("""
                    +-------------------------------------------------------+
                    |              KẾT QUẢ THẨM ĐỊNH TÍN DỤNG               |
                    +-------------------------------------------------------+
                    | Người nộp đơn:               %s            |
                    | Tuổi:                        %d tuổi                  |
                    | Thu nhập tháng:              %,.2f VNĐ        |
                    | Trạng thái nợ xấu:           %s                 |
                    |-------------------------------------------------------|
                    | KẾT QUẢ PHÊ DUYỆT:          KHÔNG ĐẠT YÊU CẦU         |
                    | LÍ DO TỪ CHỐI:        %s        |
                    +-------------------------------------------------------+
                    %n""",
                    fullName,
                    age,
                    monthlyIncome,
                    hasBadDebt ? "Có" : "Không có",
                    refusalReason);
        }

        sc.close();
    }
}
