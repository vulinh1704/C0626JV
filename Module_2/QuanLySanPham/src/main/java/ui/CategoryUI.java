package ui;

import entity.Category;
import lib.InputHelper;
import lib.errors.DataNotFoundException;
import service.CategoryService;

import java.util.ArrayList;
import java.util.List;

public class CategoryUI {
    private static final CategoryService categoryService = CategoryService.getObject();

    public static void showMainMenu() {
        int choice;
        do {
            ConsoleUI.menu("QUẢN LÝ DANH MỤC", "1. Thêm danh mục", "2. Sửa danh mục", "3. Xóa danh mục", "4. Xem danh sách", "0. Quay lại");
            ConsoleUI.prompt("Chọn chức năng: ");
            choice = InputHelper.inputInt();
            switch (choice) {
                case 1 -> addUI();
                case 2 -> editUI();
                case 3 -> deleteUI();
                case 4 -> getAllUI();
                case 0 -> { }
                default -> ConsoleUI.error("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);
    }

    public static void addUI() {
        ConsoleUI.title("THÊM DANH MỤC");
        long id = System.currentTimeMillis() / 1000L;
        ConsoleUI.prompt("Tên danh mục: ");
        String name = InputHelper.inputString();
        categoryService.add(new Category(id, name));
        ConsoleUI.success("Đã thêm danh mục.");
    }

    public static void editUI() {
        ConsoleUI.title("SỬA DANH MỤC");
        ConsoleUI.prompt("Nhập ID danh mục: ");
        long id = InputHelper.inputLong();
        try {
            Category category = categoryService.findById(id);
            ConsoleUI.prompt("Tên mới (hiện tại: " + category.getCategoryName() + "): ");
            category.setCategoryName(InputHelper.inputString());
            categoryService.update(id, category);
            ConsoleUI.success("Đã cập nhật danh mục.");
        } catch (DataNotFoundException e) {
            ConsoleUI.error("Không tìm thấy danh mục.");
        }
    }

    public static void deleteUI() {
        ConsoleUI.title("XÓA DANH MỤC");
        ConsoleUI.prompt("Nhập ID danh mục: ");
        long id = InputHelper.inputLong();
        try {
            Category category = categoryService.findById(id);
            ConsoleUI.prompt("Xóa danh mục '" + category.getCategoryName() + "'? (y/n): ");
            if (InputHelper.inputString().trim().equalsIgnoreCase("y")) {
                categoryService.delete(id);
                ConsoleUI.success("Đã xóa danh mục.");
            } else {
                ConsoleUI.info("Đã hủy thao tác.");
            }
        } catch (DataNotFoundException e) {
            ConsoleUI.error("Không tìm thấy danh mục.");
        }
    }

    public static void getAllUI() {
        ConsoleUI.title("DANH SÁCH DANH MỤC");
        List<String[]> rows = new ArrayList<>();
        for (Category category : categoryService.getAll()) {
            rows.add(new String[]{String.valueOf(category.getCategoryId()), category.getCategoryName()});
        }
        ConsoleUI.table(new String[]{"ID", "Tên danh mục"}, rows);
    }
}
