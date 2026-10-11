/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api;

import in.a;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class GroupBean
extends a
implements Serializable {
    private String avatar;
    private String creatorId;
    private String des;
    private String description;
    private String groupId;
    private boolean hasJoin;
    private String lastPostTime;
    private String name;
    private String newPostCount;
    private String num = "0";
    private String ops;
    private String postCount;
    private boolean select;
    private String userCount;

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getCreatorId() {
        return this.creatorId;
    }

    public final String getDes() {
        return this.des;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final boolean getHasJoin() {
        return this.hasJoin;
    }

    public final String getLastPostTime() {
        return this.lastPostTime;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNewPostCount() {
        return this.newPostCount;
    }

    public final String getNum() {
        return this.num;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPostCount() {
        return this.postCount;
    }

    public final boolean getSelect() {
        return this.select;
    }

    public final String getUserCount() {
        return this.userCount;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setCreatorId(String string2) {
        this.creatorId = string2;
    }

    public final void setDes(String string2) {
        this.des = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setGroupId(String string2) {
        this.groupId = string2;
    }

    public final void setHasJoin(boolean bl) {
        this.hasJoin = bl;
    }

    public final void setLastPostTime(String string2) {
        this.lastPostTime = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setNewPostCount(String string2) {
        this.newPostCount = string2;
    }

    public final void setNum(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.num = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPostCount(String string2) {
        this.postCount = string2;
    }

    public final void setSelect(boolean bl) {
        this.select = bl;
    }

    public final void setUserCount(String string2) {
        this.userCount = string2;
    }
}

