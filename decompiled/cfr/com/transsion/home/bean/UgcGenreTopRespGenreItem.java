/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import com.transsion.ugcvideodetail.api.bean.UGCContent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UgcGenreTopRespGenreItem {
    public static final int $stable = 8;
    private final Integer number;
    private final String stationSource;
    private final UGCContent ugcContent;

    public UgcGenreTopRespGenreItem() {
        this(null, null, null, 7, null);
    }

    public UgcGenreTopRespGenreItem(UGCContent uGCContent, Integer n8, String string2) {
        this.ugcContent = uGCContent;
        this.number = n8;
        this.stationSource = string2;
    }

    public /* synthetic */ UgcGenreTopRespGenreItem(UGCContent uGCContent, Integer n8, String string2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            uGCContent = null;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = null;
        }
        if ((n9 &= 4) != 0) {
            string2 = null;
        }
        this(uGCContent, n8, string2);
    }

    public static /* synthetic */ UgcGenreTopRespGenreItem copy$default(UgcGenreTopRespGenreItem ugcGenreTopRespGenreItem, UGCContent uGCContent, Integer n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            uGCContent = ugcGenreTopRespGenreItem.ugcContent;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = ugcGenreTopRespGenreItem.number;
        }
        if ((n9 &= 4) != 0) {
            string2 = ugcGenreTopRespGenreItem.stationSource;
        }
        return ugcGenreTopRespGenreItem.copy(uGCContent, n8, string2);
    }

    public final UGCContent component1() {
        return this.ugcContent;
    }

    public final Integer component2() {
        return this.number;
    }

    public final String component3() {
        return this.stationSource;
    }

    public final UgcGenreTopRespGenreItem copy(UGCContent uGCContent, Integer n8, String string2) {
        UgcGenreTopRespGenreItem ugcGenreTopRespGenreItem = new UgcGenreTopRespGenreItem(uGCContent, n8, string2);
        return ugcGenreTopRespGenreItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UgcGenreTopRespGenreItem;
        if (!bl2) {
            return false;
        }
        object = (UgcGenreTopRespGenreItem)object;
        Object object2 = this.ugcContent;
        Object object3 = ((UgcGenreTopRespGenreItem)object).ugcContent;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.number;
        object3 = ((UgcGenreTopRespGenreItem)object).number;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.stationSource;
        object = ((UgcGenreTopRespGenreItem)object).stationSource;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getNumber() {
        return this.number;
    }

    public final String getStationSource() {
        return this.stationSource;
    }

    public final UGCContent getUgcContent() {
        return this.ugcContent;
    }

    public int hashCode() {
        int n8;
        int n9;
        UGCContent uGCContent = this.ugcContent;
        int n10 = 0;
        if (uGCContent == null) {
            n9 = 0;
            uGCContent = null;
        } else {
            n9 = uGCContent.hashCode();
        }
        n9 *= 31;
        Object object = this.number;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.stationSource;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        UGCContent uGCContent = this.ugcContent;
        Integer n8 = this.number;
        String string2 = this.stationSource;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UgcGenreTopRespGenreItem(ugcContent=");
        stringBuilder.append(uGCContent);
        stringBuilder.append(", number=");
        stringBuilder.append(n8);
        stringBuilder.append(", stationSource=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

