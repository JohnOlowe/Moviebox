/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.bean;

import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MessageEntity
implements Serializable {
    private String avator;
    private String commentId;
    private List commentImages;
    private String commentStatus;
    private String content;
    private String createdAt;
    private String deeplink;
    private Cover image;
    private String messageId;
    private String nickname;
    private String picture;
    private String sendUid;
    private String status;
    private String title;
    private String topicId;
    private String topicType;
    private String type;
    private String url;

    public MessageEntity() {
        String string2;
        this.createdAt = string2 = "";
        this.type = string2;
        this.avator = string2;
        this.picture = string2;
        this.url = string2;
        this.nickname = string2;
        this.status = string2;
        this.sendUid = string2;
        this.topicId = string2;
        this.commentId = string2;
        this.commentStatus = string2;
    }

    public final String getAvator() {
        return this.avator;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final List getCommentImages() {
        return this.commentImages;
    }

    public final String getCommentStatus() {
        return this.commentStatus;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final Cover getImage() {
        return this.image;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getPicture() {
        return this.picture;
    }

    public final String getSendUid() {
        return this.sendUid;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTopicId() {
        return this.topicId;
    }

    public final String getTopicType() {
        return this.topicType;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setAvator(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.avator = string2;
    }

    public final void setCommentId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.commentId = string2;
    }

    public final void setCommentImages(List list2) {
        this.commentImages = list2;
    }

    public final void setCommentStatus(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.commentStatus = string2;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setCreatedAt(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.createdAt = string2;
    }

    public final void setDeeplink(String string2) {
        this.deeplink = string2;
    }

    public final void setImage(Cover cover) {
        this.image = cover;
    }

    public final void setMessageId(String string2) {
        this.messageId = string2;
    }

    public final void setNickname(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.nickname = string2;
    }

    public final void setPicture(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.picture = string2;
    }

    public final void setSendUid(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.sendUid = string2;
    }

    public final void setStatus(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.status = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setTopicId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.topicId = string2;
    }

    public final void setTopicType(String string2) {
        this.topicType = string2;
    }

    public final void setType(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.type = string2;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }
}

