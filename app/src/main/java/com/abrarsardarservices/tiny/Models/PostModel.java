package com.abrarsardarservices.tiny.Models;

public class PostModel {
  String post, video, usrName, profilepic, userId, pushvalue;
  private String media_url, thumbnail, title; //, description

    public PostModel() {
    }

//    public PostModel(String post) {
//        this.post=post;
//    }

    public PostModel(String profilepic) {
        this.profilepic=profilepic;
    }

//    public PostModel(String post, String video) {
//        this.post = post;
//        this.video = video;
//    }

    public PostModel(String post, String title) {
        this.post = post;
        this.title = title;
    }

    public PostModel(String title, String media_url, String thumbnail) {//, String description
        this.title = title;
        this.media_url = media_url;
        this.thumbnail = thumbnail;
//        this.description = description;
    }



    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video;
    }

    public String getMedia_url() {
        return media_url;
    }

    public void setMedia_url(String media_url) {
        this.media_url = media_url;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

//    public String getDescription() {
//        return description;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUsrName() {
        return usrName;
    }

    public void setUsrName(String usrName) {
        this.usrName = usrName;
    }

    public String getProfilepic() {
        return profilepic;
    }

    public void setProfilepic(String profilepic) {
        this.profilepic = profilepic;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPushvalue() {
        return pushvalue;
    }

    public void setPushvalue(String pushvalue) {
        this.pushvalue = pushvalue;
    }
}
