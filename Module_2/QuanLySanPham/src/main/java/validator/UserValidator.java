package validator;

import lib.InputHelper;
import ui.ConsoleUI;

import java.util.regex.Pattern;

public class UserValidator {
    public static String inputUsername() {
        String usernameRegex = "^[A-Za-z0-9_]{5,20}$";
        while (true) {
            String username = InputHelper.inputString();
            if (Pattern.matches(usernameRegex, username)) {
                return username;
            }
            ConsoleUI.error("Tên đăng nhập cần 5-20 ký tự, chỉ gồm chữ, số và dấu gạch dưới.");
        }
    }

    public static String inputPassword() {
        String passwordRegex = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z0-9_@#$%^&*.]{6,20}$";
        while (true) {
            String password = InputHelper.inputString();
            if (Pattern.matches(passwordRegex, password)) {
                return password;
            }
            ConsoleUI.error("Mật khẩu cần 6-20 ký tự, gồm ít nhất một chữ và một số.");
        }
    }
}

