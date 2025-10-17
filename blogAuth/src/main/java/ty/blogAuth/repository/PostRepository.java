package ty.blogAuth.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import ty.blogAuth.model.Post;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByUsernameContainingIgnoreCase(String username);
    List<Post> findByTitleContainingIgnoreCase(String title);
}

