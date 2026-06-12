package consolemvc.repository;

import consolemvc.model.TodoItem;

import java.util.*;

/**
 * 인메모리 저장소 구현체 — 실제 DB로 교체할 때 이 클래스만 바꾸면 된다
 */
public class InMemoryTodoRepository implements Repository<TodoItem> {

    private final Map<Integer, TodoItem> store = new LinkedHashMap<>();
    private int nextId = 1;

    @Override
    public Optional<TodoItem> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<TodoItem> findAll() {
        return List.copyOf(store.values());
    }

    @Override
    public void save(TodoItem item) {
        // 저장소가 채번(ID 부여)한다
        TodoItem assigned = new TodoItem(nextId++, item.getTitle(), item.getDescription());
        store.put(assigned.getId(), assigned);
    }

    @Override
    public void update(TodoItem item) {
        if (!store.containsKey(item.getId())) {
            throw new NoSuchElementException("Id " + item.getId() + " not found.");
        }
        store.put(item.getId(), item);
    }

    @Override
    public boolean delete(int id) {
        return store.remove(id) != null;
    }
}
