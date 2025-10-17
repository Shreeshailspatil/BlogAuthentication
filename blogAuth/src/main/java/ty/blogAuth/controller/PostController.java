package ty.blogAuth.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import ty.blogAuth.model.Post;
import ty.blogAuth.repository.PostRepository;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin
public class PostController {

    @Autowired
    private PostRepository postRepo;

    @GetMapping
    public List<Post> getAllPosts(@RequestParam(required = false) String search) {
        if (search != null && !search.isEmpty()) {
            return postRepo.findByTitleContainingIgnoreCase(search);
        }
        return postRepo.findAll();
    }

    @GetMapping("/{id}")
    public Post getPost(@PathVariable Long id) {
        return postRepo.findById(id).orElseThrow();
    }

    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postRepo.save(post);
    }

    @PutMapping("/{id}")
    public Post updatePost(@PathVariable Long id, @RequestBody Post updatedPost) {
        Post existing = postRepo.findById(id).orElseThrow();
        if (!existing.getUsername().equals(updatedPost.getUsername())) {
            throw new RuntimeException("Unauthorized");
        }
        existing.setTitle(updatedPost.getTitle());
        existing.setContent(updatedPost.getContent());
        existing.setImageURL(updatedPost.getImageURL());
        return postRepo.save(existing);
    }

    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable Long id, @RequestParam String username) {
        Post existing = postRepo.findById(id).orElseThrow();
        if (!existing.getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized");
        }
        postRepo.delete(existing);
        return "Post deleted successfully";
    }
}

