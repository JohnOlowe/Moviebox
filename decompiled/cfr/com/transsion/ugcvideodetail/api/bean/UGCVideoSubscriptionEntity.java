/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import java.io.Serializable;

public final class UGCVideoSubscriptionEntity
implements Serializable {
    private boolean subscribe = true;
    private String targetUID;

    public final boolean getSubscribe() {
        return this.subscribe;
    }

    public final String getTargetUID() {
        return this.targetUID;
    }

    public final void setSubscribe(boolean bl) {
        this.subscribe = bl;
    }

    public final void setTargetUID(String string2) {
        this.targetUID = string2;
    }
}

