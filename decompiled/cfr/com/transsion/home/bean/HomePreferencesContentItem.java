/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HomePreferencesContentItem {
    public static final int $stable = 8;
    private boolean isSelect;
    private final String name;
    private final String value;

    public HomePreferencesContentItem(String string2, String string3, boolean bl) {
        Intrinsics.h(string2, "name");
        Intrinsics.h(string3, "value");
        this.name = string2;
        this.value = string3;
        this.isSelect = bl;
    }

    public /* synthetic */ HomePreferencesContentItem(String string2, String string3, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        this(string2, string3, bl);
    }

    public static /* synthetic */ HomePreferencesContentItem copy$default(HomePreferencesContentItem homePreferencesContentItem, String string2, String string3, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = homePreferencesContentItem.name;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = homePreferencesContentItem.value;
        }
        if ((n8 &= 4) != 0) {
            bl = homePreferencesContentItem.isSelect;
        }
        return homePreferencesContentItem.copy(string2, string3, bl);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.value;
    }

    public final boolean component3() {
        return this.isSelect;
    }

    public final HomePreferencesContentItem copy(String string2, String string3, boolean bl) {
        Intrinsics.h(string2, "name");
        Intrinsics.h(string3, "value");
        HomePreferencesContentItem homePreferencesContentItem = new HomePreferencesContentItem(string2, string3, bl);
        return homePreferencesContentItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HomePreferencesContentItem;
        if (!bl2) {
            return false;
        }
        object = (HomePreferencesContentItem)object;
        String string2 = this.name;
        String string3 = ((HomePreferencesContentItem)object).name;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.value;
        string3 = ((HomePreferencesContentItem)object).value;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.isSelect;
        boolean bl3 = ((HomePreferencesContentItem)object).isSelect;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int n8 = this.name.hashCode() * 31;
        int n9 = this.value.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.isSelect);
        return n8 + n9;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean bl) {
        this.isSelect = bl;
    }

    public String toString() {
        String string2 = this.name;
        String string3 = this.value;
        boolean bl = this.isSelect;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePreferencesContentItem(name=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(string3);
        stringBuilder.append(", isSelect=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

