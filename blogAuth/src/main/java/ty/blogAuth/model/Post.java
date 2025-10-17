package ty.blogAuth.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "posts")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    private String imageURL;

    @Column(nullable = false, length = 5000)
    private String content;

    @Column(nullable = false)
    private String username;

    private LocalDateTime createdAt = LocalDateTime.now();
}
