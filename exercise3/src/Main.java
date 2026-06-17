
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Mesage> mesages = new ArrayList<>();

    public static void main(String[] args) {



        int choice;
        do {
            printMenu();
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice){
                case 1 -> sendMessage();
                case 2 -> displayHistory();
                case 3 -> filterBySender();
                case 4 -> filterByDate();
                case 5 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Nhập sai, vui lòng nhập lại!");
            }
        } while (choice != 5);

    }

    private static void printMenu(){
        System.out.println("\n======== CHAT =========");
        System.out.println("1. Gửi tin nhắn");
        System.out.println("2. Xem lịch sử");
        System.out.println("3. Lọc theo người gửi");
        System.out.println("4. Lọc theo ngày");
        System.out.println("5. Thoát");
        System.out.println("-----------------------");
    }

    private static void sendMessage(){
        System.out.println("----- Gửi tin nhắn -----");
        System.out.println("Nhập 'exit' để thoát");
        while (true){
            System.out.print("Nhập tên: ");
            String sender = scanner.nextLine().trim();
            if (sender.equalsIgnoreCase("exit")){
                System.out.println("Thoát chức năng gửi tin");
                break;
            }
            if (sender.isEmpty()){
                System.out.println("Tên không được để trống! Hãy nhập lại");
                continue;
            }
            System.out.print("Nội dung: ");
            String content = scanner.nextLine();
            if (content.equalsIgnoreCase("exit")){
                System.out.println("Thoát chức năng gửi tin");
                break;
            }
            if (content.isEmpty()){
                System.out.println("Nội dung không được để trống! Hãy nhập lại");
                continue;
            }

            Mesage m = new Mesage(sender, content);
            mesages.add(m);
        }
    }

    private static void displayHistory(){
        if (mesages.isEmpty()){
            System.out.println("Chưa có tin nhắn nào");
            return;
        }
        System.out.println("========= Lịch sử chat =========");
        for (Mesage m : mesages){
            System.out.println(m);
        }
    }

    private static void filterBySender(){

        System.out.print("Nhập tên người gửi cần lọc: ");
        String sender = scanner.nextLine().trim();
        if (sender.isEmpty()){
            System.out.println("Tên không được để trống!");
            return;
        }

        List<Mesage> result = mesages.stream()
                    .filter(msg -> msg.getSender().equalsIgnoreCase(sender))
                    .collect(Collectors.toList());

        if (result.isEmpty()){
            System.out.println("Không có tin nhắn nào từ " + sender);
        } else {
            System.out.println("Tin nhắn từ " + sender + ":");
            for (Mesage msg : result){
                System.out.println(msg);
            }
        }

    }

    // Lọc tin nhắn theo ngày nhập vào
    private static void filterByDate(){
        System.out.print("\nNhập ngày cần lọc (dd/MM/yyyy: ");
        String dateStr = scanner.nextLine().trim();
        if (dateStr.isEmpty()){
            System.out.println("Ngày không được để trống!");
            return;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate targetDate = LocalDate.parse(dateStr, formatter); // có thể ném lỗi

            List<Mesage> result = mesages.stream()
                    .filter(msg -> msg.getTimestamp().toLocalDate().equals(targetDate))
                    .collect(Collectors.toList());

            if (result.isEmpty()){
                System.out.println("Không có tin nhắn trong ngày " + dateStr);
            } else {
                System.out.println("=========== Tin nhắn trong ngày ===========");
                for (Mesage msg : result){
                    System.out.println(msg);
                }
            }
        } catch (DateTimeParseException e){
            System.out.println("Lỗi: Định dạng ngày không hợp lệ!");
        }
    }


}

