package com.videohosting.api.service;

import com.videohosting.api.exception.ResourceNotFoundException;
import com.videohosting.api.model.Playlist;
import com.videohosting.api.repository.PlaylistRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;

    public PlaylistService(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    public List<Playlist> getAllPlaylists() { return playlistRepository.findAll(); }

    public Playlist getPlaylistById(Integer id) {
        return playlistRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Playlist not found with id: " + id));
    }

    @Transactional
    public Playlist createPlaylist(Playlist playlist) {
        playlist.setCreatedAt(LocalDateTime.now());
        playlist.setIsPrivate(false);
        return playlistRepository.save(playlist);
    }

    @Transactional
    public Playlist updatePlaylist(Integer id, Playlist playlistDetails) {
        Playlist playlist = getPlaylistById(id);
        playlist.setTitle(playlistDetails.getTitle());
        playlist.setDescription(playlistDetails.getDescription());
        playlist.setIsPrivate(playlistDetails.getIsPrivate());
        return playlistRepository.save(playlist);
    }

    @Transactional
    public void deletePlaylist(Integer id) {
        Playlist playlist = getPlaylistById(id);
        playlistRepository.delete(playlist);
    }
}