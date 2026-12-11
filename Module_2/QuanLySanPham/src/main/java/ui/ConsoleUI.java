package ui;

import java.util.List;

/** Shared terminal formatting for menus, messages, and tables. */
public final class ConsoleUI {
    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String CYAN = "\u001B[36m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GRAY = "\u001B[90m";

    private ConsoleUI() { }

    public static void menu(String title, String... options) {
        System.out.println();
        int contentWidth = title.length();
        for (String option : options) contentWidth = Math.max(contentWidth, option.length());
        int width = Math.max(42, contentWidth + 2);
        String border = "═".repeat(width);
        System.out.println(CYAN + "╔" + border + "╗" + RESET);
        System.out.println(CYAN + "║ " + BOLD + padRight(title, width - 2) + RESET + CYAN + " ║" + RESET);
        System.out.println(CYAN + "╠" + border + "╣" + RESET);
        for (String option : options) {
            System.out.println(GREEN + "║ " + padRight(option, width - 2) + " ║" + RESET);
        }
        System.out.println(CYAN + "╚" + border + "╝" + RESET);
    }

    public static void robotTrack() {
        System.out.println(CYAN + robotFrame(0) + RESET);
    }

    public static RobotAnimation startRobotAnimation() {
        return new RobotAnimation();
    }

    private static String robotFrame(int position) {
        int trackWidth = 42;
        String robot = "🤖";
        return " ".repeat(position) + robot
                + " ".repeat(Math.max(0, trackWidth - position - 2));
    }

    public static final class RobotAnimation {
        private volatile boolean running = true;
        private final Thread thread;

        private RobotAnimation() {
            thread = new Thread(this::animate, "login-robot-animation");
            thread.setDaemon(true);
            thread.start();
        }

        private void animate() {
            int position = 0;
            int direction = 2;
            while (running) {
                try {
                    Thread.sleep(110);
                } catch (InterruptedException e) {
                    if (!running) return;
                }

                position += direction;
                if (position >= 28 || position <= 0) direction *= -1;

                // Save and restore the input cursor while redrawing only the robot row.
                System.out.print("\u001B[s\u001B[1A\r\u001B[2K" + CYAN
                        + robotFrame(position) + RESET + "\u001B[u");
                System.out.flush();
            }
        }

        public void stop() {
            running = false;
            thread.interrupt();
            try {
                thread.join(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private static String padRight(String value, int width) {
        return value + " ".repeat(Math.max(0, width - value.length()));
    }

    public static void title(String title) {
        System.out.println();
        System.out.println(CYAN + BOLD + "▶ " + title + RESET);
        System.out.println(GRAY + "─".repeat(Math.max(24, title.length() + 2)) + RESET);
    }

    public static void prompt(String message) {
        System.out.print(YELLOW + message + RESET);
    }

    public static void success(String message) {
        System.out.println(GREEN + "✔ " + message + RESET);
    }

    public static void error(String message) {
        System.out.println(RED + "✖ " + message + RESET);
    }

    public static void info(String message) {
        System.out.println(CYAN + message + RESET);
    }

    public static void table(String[] headers, List<String[]> rows) {
        int[] widths = new int[headers.length];
        for (int i = 0; i < headers.length; i++) widths[i] = headers[i].length();
        for (String[] row : rows) {
            for (int i = 0; i < headers.length; i++) {
                widths[i] = Math.max(widths[i], i < row.length ? row[i].length() : 0);
            }
        }
        if (rows.isEmpty()) widths[0] = Math.max(widths[0], "(Không có dữ liệu)".length());

        printBorder(widths, "┌", "┬", "┐");
        printRow(headers, widths, CYAN + BOLD, RESET);
        printBorder(widths, "├", "┼", "┤");
        if (rows.isEmpty()) {
            printRow(new String[]{"(Không có dữ liệu)"}, widths, GRAY, RESET);
        } else {
            for (String[] row : rows) printRow(row, widths, "", "");
        }
        printBorder(widths, "└", "┴", "┘");
    }

    private static void printRow(String[] cells, int[] widths, String color, String reset) {
        System.out.print("│");
        for (int i = 0; i < widths.length; i++) {
            String value = i < cells.length ? cells[i] : "";
            System.out.print(" " + color + String.format("%-" + widths[i] + "s", value) + reset + " │");
        }
        System.out.println();
    }

    private static void printBorder(int[] widths, String left, String middle, String right) {
        StringBuilder line = new StringBuilder(left);
        for (int i = 0; i < widths.length; i++) {
            line.append("─".repeat(widths[i] + 2));
            line.append(i == widths.length - 1 ? right : middle);
        }
        System.out.println(GRAY + line + RESET);
    }
}
