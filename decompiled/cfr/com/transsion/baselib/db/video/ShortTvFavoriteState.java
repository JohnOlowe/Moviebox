/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvFavoriteState
implements Serializable {
    private String favoriteNum;
    private String favoriteTime;
    private boolean hasFavorite;
    private String subjectId = "";

    public final String getFavoriteNum() {
        return this.favoriteNum;
    }

    public final String getFavoriteTime() {
        return this.favoriteTime;
    }

    public final boolean getHasFavorite() {
        return this.hasFavorite;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final void setFavoriteNum(String string2) {
        this.favoriteNum = string2;
    }

    public final void setFavoriteTime(String string2) {
        this.favoriteTime = string2;
    }

    public final void setHasFavorite(boolean bl) {
        this.hasFavorite = bl;
    }

    public final void setSubjectId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.subjectId = string2;
    }
}

