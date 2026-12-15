package task.service.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "tb_task")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Builder
public class TaskModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title_task", length = 100)
    private String title;

    @Column(length = 500)
    private String subject;

    @Column(name = "status_task", nullable = false )
    private Boolean completed = false;

    @CreationTimestamp
    @Column(updatable = false)
    private Instant createdAt;

}
