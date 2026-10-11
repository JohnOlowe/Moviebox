/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MineNovelItem
implements Serializable {
    private String deeplink;
    private String icUrl;
    private String title;

    public MineNovelItem(String string2, String string3, String string4) {
        this.title = string2;
        this.deeplink = string3;
        this.icUrl = string4;
    }

    public static /* synthetic */ MineNovelItem copy$default(MineNovelItem mineNovelItem, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = mineNovelItem.title;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = mineNovelItem.deeplink;
        }
        if ((n8 &= 4) != 0) {
            string4 = mineNovelItem.icUrl;
        }
        return mineNovelItem.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.deeplink;
    }

    public final String component3() {
        return this.icUrl;
    }

    public final MineNovelItem copy(String string2, String string3, String string4) {
        MineNovelItem mineNovelItem = new MineNovelItem(string2, string3, string4);
        return mineNovelItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MineNovelItem;
        if (!bl2) {
            return false;
        }
        object = (MineNovelItem)object;
        String string2 = this.title;
        String string3 = ((MineNovelItem)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.deeplink;
        string3 = ((MineNovelItem)object).deeplink;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.icUrl;
        object = ((MineNovelItem)object).icUrl;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getIcUrl() {
        return this.icUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.deeplink;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.icUrl;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setDeeplink(String string2) {
        this.deeplink = string2;
    }

    public final void setIcUrl(String string2) {
        this.icUrl = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.deeplink;
        String string4 = this.icUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MineNovelItem(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string3);
        stringBuilder.append(", icUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

