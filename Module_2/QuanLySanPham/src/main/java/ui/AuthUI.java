package ui;

import entity.User;
import lib.InputHelper;
import lib.errors.UserIsExist;
import service.UserService;
import validator.UserValidator;

public class AuthUI {
    private static final UserService userService = UserService.getObject();

    public static void showMainMenu() {
        int choice;
        do {
            ConsoleUI.menu("NING STORE · ĐĂNG NHẬP", "1. Đăng ký", "2. Đăng nhập", "0. Thoát");
            ConsoleUI.robotTrack();
            ConsoleUI.prompt("Chọn chức năng: ");
            ConsoleUI.RobotAnimation robotAnimation = ConsoleUI.startRobotAnimation();
            try {
                choice = InputHelper.inputInt();
            } finally {
                robotAnimation.stop();
            }
            switch (choice) {
                case 1:
                    registerUI();
                    break;
                case 2:
                    loginUI();
                    break;
                case 0:
                    ConsoleUI.info("Tạm biệt!");
                    break;
                default:
                    ConsoleUI.error("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);
    }

    public static void registerUI() {
        ConsoleUI.title("ĐĂNG KÝ TÀI KHOẢN");
        Long id = System.currentTimeMillis() / 1000L;
        ConsoleUI.prompt("Tên đăng nhập: ");
        String username = UserValidator.inputUsername();
        ConsoleUI.prompt("Mật khẩu: ");
        String password = UserValidator.inputPassword();
        User newUser = new User(id, username, password);
        try {
            userService.register(newUser);
            ConsoleUI.success("Đăng ký thành công.");
        } catch (UserIsExist e) {
            ConsoleUI.error("Tên đăng nhập đã tồn tại.");
        }
    }

    public static void loginUI() {
        ConsoleUI.title("ĐĂNG NHẬP");
        ConsoleUI.prompt("Tên đăng nhập: ");
        String username = UserValidator.inputUsername();
        ConsoleUI.prompt("Mật khẩu: ");
        String password = UserValidator.inputPassword();
        boolean isUser = userService.login(username, password);
        if (isUser) {
            ConsoleUI.success("Đăng nhập thành công.");
            MainUI.showMainMenu();
        } else {
            ConsoleUI.error("Tên đăng nhập hoặc mật khẩu không đúng.");
        }
    }
}
