package com.crontime.demo.service;

import com.crontime.demo.model.Post;
import com.crontime.demo.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    // Scheduled to run every minute
    @Scheduled(cron = "0 * * * * ?")
    public void generatePost() {
        Post post = new Post("hello", "world");
        postRepository.save(post);
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }
}