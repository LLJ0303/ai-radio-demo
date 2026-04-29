package com.radio.pojo;

import java.util.List;

public class RecommendResponse {
    private String timeSlot;          // 时间段描述
    private String personality;       // 音乐人格
    private List<Song> songs;         // 推荐歌曲
    private String djTalk;            // AI 电台语

    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    public String getPersonality() { return personality; }
    public void setPersonality(String personality) { this.personality = personality; }
    public List<Song> getSongs() { return songs; }
    public void setSongs(List<Song> songs) { this.songs = songs; }
    public String getDjTalk() { return djTalk; }
    public void setDjTalk(String djTalk) { this.djTalk = djTalk; }

    public static class Song {
        private String name;
        private String artist;
        private String reason;        // 推荐理由
        private String coverUrl;      // 封面（网易云封面占位）

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getArtist() { return artist; }
        public void setArtist(String artist) { this.artist = artist; }
        public String getReason() { return reason; }
        public void setReason(String reason) { this.reason = reason; }
        public String getCoverUrl() { return coverUrl; }
        public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }
    }
}
