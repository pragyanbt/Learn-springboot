package org.guide42.SpringStarter.config;

import java.util.List;

import org.guide42.SpringStarter.models.Account;
import org.guide42.SpringStarter.models.Post;
import org.guide42.SpringStarter.services.AccountService;
import org.guide42.SpringStarter.services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SeedData implements CommandLineRunner {
    @Autowired
    private PostService postService;

    @Autowired
    private AccountService accountService;

    @Override
    public void run(String... args) throws Exception {

        Account account01 = new Account();
        Account account02 = new Account();

        account01.setEmail("account01@guide42.org");
        account01.setPassword("password01");
        account01.setFirstname("User01");


        account02.setEmail("account02@guide42.org");
        account02.setPassword("password02");
        account02.setFirstname("User02");

        accountService.save(account01);
        accountService.save(account02);

        List<Post> posts = postService.getAll();
        if (posts.size() == 0) {
            Post post01 = new Post();
            post01.setTitle("Post01");
            post01.setBody("This is the body of Post 01.......");
            post01.setAccount(account01);
            postService.save(post01);

            Post post02 = new Post();
            post02.setTitle("Post02");
            post02.setBody("This is the body of Post 02.......");
            post01.setAccount(account02);
            postService.save(post02);

        }
    }
}

