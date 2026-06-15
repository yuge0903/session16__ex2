import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Event> events = new ArrayList<>();

    static DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void addEvent() {

        try {

            System.out.print("Nhập tên sự kiện: ");
            String name = sc.nextLine();

            System.out.print("Nhập thời gian bắt đầu (dd/MM/yyyy HH:mm): ");
            String start = sc.nextLine();

            System.out.print("Nhập thời gian kết thúc (dd/MM/yyyy HH:mm): ");
            String end = sc.nextLine();

            LocalDateTime startDate =
                    LocalDateTime.parse(start, formatter);

            LocalDateTime endDate =
                    LocalDateTime.parse(end, formatter);

            if (endDate.isBefore(startDate)) {

                System.out.println(
                        "Thời gian kết thúc phải lớn hơn thời gian bắt đầu."
                );

                return;
            }

            events.add(
                    new Event(name, startDate, endDate)
            );

            System.out.println("Thêm sự kiện thành công.");

        } catch (DateTimeParseException e) {

            System.out.println(
                    "Sai định dạng ngày giờ."
            );

            System.out.println(
                    "Định dạng đúng: dd/MM/yyyy HH:mm"
            );
        }
    }


    public static void showEvents() {

        if (events.isEmpty()) {

            System.out.println("Chưa có sự kiện.");

            return;
        }

        System.out.println("\n===== DANH SÁCH SỰ KIỆN =====");

        for (Event e : events) {

            System.out.println("------------------");

            System.out.println("Tên: " + e.getName());

            System.out.println(
                    "Bắt đầu: "
                            + e.getStartDate().format(formatter)
            );

            System.out.println(
                    "Kết thúc: "
                            + e.getEndDate().format(formatter)
            );
        }
    }


    public static void checkEventStatus() {

        if (events.isEmpty()) {

            System.out.println("Chưa có sự kiện.");

            return;
        }

        LocalDateTime now = LocalDateTime.now();

        System.out.println("\n===== TRẠNG THÁI SỰ KIỆN =====");

        for (Event e : events) {

            System.out.print(e.getName() + " : ");

            if (now.isBefore(e.getStartDate())) {

                System.out.println("Sắp diễn ra");

            } else if (now.isAfter(e.getEndDate())) {

                System.out.println("Đã kết thúc");

            } else {

                System.out.println("Đang diễn ra");
            }
        }
    }


    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== MENU =====");

            System.out.println("1. Thêm sự kiện");

            System.out.println("2. Hiển thị danh sách");

            System.out.println("3. Kiểm tra trạng thái");

            System.out.println("0. Thoát");

            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    addEvent();

                    break;

                case 2:

                    showEvents();

                    break;

                case 3:

                    checkEventStatus();

                    break;

                case 0:

                    System.out.println(
                            "Kết thúc chương trình."
                    );

                    System.exit(0);

                default:

                    System.out.println(
                            "Lựa chọn không hợp lệ."
                    );
            }
        }
    }
}