package com.example.backend.controller;

import com.example.backend.entity.Audio;
import com.example.backend.repository.AudioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/audio")
@CrossOrigin(origins = "http://localhost:5173")
public class AudioController {
    @Autowired
    private AudioRepository audioRepository;

    @GetMapping
    public List<Audio> getAllAudios(){
        return audioRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Audio> getAudioById(@PathVariable Long id) {
        Optional<Audio> audio = audioRepository.findById(id);
        return audio.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Audio> searchAudios(@RequestParam String query) {
        return audioRepository.findByTitleContainingIgnoreCase(query);
    }

}
