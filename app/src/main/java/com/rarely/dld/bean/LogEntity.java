package com.rarely.dld.bean;

public class LogEntity {
    private long timestamp;
    private String content;
    private String title;

    public LogEntity(long timestamp, String content, String title) {
        this.timestamp = timestamp;
        this.content = content;
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
