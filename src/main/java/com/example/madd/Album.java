package com.example.madd;

import java.util.List;

public class Album {
    private String name;
    private List<String> mediaFiles;

    public Album(String name, List<String> mediaFiles){
        this.name = name;
        this.mediaFiles = mediaFiles;
    }

    public String getName(){
        return name;
    }

    public List<String> getMediaFiles() {
        return mediaFiles;
    }
}
