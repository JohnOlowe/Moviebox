/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import androidx.compose.foundation.e;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.VerticalRank;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SearchSubject
extends Subject
implements Serializable {
    private boolean showDivider;
    private VerticalRank verticalRank;
    private int viewType;

    public SearchSubject(int n8, VerticalRank verticalRank, boolean bl) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -1, -1 >>> 5, null);
        this.viewType = n8;
        this.verticalRank = verticalRank;
        this.showDivider = bl;
    }

    public static /* synthetic */ SearchSubject copy$default(SearchSubject searchSubject, int n8, VerticalRank verticalRank, boolean bl, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = searchSubject.viewType;
        }
        if ((n10 = n9 & 2) != 0) {
            verticalRank = searchSubject.verticalRank;
        }
        if ((n9 &= 4) != 0) {
            bl = searchSubject.showDivider;
        }
        return searchSubject.copy(n8, verticalRank, bl);
    }

    public final int component1() {
        return this.viewType;
    }

    public final VerticalRank component2() {
        return this.verticalRank;
    }

    public final boolean component3() {
        return this.showDivider;
    }

    public final SearchSubject copy(int n8, VerticalRank verticalRank, boolean bl) {
        SearchSubject searchSubject = new SearchSubject(n8, verticalRank, bl);
        return searchSubject;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SearchSubject;
        if (n8 == 0) {
            return false;
        }
        object = (SearchSubject)object;
        n8 = this.viewType;
        int n9 = ((SearchSubject)object).viewType;
        if (n8 != n9) {
            return false;
        }
        VerticalRank verticalRank = this.verticalRank;
        VerticalRank verticalRank2 = ((SearchSubject)object).verticalRank;
        n8 = Intrinsics.c(verticalRank, verticalRank2) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.showDivider ? 1 : 0;
        int n10 = ((SearchSubject)object).showDivider;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public final VerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        int n8;
        int n9 = this.viewType * 31;
        VerticalRank verticalRank = this.verticalRank;
        if (verticalRank == null) {
            n8 = 0;
            verticalRank = null;
        } else {
            n8 = verticalRank.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.showDivider);
        return n9 + n8;
    }

    public final void setShowDivider(boolean bl) {
        this.showDivider = bl;
    }

    public final void setVerticalRank(VerticalRank verticalRank) {
        this.verticalRank = verticalRank;
    }

    public final void setViewType(int n8) {
        this.viewType = n8;
    }

    public String toString() {
        int n8 = this.viewType;
        VerticalRank verticalRank = this.verticalRank;
        boolean bl = this.showDivider;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchSubject(viewType=");
        stringBuilder.append(n8);
        stringBuilder.append(", verticalRank=");
        stringBuilder.append(verticalRank);
        stringBuilder.append(", showDivider=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

