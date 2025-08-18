package org.guide42.SpringStarter.config;

import java.util.List;

import org.guide42.SpringStarter.models.Post;
import org.guide42.SpringStarter.services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SeedData implements CommandLineRunner {
    @Autowired
    private PostService postService;

    @Override
    public void run(String... args) throws Exception {
        List<Post> posts = postService.getAll();
        if (posts.size() == 0) {
            Post post01 = new Post();
            post01.setTitle("Post01");
            post01.setBody("This is the body of Post 01.......");
            postService.save(post01);

            Post post02 = new Post();
            post02.setTitle("Post02");
            post02.setBody("This is the body of Post 02.......");
            postService.save(post02);

        }
    }
}