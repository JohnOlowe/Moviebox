/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class UGCVideoLikeResponse
implements Serializable {
    private final boolean isAffected;
    private final int likes;

    public UGCVideoLikeResponse(boolean bl, int n8) {
        this.isAffected = bl;
        this.likes = n8;
    }

    public static /* synthetic */ UGCVideoLikeResponse copy$default(UGCVideoLikeResponse uGCVideoLikeResponse, boolean bl, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = uGCVideoLikeResponse.isAffected;
        }
        if ((n9 &= 2) != 0) {
            n8 = uGCVideoLikeResponse.likes;
        }
        return uGCVideoLikeResponse.copy(bl, n8);
    }

    public final boolean component1() {
        return this.isAffected;
    }

    public final int component2() {
        return this.likes;
    }

    public final UGCVideoLikeResponse copy(boolean bl, int n8) {
        UGCVideoLikeResponse uGCVideoLikeResponse = new UGCVideoLikeResponse(bl, n8);
        return uGCVideoLikeResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UGCVideoLikeResponse;
        if (n8 == 0) {
            return false;
        }
        object = (UGCVideoLikeResponse)object;
        n8 = this.isAffected;
        int n9 = ((UGCVideoLikeResponse)object).isAffected;
        if (n8 != n9) {
            return false;
        }
        n8 = this.likes;
        int n10 = ((UGCVideoLikeResponse)object).likes;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getLikes() {
        return this.likes;
    }

    public int hashCode() {
        int n8 = e.a(this.isAffected) * 31;
        int n9 = this.likes;
        return n8 + n9;
    }

    public final boolean isAffected() {
        return this.isAffected;
    }

    public String toString() {
        boolean bl = this.isAffected;
        int n8 = this.likes;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoLikeResponse(isAffected=");
        stringBuilder.append(bl);
        stringBuilder.append(", likes=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

