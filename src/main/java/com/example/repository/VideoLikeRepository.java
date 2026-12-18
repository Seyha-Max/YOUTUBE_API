package com.example.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.VideoLike;

public interface VideoLikeRepository
        extends JpaRepository<VideoLike, UUID> {

    boolean existsByUser_IdAndVideo_Id(
            UUID userId,
            UUID videoId
    );

    long countByVideo_Id(UUID videoId);

    void deleteByUser_IdAndVideo_Id(
            UUID userId,
            UUID videoId
    );
}