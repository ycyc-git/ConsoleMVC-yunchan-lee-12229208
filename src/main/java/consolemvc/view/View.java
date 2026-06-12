package consolemvc.view;

import java.util.List;
import java.util.function.Function;

/**
 * View 인터페이스 — 출력 방식(콘솔·파일·GUI 등)을 Controller로부터 분리
 */
public interface View {
    void showMessage(String message);
    void showError(String message);
    <T> void showList(List<T> items, Function<T, String> formatter);
    <T> void showItem(T item, Function<T, String> formatter);
    String promptInput(String prompt);
    boolean promptConfirm(String prompt);
}
