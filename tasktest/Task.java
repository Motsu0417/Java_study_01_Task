package tasktest;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Date;

public class Task {
    private String title;
    private TaskStatus status;
    private Instant createdAt;

    public Task(String title, TaskStatus status, Instant createdAt) {
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.status = Objects.requireNonNull(status, "status must not be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
    }

    public Task() {
        this("無題", TaskStatus.YET, Instant.now());
    }
    public Task(String title, TaskStatus status) {
        this(title, status, Instant.now());
    }
    public Task(String title) {
        this(title, TaskStatus.YET, Instant.now());
    }
    public Task(String title, Instant createdAt) {
        this(title, TaskStatus.YET, createdAt);
    }
    public Task(String title, Date createdAt) {
        this(title, TaskStatus.YET, Objects.requireNonNull(createdAt, "createdAt must not be null").toInstant());
    }

    public String getTitle() {
        return title;
    }
    public TaskStatus getStatus() {
        return status;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    public void setTitle(String title) {
        this.title = Objects.requireNonNull(title, "title must not be null");
    }
    public void setStatus(TaskStatus status) {
        this.status = Objects.requireNonNull(status, "status must not be null");
    }
    public void setCreatedAt(Instant createdAt) {
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
    }

    public void finish(){
        setStatus(TaskStatus.DONE);
    }

    @Override
    public String toString() {
        var createdAtZDT = this.createdAt.atZone(ZoneId.systemDefault());
        var dtformat = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
        return String.format("%s\t|%s\t|%s", this.title, this.status, dtformat.format(createdAtZDT));
    }

    public enum TaskStatus {
        DONE("完了"),
        YET("未完了"),
        DOING("実行中");

        private final String label;

        TaskStatus(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }
}
