package clone.slack.repository.workspace;

import clone.slack.entity.workspace.WorkSpace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WorkspaceRepository extends JpaRepository<WorkSpace, UUID> {

}
