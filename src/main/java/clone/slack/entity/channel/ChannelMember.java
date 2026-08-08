package clone.slack.entity.channel;

import clone.slack.entity.common.BaseEntity;
import clone.slack.entity.user.User;
import jakarta.persistence.*;
import lombok.Data;

import javax.management.relation.Role;

@Data
@Entity
@Table(name = "channel_members")
public class ChannelMember extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "channel_id", nullable = false)
    private Channel channel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    private Role role;

}
