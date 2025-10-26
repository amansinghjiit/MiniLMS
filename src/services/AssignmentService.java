package services;

import models.Assignment;
import java.util.UUID;

public class AssignmentService {
    public Assignment createAssignment(String title, String description) {
        String id = "A-" + UUID.randomUUID().toString().substring(0,8);
        return new Assignment(id, title, description);
    }

    public boolean submitAssignment(Assignment a, String studentUsername, String text) {
        if (a == null) return false;
        // overwrite allowed or prevent? we will overwrite (or you can check and prevent)
        a.addSubmission(studentUsername, text);
        return true;
    }
}
