package clone.slack.entity.conversation;

import clone.slack.entity.common.BaseEntity;
import clone.slack.entity.message.Message;
import clone.slack.entity.workspace.WorkSpace;
import clone.slack.enums.ConversationType;
import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "conversations")
public class Conversation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workspace_id", nullable = false)
    private WorkSpace workspace;

    @Enumerated(EnumType.STRING)
    private ConversationType type;

    private String name;

    @OneToMany(mappedBy = "conversation", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ConversationMember> members = new HashSet<>();

    @OneToMany(mappedBy = "conversation")
    private Set<Message> messages = new HashSet<>();

}
