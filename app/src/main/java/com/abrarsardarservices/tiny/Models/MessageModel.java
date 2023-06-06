package com.abrarsardarservices.tiny.Models;

public class MessageModel {
    String message, uId, messageId, pushvalue;
    Long timestamp;

    public MessageModel() {

    }

    public MessageModel(String message, String uId, Long timestamp) {
        this.message = message;
        this.uId = uId;
        this.timestamp = timestamp;
    }

//    public MessageModel(String message, String uId) {
//        this.message = message;
//        this.uId = uId;
//    }

    public MessageModel(String uId, String pushvalue) {
        this.uId = uId;
        this.pushvalue = pushvalue;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public String getuId() {
        return uId;
    }

    public void setuId(String uId) {
        this.uId = uId;
    }

    public String getPushvalue() {
        return pushvalue;
    }

    public void setPushvalue(String pushvalue) {
        this.pushvalue = pushvalue;
    }
}
