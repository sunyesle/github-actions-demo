package com.sunyesle.github_actions_demo.post;

import java.time.LocalDateTime;

public record PostResponse(Long id, String title, String content, LocalDateTime createdAt) {
}
