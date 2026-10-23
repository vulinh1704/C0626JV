package ui;

import entity.Category;
import entity.Product;
import lib.InputHelper;
import lib.errors.DataNotFoundException;
import service.CategoryService;
import service.ProductService;
import validator.ProductValidator;

import java.util.ArrayList;
import java.util.List;

public class ProductUI {
    private static final ProductService productService = ProductService.getObject();
    private static final CategoryService categoryService = CategoryService.getObject();

    public static void showMainMenu() {
        int choice;
        do {
            ConsoleUI.menu("QUẢN LÝ SẢN PHẨM", "1. Thêm sản phẩm", "2. Sửa sản phẩm", "3. Xóa sản phẩm", "4. Xem danh sách", "5. Tìm theo tên", "0. Quay lại");
            ConsoleUI.prompt("Chọn chức năng: ");
            choice = InputHelper.inputInt();
            switch (choice) {
                case 1 -> addUI();
                case 2 -> editUI();
                case 3 -> deleteUI();
                case 4 -> getAllUI();
                case 5 -> searchByNameUI();
                case 0 -> { }
                default -> ConsoleUI.error("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);
    }

    public static void searchByNameUI() {
        ConsoleUI.title("TÌM SẢN PHẨM");
        ConsoleUI.prompt("Nhập từ khóa: ");
        String keyword = InputHelper.inputString();
        showProducts(productService.findAllByContains(keyword));
    }

    public static void addUI() {
        ConsoleUI.title("THÊM SẢN PHẨM");
        long id = System.currentTimeMillis() / 1000L;
        ConsoleUI.prompt("Tên sản phẩm: ");
        String name = ProductValidator.inputName();
        ConsoleUI.prompt("Giá sản phẩm: ");
        double price = InputHelper.inputDouble();
        long categoryId = inputCategoryId();
        if (categoryId < 0) return;
        productService.add(new Product(id, name, price, categoryId));
        ConsoleUI.success("Đã thêm sản phẩm.");
    }

    private static long inputCategoryId() {
        ConsoleUI.title("CHỌN DANH MỤC");
        List<Category> categories = categoryService.getAll();
        List<String[]> rows = new ArrayList<>();
        for (Category category : categories) {
            rows.add(new String[]{String.valueOf(category.getCategoryId()), category.getCategoryName()});
        }
        ConsoleUI.table(new String[]{"ID", "Tên danh mục"}, rows);
        if (categories.isEmpty()) {
            ConsoleUI.error("Chưa có danh mục. Hãy tạo danh mục trước.");
            return -1;
        }
        ConsoleUI.prompt("Nhập ID danh mục: ");
        while (true) {
            long categoryId = InputHelper.inputLong();
            for (Category category : categories) {
                if (category.getCategoryId() == categoryId) return categoryId;
            }
            ConsoleUI.error("ID danh mục không hợp lệ, vui lòng nhập lại.");
            ConsoleUI.prompt("Nhập ID danh mục: ");
        }
    }

    public static void editUI() {
        ConsoleUI.title("SỬA SẢN PHẨM");
        ConsoleUI.prompt("Nhập ID sản phẩm: ");
        long id = InputHelper.inputLong();
        try {
            Product product = productService.findById(id);
            ConsoleUI.prompt("Tên mới (hiện tại: " + product.getName() + "): ");
            String name = InputHelper.inputString();
            ConsoleUI.prompt("Giá mới (hiện tại: " + product.getPrice() + "): ");
            double price = InputHelper.inputDouble();
            Category category = categoryService.findById(product.getCategoryId());
            ConsoleUI.info("Danh mục hiện tại: " + category.getCategoryName());
            long categoryId = inputCategoryId();
            if (categoryId < 0) return;
            product.setName(name);
            product.setPrice(price);
            product.setCategoryId(categoryId);
            productService.update(id, product);
            ConsoleUI.success("Đã cập nhật sản phẩm.");
        } catch (DataNotFoundException e) {
            ConsoleUI.error("Không tìm thấy sản phẩm hoặc danh mục.");
        }
    }

    public static void deleteUI() {
        ConsoleUI.title("XÓA SẢN PHẨM");
        ConsoleUI.prompt("Nhập ID sản phẩm: ");
        long id = InputHelper.inputLong();
        try {
            Product product = productService.findById(id);
            ConsoleUI.prompt("Xóa sản phẩm '" + product.getName() + "'? (y/n): ");
            if (InputHelper.inputString().trim().equalsIgnoreCase("y")) {
                productService.delete(id);
                ConsoleUI.success("Đã xóa sản phẩm.");
            } else {
                ConsoleUI.info("Đã hủy thao tác.");
            }
        } catch (DataNotFoundException e) {
            ConsoleUI.error("Không tìm thấy sản phẩm.");
        }
    }

    public static void getAllUI() {
        ConsoleUI.title("DANH SÁCH SẢN PHẨM");
        showProducts(productService.getAll());
    }

    private static void showProducts(List<Product> products) {
        List<String[]> rows = new ArrayList<>();
        for (Product product : products) {
            String categoryName;
            try {
                categoryName = categoryService.findById(product.getCategoryId()).getCategoryName();
            } catch (DataNotFoundException e) {
                categoryName = "(không tồn tại)";
            }
            rows.add(new String[]{String.valueOf(product.getId()), product.getName(),
                    String.format("%,.2f", product.getPrice()), categoryName});
        }
        ConsoleUI.table(new String[]{"ID", "Tên sản phẩm", "Giá", "Danh mục"}, rows);
    }
}
