package com.example.demo.service;

import com.example.demo.model.Post;

import java.util.List;
import java.util.Optional;

public interface PostService {
    Post create(Long userId, Post post);
    List<Post> getAll();
    Optional<Post> getById(Long id);
    List<Post> getByUserId(Long userId);
    Post update(Long id, Post post);
    void delete(Long id);
}
