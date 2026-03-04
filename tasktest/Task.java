package tasktest;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Task {
    private String title; // non-null
    private TaskStatus status; // non-null
    private String note; // nullable
    private Instant limitAt; // nullable
    private Instant createdAt; // non-null
    private Instant updateAt; // non-null

    public Task(String title, TaskStatus status, String note, Instant limitAt, Instant createdAt, Instant updateAt) {
        this.title = Objects.requireNonNullElse(title, "タイトルなし");
        this.status = Objects.requireNonNullElse(status, TaskStatus.EMPTY);
        this.note = Objects.requireNonNullElse(note, "");
        this.limitAt = limitAt;
        this.createdAt = Objects.requireNonNullElse(createdAt, Instant.now());
        this.updateAt = Objects.requireNonNullElse(updateAt, Instant.now());
    }

    public Task(String title, String note, Instant limit){
        this(title, null, note, limit, null, null);
    }

    public Task(String title, String note){
        this(title, null, note, null, null, null);
    }

    public Task(String title){
        this(title, null, null, null, null, null);
    }

    public Task(String title, Instant limit){
        this(title, null, null, limit, null, null);
    }

    public String getTitle() {
        return title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public String getNote() {
        return note;
    }

    public Instant getLimitAt() {
        return limitAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdateAt() {
        return updateAt;
    }

    public void setTitle(String title) {
        this.title = Objects.requireNonNullElse(title, "タイトルなし");
        touch();
    }

    public void setStatus(TaskStatus status) {
        this.status = Objects.requireNonNullElse(status, TaskStatus.EMPTY);
        touch();
    }

    public void setNote(String note) {
        this.note = Objects.requireNonNullElse(note,"");
        touch();
    }

    public void setLimitAt(Instant limitAt) {
        this.limitAt = limitAt;
        touch();
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = Objects.requireNonNullElse(createdAt, Instant.now());
        touch();
    }

    public void finish() {
        setStatus(TaskStatus.DONE);
    }

    private void touch() {
        this.updateAt = Instant.now();
    }

    @Override
    public String toString() {
        var dtFormat = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
        var limit = this.limitAt == null ? "-" : dtFormat.format(this.limitAt.atZone(ZoneId.systemDefault()));
        var memo = this.note == null || this.note.isBlank() ? "-" : this.note;
        return String.format("%s\t|%s\t|期限:%17s\t|メモ:%s", this.title, this.status, limit, memo);
    }

    public enum TaskStatus {
        DONE("完了"),
        YET("未完了"),
        DOING("実行中"),
        STOP("中断"),
        EMPTY("未設定");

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
