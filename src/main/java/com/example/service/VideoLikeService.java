
package com.example.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.entity.AppUser;
import com.example.entity.Video;
import com.example.entity.VideoLike;
import com.example.repository.AppUserRepository;
import com.example.repository.VideoLikeRepository;
import com.example.repository.VideoRepository;

@Service
public class VideoLikeService {

    private final VideoLikeRepository videoLikeRepository;
    private final AppUserRepository appUserRepository;
    private final VideoRepository videoRepository;

    // Constructor Injection
    public VideoLikeService(
            VideoLikeRepository videoLikeRepository,
            AppUserRepository appUserRepository,
            VideoRepository videoRepository) {

        this.videoLikeRepository = videoLikeRepository;
        this.appUserRepository = appUserRepository;
        this.videoRepository = videoRepository;
    }

    // Create Like using current logged-in user
    public VideoLike createLike(UUID videoId, String email) {

        // 1. Find current logged-in user
        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        // 2. Find video
        Video video = videoRepository.findById(videoId)
                .orElseThrow(() ->
                    new RuntimeException("Video not found"));

        // 3. Check if user already liked this video
        boolean alreadyLiked =
                videoLikeRepository.existsByUser_IdAndVideo_Id(
                        user.getId(),
                        videoId
                );

        if (alreadyLiked) {
            throw new RuntimeException(
                    "You already liked this video"
            );
        }

        // 4. Create new like
        VideoLike like = new VideoLike();

        like.setUser(user);
        like.setVideo(video);

        // 5. Save like
        return videoLikeRepository.save(like);
    }

    // Read all likes
    public List<VideoLike> getLikes() {
        return videoLikeRepository.findAll();
    }

    // Read one like
    public VideoLike getLike(UUID id) {
        return videoLikeRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Like not found"));
    }

    // Update like
    public VideoLike updateLike(UUID id, VideoLike updatedLike) {

        VideoLike existingLike = videoLikeRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Like not found"));

        existingLike.setUser(updatedLike.getUser());
        existingLike.setVideo(updatedLike.getVideo());

        return videoLikeRepository.save(existingLike);
    }

    // Delete like
    public void deleteLike(UUID id) {
        videoLikeRepository.deleteById(id);
    }
}
