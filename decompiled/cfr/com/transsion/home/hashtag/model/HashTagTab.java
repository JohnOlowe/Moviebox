/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.hashtag.model;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagTab {
    public static final int $stable;
    private final String id;
    private final String name;
    private final boolean selected;

    public HashTagTab(String string2, String string3, boolean bl) {
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "name");
        this.id = string2;
        this.name = string3;
        this.selected = bl;
    }

    public /* synthetic */ HashTagTab(String string2, String string3, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        this(string2, string3, bl);
    }

    public static /* synthetic */ HashTagTab copy$default(HashTagTab hashTagTab, String string2, String string3, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = hashTagTab.id;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = hashTagTab.name;
        }
        if ((n8 &= 4) != 0) {
            bl = hashTagTab.selected;
        }
        return hashTagTab.copy(string2, string3, bl);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final boolean component3() {
        return this.selected;
    }

    public final HashTagTab copy(String string2, String string3, boolean bl) {
        Intrinsics.h(string2, "id");
        Intrinsics.h(string3, "name");
        HashTagTab hashTagTab = new HashTagTab(string2, string3, bl);
        return hashTagTab;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HashTagTab;
        if (!bl2) {
            return false;
        }
        object = (HashTagTab)object;
        String string2 = this.id;
        String string3 = ((HashTagTab)object).id;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        string3 = ((HashTagTab)object).name;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.selected;
        boolean bl3 = ((HashTagTab)object).selected;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        int n8 = this.id.hashCode() * 31;
        int n9 = this.name.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.selected);
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        boolean bl = this.selected;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HashTagTab(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", selected=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

