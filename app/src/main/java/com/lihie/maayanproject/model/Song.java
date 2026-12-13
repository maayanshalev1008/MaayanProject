package com.lihie.maayanproject.model;

public class Song {



    private String songId;
        private String songName;
        private String artistName;
        private String genre;
        private String language;



        private String spotifySongId;

        public Song(String songId, String songName,
                    String artistName, String genre,
                    String language, String spotifySongId) {

            this.songId = songId;
            this.songName = songName;
            this.artistName = artistName;
            this.genre = genre;
            this.language = language;
            this.spotifySongId = spotifySongId;
        }

        public String getSongName() {
            return songName;
        }

        public String getArtistName() {
            return artistName;
        }

        public String getGenre() {
            return genre;
        }

        public String getLanguage() {
            return language;
        }


    public String getSongId() {
        return songId;
    }

    public void setSongId(String songId) {
        this.songId = songId;
    }

    public void setSongName(String songName) {
        this.songName = songName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getSpotifySongId() {
        return spotifySongId;
    }

    public void setSpotifySongId(String spotifySongId) {
        this.spotifySongId = spotifySongId;
    }

    @Override
    public String toString() {
        return "Song{" +
                "songId='" + songId + '\'' +
                ", songName='" + songName + '\'' +
                ", artistName='" + artistName + '\'' +
                ", genre='" + genre + '\'' +
                ", language='" + language + '\'' +
                ", spotifySongId='" + spotifySongId + '\'' +
                '}';
    }
}


