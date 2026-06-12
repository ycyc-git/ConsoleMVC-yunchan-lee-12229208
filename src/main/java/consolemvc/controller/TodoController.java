package consolemvc.controller;

import consolemvc.model.TodoItem;
import consolemvc.model.TodoStatus;
import consolemvc.repository.Repository;
import consolemvc.view.View;

import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Todo Controller — 사용자 입력을 받아 Model을 조작하고 View에 결과를 전달.
 * View와 Model을 직접 알고 있지만 둘은 서로 모른다.
 */
public class TodoController implements Controller {

    private static final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final Repository<TodoItem> repository;
    private final View view;

    public TodoController(Repository<TodoItem> repository, View view) {
        this.repository = repository;
        this.view = view;
    }

    @Override
    public void run() {
        view.showMessage("=== Todo Manager (MVC Demo) ===");

        while (true) {
            printMenu();
            String choice = view.promptInput("메뉴 선택");

            switch (choice) {
                case "1" -> listAll();
                case "2" -> create();
                case "3" -> detail();
                case "4" -> edit();
                case "5" -> advanceStatus();
                case "6" -> remove();
                case "0" -> { view.showMessage("종료합니다."); return; }
                default  -> view.showError("올바른 메뉴를 선택하세요.");
            }
        }
    }

    // ── 액션 메서드 ────────────────────────────────────────────────────────────

    private void listAll() {
        var items = repository.findAll();
        view.showMessage("\n[목록] 총 " + items.size() + "건");
        view.showList(items, this::formatSummary);
    }

    private void create() {
        String title = view.promptInput("제목");
        if (title.isBlank()) { view.showError("제목은 필수입니다."); return; }
        String desc = view.promptInput("설명 (선택)");

        try {
            repository.save(new TodoItem(0, title, desc));
            view.showMessage("추가되었습니다.");
        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
        }
    }

    private void detail() {
        Optional<TodoItem> item = findByPrompt();
        item.ifPresent(it -> view.showItem(it, this::formatDetail));
    }

    private void edit() {
        findByPrompt().ifPresent(item -> {
            String newTitle = view.promptInput("새 제목 (현재: " + item.getTitle() + ")");
            String newDesc  = view.promptInput("새 설명 (현재: " + item.getDescription() + ")");

            try {
                if (!newTitle.isBlank()) item.updateTitle(newTitle);
                if (!newDesc.isBlank())  item.updateDescription(newDesc);
                repository.update(item);
                view.showMessage("수정되었습니다.");
            } catch (IllegalArgumentException e) {
                view.showError(e.getMessage());
            }
        });
    }

    private void advanceStatus() {
        findByPrompt().ifPresent(item -> {
            if (item.getStatus() == TodoStatus.DONE) {
                view.showError("이미 완료된 항목입니다.");
                return;
            }
            item.advance();
            repository.update(item);
            view.showMessage("상태 변경: " + item.getStatus());
        });
    }

    private void remove() {
        findByPrompt().ifPresent(item -> {
            if (!view.promptConfirm("'" + item.getTitle() + "'을 삭제하시겠습니까?")) return;
            repository.delete(item.getId());
            view.showMessage("삭제되었습니다.");
        });
    }

    // ── 헬퍼 ──────────────────────────────────────────────────────────────────

    private void printMenu() {
        System.out.println();
        System.out.println("  1) 전체 목록   2) 추가   3) 상세   4) 수정");
        System.out.println("  5) 상태 변경   6) 삭제   0) 종료");
    }

    private Optional<TodoItem> findByPrompt() {
        String input = view.promptInput("Id 입력");
        try {
            int id = Integer.parseInt(input);
            Optional<TodoItem> item = repository.findById(id);
            if (item.isEmpty()) view.showError("Id " + id + "를 찾을 수 없습니다.");
            return item;
        } catch (NumberFormatException e) {
            view.showError("Id는 숫자여야 합니다.");
            return Optional.empty();
        }
    }

    private String formatSummary(TodoItem item) {
        return String.format("[%03d] %-12s %s", item.getId(), item.getStatus(), item.getTitle());
    }

    private String formatDetail(TodoItem item) {
        return String.format(
            "Id: %d\n  제목: %s\n  설명: %s\n  상태: %s\n  생성: %s",
            item.getId(), item.getTitle(), item.getDescription(),
            item.getStatus(), item.getCreatedAt().format(DATE_FMT)
        );
    }
}
