package com.example.demo.service.impl;

import com.example.demo.model.Post;
import com.example.demo.model.User;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.PostService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostServiceImpl implements PostService {
    private final PostRepository postRepo;
    private final UserRepository userRepo;

    public PostServiceImpl(PostRepository postRepo, UserRepository userRepo) {
        this.postRepo = postRepo;
        this.userRepo = userRepo;
    }

    @Override
    public Post create(Long userId, Post post) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        post.setUser(user);
        return postRepo.save(post);
    }

    @Override
    public List<Post> getAll() {
        return postRepo.findAll();
    }

    @Override
    public Optional<Post> getById(Long id) {
        return postRepo.findById(id);
    }

    @Override
    public List<Post> getByUserId(Long userId) {
        return postRepo.findByUserId(userId);
    }

    @Override
    public Post update(Long id, Post post) {
        return postRepo.findById(id).map(p -> {
            p.setTitle(post.getTitle());
            p.setContent(post.getContent());
            return postRepo.save(p);
        }).orElseThrow(() -> new RuntimeException("Post not found"));
    }

    @Override
    public void delete(Long id) {
        postRepo.deleteById(id);
    }
}
