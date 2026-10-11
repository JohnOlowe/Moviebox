/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class UserEntity
implements Serializable {
    private final String FEMALE;
    private final String MALE;
    private String age;
    private String avatarUrl;
    private String birthday;
    private String city;
    private String country;
    private int follower;
    private int following;
    private Boolean isFollowHe;
    private Boolean isFollowMe;
    private int likes;
    private String name;
    private String receiveLikes;
    private String sex;
    private String tokenUpload;
    private String userId;
    private int videos;

    public UserEntity() {
        String string2;
        this.FEMALE = "F";
        this.MALE = "M";
        this.receiveLikes = string2 = "";
        this.tokenUpload = string2;
    }

    public final String getAge() {
        return this.age;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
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

    public final String getFEMALE() {
        return this.FEMALE;
    }

    public final int getFollower() {
        return this.follower;
    }

    public final int getFollowing() {
        return this.following;
    }

    public final int getLikes() {
        return this.likes;
    }

    public final String getMALE() {
        return this.MALE;
    }

    public final String getName() {
        return this.name;
    }

    public final String getReceiveLikes() {
        return this.receiveLikes;
    }

    public final String getSex() {
        return this.sex;
    }

    public final String getTokenUpload() {
        return this.tokenUpload;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final int getVideos() {
        return this.videos;
    }

    public final boolean isFemale() {
        String string2 = this.FEMALE;
        String string3 = this.sex;
        return Intrinsics.c(string2, string3);
    }

    public final Boolean isFollowHe() {
        return this.isFollowHe;
    }

    public final Boolean isFollowMe() {
        return this.isFollowMe;
    }

    public final boolean isMale() {
        String string2 = this.MALE;
        String string3 = this.sex;
        return Intrinsics.c(string2, string3);
    }

    public final void setAge(String string2) {
        this.age = string2;
    }

    public final void setAvatarUrl(String string2) {
        this.avatarUrl = string2;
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

    public final void setFollowHe(Boolean bl) {
        this.isFollowHe = bl;
    }

    public final void setFollowMe(Boolean bl) {
        this.isFollowMe = bl;
    }

    public final void setFollower(int n8) {
        this.follower = n8;
    }

    public final void setFollowing(int n8) {
        this.following = n8;
    }

    public final void setLikes(int n8) {
        this.likes = n8;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setReceiveLikes(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.receiveLikes = string2;
    }

    public final void setSex(String string2) {
        this.sex = string2;
    }

    public final void setTokenUpload(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.tokenUpload = string2;
    }

    public final void setUserId(String string2) {
        this.userId = string2;
    }

    public final void setVideos(int n8) {
        this.videos = n8;
    }
}

