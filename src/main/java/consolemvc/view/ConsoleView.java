package consolemvc.view;

import java.util.List;
import java.util.Scanner;
import java.util.function.Function;

/**
 * 콘솔 View 구현체 — 오직 표시와 입력만 담당, 비즈니스 로직 없음
 */
public class ConsoleView implements View {

    private static final String SEPARATOR = "─────────────────────────────────────";
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void showMessage(String message) {
        System.out.println("[36m" + message + "[0m");
    }

    @Override
    public void showError(String message) {
        System.out.println("[31m[ERROR] " + message + "[0m");
    }

    @Override
    public <T> void showList(List<T> items, Function<T, String> formatter) {
        System.out.println(SEPARATOR);
        if (items.isEmpty()) {
            System.out.println("  (항목이 없습니다)");
        } else {
            items.forEach(item -> System.out.println("  " + formatter.apply(item)));
        }
        System.out.println(SEPARATOR);
    }

    @Override
    public <T> void showItem(T item, Function<T, String> formatter) {
        System.out.println(SEPARATOR);
        System.out.println("  " + formatter.apply(item));
        System.out.println(SEPARATOR);
    }

    @Override
    public String promptInput(String prompt) {
        System.out.print("[33m" + prompt + ": [0m");
        return scanner.nextLine().trim();
    }

    @Override
    public boolean promptConfirm(String prompt) {
        System.out.print("[33m" + prompt + " (y/n): [0m");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }
}
