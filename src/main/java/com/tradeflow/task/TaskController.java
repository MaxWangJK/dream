package com.tradeflow.task;
import com.tradeflow.common.*; import jakarta.validation.Valid; import jakarta.validation.constraints.NotBlank; import org.springframework.data.domain.*; import org.springframework.web.bind.annotation.*; import java.time.Instant; import java.util.*;
@RestController @RequestMapping("/api/v1/tasks")
public class TaskController { private final TaskRepository repo; public TaskController(TaskRepository repo){this.repo=repo;}
 public record TaskRequest(@NotBlank String title,String description,TaskStatus status,TaskPriority priority,Instant dueDate,Instant reminderTime,String repeatType,String repeatRule,TaskQuadrant quadrant,Long customerId,Long orderId,Long tagId,Long ownerId){} public record QuadrantRequest(TaskQuadrant quadrant){}
 @GetMapping public ApiResponse<PageResponse<TaskItem>> list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){return ApiResponse.ok(PageResponse.from(repo.findByDeletedFalse(PageRequest.of(page,size,Sort.by(Sort.Direction.DESC,"updatedAt")))));} 
 @PostMapping public ApiResponse<TaskItem> create(@Valid @RequestBody TaskRequest r){var t=new TaskItem(); apply(t,r); return ApiResponse.created(repo.save(t));}
 @GetMapping("/{id}") public ApiResponse<TaskItem> get(@PathVariable Long id){return ApiResponse.ok(find(id));}
 @PutMapping("/{id}") public ApiResponse<TaskItem> update(@PathVariable Long id,@Valid @RequestBody TaskRequest r){var t=find(id); apply(t,r); return ApiResponse.ok(repo.save(t));}
 @DeleteMapping("/{id}") public ApiResponse<Void> delete(@PathVariable Long id){var t=find(id); t.setDeleted(true); repo.save(t); return ApiResponse.ok(null);} 
 @PostMapping("/{id}/complete") public ApiResponse<TaskItem> complete(@PathVariable Long id){var t=find(id); t.setStatus(TaskStatus.DONE); t.setCompletedAt(Instant.now()); return ApiResponse.ok(repo.save(t));}
 @GetMapping("/quadrants") public ApiResponse<Map<TaskQuadrant,List<TaskItem>>> quadrants(){var m=new EnumMap<TaskQuadrant,List<TaskItem>>(TaskQuadrant.class); for(var q:TaskQuadrant.values())m.put(q,repo.findByDeletedFalseAndQuadrant(q)); return ApiResponse.ok(m);} 
 @PutMapping("/{id}/quadrant") public ApiResponse<TaskItem> quadrant(@PathVariable Long id,@RequestBody QuadrantRequest r){var t=find(id); t.setQuadrant(r.quadrant()); return ApiResponse.ok(repo.save(t));}
 private TaskItem find(Long id){return repo.findById(id).filter(t->!t.isDeleted()).orElseThrow(()->new BusinessException("Task not found"));} private void apply(TaskItem t,TaskRequest r){t.setTitle(r.title()); t.setDescription(r.description()); if(r.status()!=null)t.setStatus(r.status()); if(r.priority()!=null)t.setPriority(r.priority()); t.setDueDate(r.dueDate()); t.setReminderTime(r.reminderTime()); t.setRepeatType(r.repeatType()); t.setRepeatRule(r.repeatRule()); t.setQuadrant(r.quadrant()); t.setCustomerId(r.customerId()); t.setOrderId(r.orderId()); t.setTagId(r.tagId()); t.setOwnerId(r.ownerId());}
}
