/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit.api;

import java.io.Serializable;

public final class RequstUserEntity
implements Serializable {
    private String avatar;
    private String birthday;
    private String city;
    private String country;
    private Integer gender;
    private String id;
    private String newAvatarPath;
    private String nickname;
    private String tempBucket;
    private String userBio;
    private String userId;

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final Integer getGender() {
        return this.gender;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNewAvatarPath() {
        return this.newAvatarPath;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getTempBucket() {
        return this.tempBucket;
    }

    public final String getUserBio() {
        return this.userBio;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setBirthday(String string2) {
        this.birthday = string2;
    }

    public final void setCity(String string2) {
        this.city = string2;
    }

    public final void setCountry(String string2) {
        this.country = string2;
    }

    public final void setGender(Integer n8) {
        this.gender = n8;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setNewAvatarPath(String string2) {
        this.newAvatarPath = string2;
    }

    public final void setNickname(String string2) {
        this.nickname = string2;
    }

    public final void setTempBucket(String string2) {
        this.tempBucket = string2;
    }

    public final void setUserBio(String string2) {
        this.userBio = string2;
    }

    public final void setUserId(String string2) {
        this.userId = string2;
    }
}

