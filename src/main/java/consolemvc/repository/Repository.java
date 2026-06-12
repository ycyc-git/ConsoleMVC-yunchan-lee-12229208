package consolemvc.repository;

import consolemvc.model.Model;

import java.util.List;
import java.util.Optional;

/**
 * 데이터 접근 계층 인터페이스 — Model과 영속성 레이어를 분리
 */
public interface Repository<T extends Model> {
    Optional<T> findById(int id);
    List<T> findAll();
    void save(T item);
    void update(T item);
    boolean delete(int id);
}
