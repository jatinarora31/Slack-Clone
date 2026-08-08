package clone.slack.exception;

public class WorkspaceNotFound extends RuntimeException {

    public WorkspaceNotFound(String message) {
        super(message);
    }
}
