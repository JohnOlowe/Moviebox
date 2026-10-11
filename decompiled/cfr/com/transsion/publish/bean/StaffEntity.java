/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.bean;

import java.io.Serializable;

public final class StaffEntity
implements Serializable {
    private String avatarUrl;
    private String character;
    private String name;
    private String releaseDate;
    private Integer staffType;

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getCharacter() {
        return this.character;
    }

    public final String getName() {
        return this.name;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final Integer getStaffType() {
        return this.staffType;
    }

    public final void setAvatarUrl(String string2) {
        this.avatarUrl = string2;
    }

    public final void setCharacter(String string2) {
        this.character = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setStaffType(Integer n8) {
        this.staffType = n8;
    }
}

