package com.videohosting.api.controller;

import com.videohosting.api.model.Playlist;
import com.videohosting.api.service.PlaylistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/playlists")
@Tag(name = "Плейлисты", description = "Управление плейлистами")
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @GetMapping
    @Operation(summary = "Получить все плейлисты")
    public List<Playlist> getAll() { return playlistService.getAllPlaylists(); }

    @GetMapping("/{id}")
    @Operation(summary = "Получить плейлист по ID")
    public Playlist getById(@PathVariable Integer id) { return playlistService.getPlaylistById(id); }

    @PostMapping
    @Operation(summary = "Создать плейлист")
    public Playlist create(@RequestBody Playlist playlist) { return playlistService.createPlaylist(playlist); }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить плейлист")
    public Playlist update(@PathVariable Integer id, @RequestBody Playlist playlist) {
        return playlistService.updatePlaylist(id, playlist);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить плейлист")
    public void delete(@PathVariable Integer id) { playlistService.deletePlaylist(id); }
}