package com.liaoyanzhe.pkm.entity;
import java.time.LocalDateTime;
public class Note {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    public Note() {
        this.createTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }
    public Note(String title, String content) {
        this();
        this.title = title;
        this.content = content;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
        this.updateTime = LocalDateTime.now();
    }
}
