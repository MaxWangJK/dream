package com.tradeflow.task; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface TaskRepository extends JpaRepository<TaskItem,Long>{ Page<TaskItem> findByDeletedFalse(Pageable p); List<TaskItem> findByDeletedFalseAndQuadrant(TaskQuadrant q); }
