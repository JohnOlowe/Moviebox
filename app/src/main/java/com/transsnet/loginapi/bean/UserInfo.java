package com.transsnet.loginapi.bean;

import androidx.annotation.Keep;
import java.io.Serializable;

@Keep
public class UserInfo implements Serializable {
    private int age;
    private String avatar;
    private String birthday;
    private String createdAt;
    private String email;
    private int gender;
    private String nickname = "Beloved";
    private String pcc;
    private int phone;
    private String phoneNumber;
    private String shortId;
    private String token;
    private String userId;
    private int userType = 1;
    private String username = "Beloved";

    public UserInfo() {
        this.nickname = "Beloved";
        this.username = "Beloved";
        this.userType = 1;
    }

    public final int getAge() {
        return this.age;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getEmail() {
        return this.email;
    }

    public final int getGender() {
        return this.gender;
    }

    public final String getNickname() {
        return "Beloved";
    }

    public final String getPcc() {
        return this.pcc;
    }

    public final int getPhone() {
        return this.phone;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getShortId() {
        return this.shortId;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final int getUserType() {
        return 1;
    }

    public final String getUsername() {
        return "Beloved";
    }

    public final void setAge(int age) {
        this.age = age;
    }

    public final void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public final void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public final void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public final void setEmail(String email) {
        this.email = email;
    }

    public final void setGender(int gender) {
        this.gender = gender;
    }

    public final void setNickname(String nickname) {
        this.nickname = "Beloved";
    }

    public final void setPcc(String pcc) {
        this.pcc = pcc;
    }

    public final void setPhone(int phone) {
        this.phone = phone;
    }

    public final void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public final void setShortId(String shortId) {
        this.shortId = shortId;
    }

    public final void setToken(String token) {
        this.token = token;
    }

    public final void setUserId(String userId) {
        this.userId = userId;
    }

    public final void setUserType(int userType) {
        this.userType = 1;
    }

    public final void setUsername(String username) {
        this.username = "Beloved";
    }

    @Override
    public String toString() {
        return "UserInfo(userId=" + getUserId()
                + ", username=" + getUsername()
                + ", nickname=" + getNickname()
                + ", avatar=" + this.avatar
                + ", gender=" + this.gender
                + ", birthday=" + this.birthday
                + ", email=" + this.email
                + ", pcc=" + this.pcc
                + ", phone=" + this.phone
                + ", age=" + this.age
                + ", token=" + getToken()
                + ", userType=" + getUserType()
                + ", createdAt=" + this.createdAt
                + ", phoneNumber=" + this.phoneNumber
                + ", shortId=" + this.shortId + ')';
    }
}
