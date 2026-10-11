/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class UGCVideoFavoriteResponse
implements Serializable {
    private final boolean isAffected;

    public UGCVideoFavoriteResponse(boolean bl) {
        this.isAffected = bl;
    }

    public static /* synthetic */ UGCVideoFavoriteResponse copy$default(UGCVideoFavoriteResponse uGCVideoFavoriteResponse, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = uGCVideoFavoriteResponse.isAffected;
        }
        return uGCVideoFavoriteResponse.copy(bl);
    }

    public final boolean component1() {
        return this.isAffected;
    }

    public final UGCVideoFavoriteResponse copy(boolean bl) {
        UGCVideoFavoriteResponse uGCVideoFavoriteResponse = new UGCVideoFavoriteResponse(bl);
        return uGCVideoFavoriteResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoFavoriteResponse;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoFavoriteResponse)object;
        bl2 = this.isAffected;
        boolean bl3 = ((UGCVideoFavoriteResponse)object).isAffected;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return e.a(this.isAffected);
    }

    public final boolean isAffected() {
        return this.isAffected;
    }

    public String toString() {
        boolean bl = this.isAffected;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoFavoriteResponse(isAffected=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

