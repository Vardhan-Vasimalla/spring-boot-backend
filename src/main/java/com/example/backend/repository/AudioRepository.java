package com.example.backend.repository;

import com.example.backend.entity.Audio;
import org.hibernate.dialect.function.array.AbstractArrayTrimFunction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AudioRepository extends JpaRepository<Audio, Long> {
    List<Audio> findByArtistContainingIgnoreCase(String artist);
    List<Audio> findByTitleContainingIgnoreCase(String title);

}
