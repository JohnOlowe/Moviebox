/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import kotlin.jvm.internal.Intrinsics;

public final class BffNovelSubItem {
    private final String icon;
    private final String title;
    private final String url;

    public BffNovelSubItem(String string2, String string3, String string4) {
        this.title = string2;
        this.url = string3;
        this.icon = string4;
    }

    public static /* synthetic */ BffNovelSubItem copy$default(BffNovelSubItem bffNovelSubItem, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = bffNovelSubItem.title;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = bffNovelSubItem.url;
        }
        if ((n8 &= 4) != 0) {
            string4 = bffNovelSubItem.icon;
        }
        return bffNovelSubItem.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.icon;
    }

    public final BffNovelSubItem copy(String string2, String string3, String string4) {
        BffNovelSubItem bffNovelSubItem = new BffNovelSubItem(string2, string3, string4);
        return bffNovelSubItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffNovelSubItem;
        if (!bl2) {
            return false;
        }
        object = (BffNovelSubItem)object;
        String string2 = this.title;
        String string3 = ((BffNovelSubItem)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.url;
        string3 = ((BffNovelSubItem)object).url;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.icon;
        object = ((BffNovelSubItem)object).icon;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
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
        String string3 = this.url;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.icon;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.url;
        String string4 = this.icon;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffNovelSubItem(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(", icon=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

