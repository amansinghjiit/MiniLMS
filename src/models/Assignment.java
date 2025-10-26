package models;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Assignment {
    private String id;
    private String title;
    private String description;
    private LocalDateTime createdAt;
    // studentUsername -> submission text + time
    private Map<String, Submission> submissions = new HashMap<>();

    public Assignment(String id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }

    public static class Submission {
        public final String text;
        public final LocalDateTime time;
        public Submission(String text, LocalDateTime time) {
            this.text = text; this.time = time;
        }
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void addSubmission(String studentUsername, String text) {
        submissions.put(studentUsername, new Submission(text, LocalDateTime.now()));
    }

    public Map<String, Submission> getSubmissions() { return submissions; }

    @Override
    public String toString() {
        return id + " | " + title + " - " + description;
    }
}
