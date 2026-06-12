package consolemvc;

import consolemvc.controller.Controller;
import consolemvc.controller.TodoController;
import consolemvc.model.TodoItem;
import consolemvc.repository.InMemoryTodoRepository;
import consolemvc.repository.Repository;
import consolemvc.view.ConsoleView;
import consolemvc.view.View;

/**
 * Composition Root — 구체 클래스를 조립하는 유일한 지점.
 * Controller / View / Repository 는 인터페이스를 통해서만 서로 소통한다.
 */
public class Main {
    public static void main(String[] args) {
        Repository<TodoItem> repository = new InMemoryTodoRepository();
        View view = new ConsoleView();
        Controller controller = new TodoController(repository, view);

        controller.run();
    }
}
