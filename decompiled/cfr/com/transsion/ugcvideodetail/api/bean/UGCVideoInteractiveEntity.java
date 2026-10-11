/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import java.io.Serializable;

public final class UGCVideoInteractiveEntity
implements Serializable {
    private int reqType;
    private String ugcVideoId;

    public final int getReqType() {
        return this.reqType;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final void setReqType(int n8) {
        this.reqType = n8;
    }

    public final void setUgcVideoId(String string2) {
        this.ugcVideoId = string2;
    }
}

