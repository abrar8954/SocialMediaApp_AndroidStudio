package com.abrarsardarservices.tiny.Models;

public class UsersModel {
    String usrName, mail, password, userId, country, profilepic, userIdG, addFriend, sugg, notShowCurrent, pushvalue, about, userIdS /*,
    post, media_url, thumbnail, title*/;
    boolean showrequestedusers;

    UsersModel() {

    }

    //    public UsersModel(String usrName, String mail, String password, String userId) {
//        this.usrName = usrName;
//        this.mail = mail;
//        this.password = password;
//        this.userId = userId;
//    }

    //signup constructor
    public UsersModel(String usrName, String mail, String password, String country, String addFriend, String sugg, String notShowCurrent) {
        this.usrName = usrName;
        this.mail = mail;
        this.password = password;
        this.country = country;
        this.addFriend = addFriend;
        this.sugg = sugg;
        this.notShowCurrent= notShowCurrent;
    }

    public UsersModel(String profilepic) {
        this.profilepic = profilepic;
    }

    //    public UsersModel(String usrName, String profilepic) {
//        this.usrName= usrName;
//        this.profilepic= profilepic;
//    }

//    public UsersModel(String post, String title) {
//        this.post = post;
//        this.title = title;
//    }
//
//    public UsersModel(String title, String media_url, String thumbnail) {//, String description
//        this.title = title;
//        this.media_url = media_url;
//        this.thumbnail = thumbnail;
////        this.description = description;
//    }

    public String getUsrName() {
        return usrName;
    }

    public void setUsrName(String usrName) {
        this.usrName = usrName;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getProfilepic() {
        return profilepic;
    }

    public void setProfilepic(String profilepic) {
        this.profilepic = profilepic;
    }

    public String getUserIdG() {
        return userIdG;
    }

    public void setUserIdG(String userIdG) {
        this.userIdG = userIdG;
    }

    public String getAddFriend() {
        return addFriend;
    }

    public void setAddFriend(String addFriend) {
        this.addFriend = addFriend;
    }

    public String getSugg() {
        return sugg;
    }

    public void setSugg(String sugg) {
        this.sugg = sugg;
    }

    public String getNotShowCurrent() {
        return notShowCurrent;
    }

    public void setNotShowCurrent(String notShowCurrent) {
        this.notShowCurrent = notShowCurrent;
    }

    public String getPushvalue() {
        return pushvalue;
    }

    public void setPushvalue(String pushvalue) {
        this.pushvalue = pushvalue;
    }

    public boolean isShowrequestedusers() {
        return showrequestedusers;
    }

    public void setShowrequestedusers(boolean showrequestedusers) {
        this.showrequestedusers = showrequestedusers;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public String getUserIdS() {
        return userIdS;
    }

    public void setUserIdS(String userIdS) {
        this.userIdS = userIdS;
    }

    //    public String getPost() {
//        return post;
//    }
//
//    public void setPost(String post) {
//        this.post = post;
//    }
//
//    public String getMedia_url() {
//        return media_url;
//    }
//
//    public void setMedia_url(String media_url) {
//        this.media_url = media_url;
//    }
//
//    public String getThumbnail() {
//        return thumbnail;
//    }
//
//    public void setThumbnail(String thumbnail) {
//        this.thumbnail = thumbnail;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
}