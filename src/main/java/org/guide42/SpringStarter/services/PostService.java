package org.guide42.SpringStarter.services;

import java.util.List;
import java.util.Optional;
import org.guide42.SpringStarter.models.Post;
import org.guide42.SpringStarter.repositories.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PostService {
    @Autowired
    private PostRepository postRepository;

    public Optional<Post> getPostById(Long id) {
        return postRepository.findById(id);
    }

    public List<Post> getAll() {
        return postRepository.findAll();
    }

    public void delete(Post post) {
        postRepository.delete(post);
        
    }
    public Post save(Post post01) {
        if(post01.getId() == null) {
            post01.setCreatedAt(java.time.LocalDateTime.now());
        }
        return postRepository.save(post01);
    }

    
}
