package com.example.apptareas;

public class Task {
    private String title;
    private String description;
    private String dateTime;
    private int imageResId;
    private int audioResId;

    public Task(String title, String description, String dateTime, int imageResId, int audioResId) {
        this.title = title;
        this.description = description;
        this.dateTime = dateTime;
        this.imageResId = imageResId;
        this.audioResId = audioResId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDateTime() {
        return dateTime;
    }

    public int getImageResId() {
        return imageResId;
    }

    public int getAudioResId() {
        return audioResId;
    }
}
