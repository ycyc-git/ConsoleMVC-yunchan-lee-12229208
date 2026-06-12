package consolemvc.model;

import java.time.LocalDateTime;

/**
 * Todo 도메인 모델 — 비즈니스 로직과 상태를 담당
 */
public class TodoItem implements Model {

    private final int id;
    private String title;
    private String description;
    private TodoStatus status;
    private final LocalDateTime createdAt;

    public TodoItem(int id, String title, String description) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.id = id;
        this.title = title;
        this.description = description == null ? "" : description;
        this.status = TodoStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public TodoItem(int id, String title) {
        this(id, title, "");
    }

    // ── 비즈니스 로직 ─────────────────────────────────────────────────────────

    /**
     * 상태를 다음 단계로 전진시킨다. DONE 이후에는 변화 없음.
     */
    public void advance() {
        switch (status) {
            case PENDING     -> status = TodoStatus.IN_PROGRESS;
            case IN_PROGRESS -> status = TodoStatus.DONE;
            default          -> { /* DONE: no-op */ }
        }
    }

    public void updateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title;
    }

    public void updateDescription(String description) {
        this.description = description == null ? "" : description;
    }

    // ── Getter ────────────────────────────────────────────────────────────────

    @Override public int getId()               { return id; }
    public String getTitle()                   { return title; }
    public String getDescription()             { return description; }
    public TodoStatus getStatus()              { return status; }
    public LocalDateTime getCreatedAt()        { return createdAt; }
}
