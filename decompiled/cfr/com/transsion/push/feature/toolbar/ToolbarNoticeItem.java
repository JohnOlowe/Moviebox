/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ToolbarNoticeItem
implements Serializable {
    private final String cover;
    private final String deeplink;
    private transient boolean isDefault;
    private final String text;

    public ToolbarNoticeItem() {
        this(null, null, null, 7, null);
    }

    public ToolbarNoticeItem(String string2, String string3, String string4) {
        this.cover = string2;
        this.text = string3;
        this.deeplink = string4;
    }

    public /* synthetic */ ToolbarNoticeItem(String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n8 &= 4) != 0) {
            string4 = null;
        }
        this(string2, string3, string4);
    }

    public static /* synthetic */ ToolbarNoticeItem copy$default(ToolbarNoticeItem toolbarNoticeItem, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = toolbarNoticeItem.cover;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = toolbarNoticeItem.text;
        }
        if ((n8 &= 4) != 0) {
            string4 = toolbarNoticeItem.deeplink;
        }
        return toolbarNoticeItem.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.cover;
    }

    public final String component2() {
        return this.text;
    }

    public final String component3() {
        return this.deeplink;
    }

    public final ToolbarNoticeItem copy(String string2, String string3, String string4) {
        ToolbarNoticeItem toolbarNoticeItem = new ToolbarNoticeItem(string2, string3, string4);
        return toolbarNoticeItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ToolbarNoticeItem;
        if (!bl2) {
            return false;
        }
        object = (ToolbarNoticeItem)object;
        String string2 = this.cover;
        String string3 = ((ToolbarNoticeItem)object).cover;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.text;
        string3 = ((ToolbarNoticeItem)object).text;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.deeplink;
        object = ((ToolbarNoticeItem)object).deeplink;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.cover;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.text;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.deeplink;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public final void setDefault(boolean bl) {
        this.isDefault = bl;
    }

    public String toString() {
        String string2 = this.cover;
        String string3 = this.text;
        String string4 = this.deeplink;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ToolbarNoticeItem(cover=");
        stringBuilder.append(string2);
        stringBuilder.append(", text=");
        stringBuilder.append(string3);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

