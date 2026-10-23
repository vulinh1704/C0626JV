package ui;

import lib.InputHelper;

public class MainUI {
    public static void showMainMenu() {
        int choice;
        do {
            ConsoleUI.menu("NING STORE · TRANG CHỦ", "1. Quản lý danh mục", "2. Quản lý sản phẩm", "3. Quản lý người dùng", "0. Đăng xuất");
            ConsoleUI.prompt("Chọn chức năng: ");
            choice = InputHelper.inputInt();
            switch (choice) {
                case 1:
                    CategoryUI.showMainMenu();
                    break;
                case 2:
                    ProductUI.showMainMenu();
                    break;
                case 3:
                    ConsoleUI.error("Chức năng quản lý người dùng chưa được triển khai.");
                    break;
                case 0:
                    ConsoleUI.info("Đã đăng xuất.");
                    break;
                default:
                    ConsoleUI.error("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);
    }
}
