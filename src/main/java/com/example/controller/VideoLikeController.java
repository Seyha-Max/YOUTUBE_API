
package com.example.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.example.entity.VideoLike;
import com.example.service.VideoLikeService;

@RestController
@RequestMapping("/api/video-likes")
public class VideoLikeController {

    private final VideoLikeService videoLikeService;

    public VideoLikeController(VideoLikeService videoLikeService) {
        this.videoLikeService = videoLikeService;
    }

    // Like a video using the current logged-in user
    @PostMapping("/{videoId}")
    public ResponseEntity<VideoLike> createLike(
            @PathVariable UUID videoId,
            @AuthenticationPrincipal UserDetails userDetails) {

        VideoLike like = videoLikeService.createLike(
                videoId,
                userDetails.getUsername()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(like);
    }

    // Get all likes
    @GetMapping
    public ResponseEntity<?> getLikes() {
        return ResponseEntity.ok(videoLikeService.getLikes());
    }

    // Get like by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getLike(@PathVariable UUID id) {
        return ResponseEntity.ok(videoLikeService.getLike(id));
    }

    // Unlike a video
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLike(@PathVariable UUID id) {
        videoLikeService.deleteLike(id);
        return ResponseEntity.noContent().build();
    }
}
