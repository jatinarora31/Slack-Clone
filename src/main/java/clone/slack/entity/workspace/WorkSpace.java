    package clone.slack.entity.workspace;

    import clone.slack.entity.common.BaseEntity;
    import clone.slack.entity.user.User;
    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Getter;
    import lombok.NoArgsConstructor;
    import lombok.Setter;
    import java.util.UUID;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @Entity
    @Table(name = "workspaces")
    public class WorkSpace extends BaseEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private UUID id;

        @Column(nullable = false, length = 100)
        private String name;

        @Column(nullable = false, unique = true)
        private String slug;

        @Column(nullable = false, length = 500)
        private String description;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "owner_id", nullable = false)
        private User owner;

    }
