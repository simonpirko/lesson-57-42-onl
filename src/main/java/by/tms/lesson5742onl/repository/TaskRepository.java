package by.tms.lesson5742onl.repository;

import by.tms.lesson5742onl.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
