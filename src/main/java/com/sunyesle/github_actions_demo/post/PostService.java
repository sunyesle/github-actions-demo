package com.sunyesle.github_actions_demo.post;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;

    public List<PostResponse> getAll() {
        return postRepository.findAll().stream()
                .map(m -> new PostResponse(m.getId(), m.getTitle(), m.getContent(), m.getCreatedAt())
                ).toList();
    }

    public void save(PostRequest postRequest) {
        postRepository.save(new Post(postRequest.title(), postRequest.content()));
    }
}
