package com.lihie.maayanproject.model;


import java.util.ArrayList;

public class Playlist {

    // Attributes
    private String playlistId;
    private String playlistName;
    private ArrayList<Song> songs;
    private String mood;
    private String spotifyPlaylistId;

    private String isPrivate;

    // Constructor
    public Playlist(String playlistId, String playlistName, String mood) {
        this.playlistId = playlistId;
        this.playlistName = playlistName;
        this.mood = mood;
        this.songs = new ArrayList<>();
        this.spotifyPlaylistId = "";
    }

    public Playlist(String playlistId, String playlistName, ArrayList<Song> songs, String mood, String spotifyPlaylistId, String isPrivate) {
        this.playlistId = playlistId;
        this.playlistName = playlistName;
        this.songs = songs;
        this.mood = mood;
        this.spotifyPlaylistId = spotifyPlaylistId;
        this.isPrivate = isPrivate;
    }

    public Playlist() {
    }

    // Getters
    public String getPlaylistId() {
        return playlistId;
    }

    public String getPlaylistName() {
        return playlistName;
    }

    public ArrayList<Song> getSongs() {
        return songs;
    }

    public String getMood() {
        return mood;
    }

    public String getSpotifyPlaylistId() {
        return spotifyPlaylistId;
    }

    // Setters
    public void setPlaylistName(String playlistName) {
        this.playlistName = playlistName;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public void setSpotifyPlaylistId(String spotifyPlaylistId) {
        this.spotifyPlaylistId = spotifyPlaylistId;
    }

    // Add a song to the playlist
    public void addSong(Song song) {
        if (song != null) {
            songs.add(song);
        }
    }

    // Remove a song from the playlist
    public void removeSong(Song song) {
        songs.remove(song);
    }

    // Get number of songs
    public int getSongsCount() {
        return songs.size();
    }

    // Check if playlist is empty
    public boolean isEmpty() {
        return songs.isEmpty();
    }

    // Clear the playlist
    public void clearPlaylist() {
        songs.clear();
    }

    public void setPlaylistId(String playlistId) {
        this.playlistId = playlistId;
    }

    public void setSongs(ArrayList<Song> songs) {
        this.songs = songs;
    }

    public String getIsPrivate() {
        return isPrivate;
    }

    public void setIsPrivate(String isPrivate) {
        this.isPrivate = isPrivate;
    }

    @Override
    public String toString() {
        return "Playlist{" +
                "playlistId='" + playlistId + '\'' +
                ", playlistName='" + playlistName + '\'' +
                ", songs=" + songs +
                ", mood='" + mood + '\'' +
                ", spotifyPlaylistId='" + spotifyPlaylistId + '\'' +
                '}';
    }
}
