/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import java.io.Serializable;
import java.util.List;

public class Staff
implements Serializable {
    private String avatarUrl;
    private String character;
    private String description;
    private String mySeeTime;
    private String name;
    private transient BiddingNativeManager nonAdDelegate;
    private String ops;
    private int seenStatus;
    private String staffId;
    private Integer staffType;
    private List staffTypes;
    private Integer subjectNum;

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getCharacter() {
        return this.character;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getMySeeTime() {
        return this.mySeeTime;
    }

    public final String getName() {
        return this.name;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final String getOps() {
        return this.ops;
    }

    public final int getSeenStatus() {
        return this.seenStatus;
    }

    public final String getStaffId() {
        return this.staffId;
    }

    public final Integer getStaffType() {
        return this.staffType;
    }

    public final List getStaffTypes() {
        return this.staffTypes;
    }

    public final Integer getSubjectNum() {
        return this.subjectNum;
    }

    public final void setAvatarUrl(String string2) {
        this.avatarUrl = string2;
    }

    public final void setCharacter(String string2) {
        this.character = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setMySeeTime(String string2) {
        this.mySeeTime = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setSeenStatus(int n8) {
        this.seenStatus = n8;
    }

    public final void setStaffId(String string2) {
        this.staffId = string2;
    }

    public final void setStaffType(Integer n8) {
        this.staffType = n8;
    }

    public final void setStaffTypes(List list2) {
        this.staffTypes = list2;
    }

    public final void setSubjectNum(Integer n8) {
        this.subjectNum = n8;
    }
}

