/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomTabBean
implements Serializable {
    private String defTabId;
    private List items;
    private String version;

    public RoomTabBean(List list2, String string2, String string3) {
        Intrinsics.h(string2, "defTabId");
        this.items = list2;
        this.defTabId = string2;
        this.version = string3;
    }

    public /* synthetic */ RoomTabBean(List list2, String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            string2 = "";
        }
        this(list2, string2, string3);
    }

    public static /* synthetic */ RoomTabBean copy$default(RoomTabBean roomTabBean, List list2, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = roomTabBean.items;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = roomTabBean.defTabId;
        }
        if ((n8 &= 4) != 0) {
            string3 = roomTabBean.version;
        }
        return roomTabBean.copy(list2, string2, string3);
    }

    public final List component1() {
        return this.items;
    }

    public final String component2() {
        return this.defTabId;
    }

    public final String component3() {
        return this.version;
    }

    public final RoomTabBean copy(List list2, String string2, String string3) {
        Intrinsics.h(string2, "defTabId");
        RoomTabBean roomTabBean = new RoomTabBean(list2, string2, string3);
        return roomTabBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomTabBean;
        if (!bl2) {
            return false;
        }
        object = (RoomTabBean)object;
        Object object2 = this.items;
        Object object3 = ((RoomTabBean)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.defTabId;
        object3 = ((RoomTabBean)object).defTabId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object = ((RoomTabBean)object).version;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDefTabId() {
        return this.defTabId;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int n8;
        List list2 = this.items;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        int n10 = this.defTabId.hashCode();
        n8 = (n8 + n10) * 31;
        String string2 = this.version;
        if (string2 != null) {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public final void setDefTabId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.defTabId = string2;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        List list2 = this.items;
        String string2 = this.defTabId;
        String string3 = this.version;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomTabBean(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", defTabId=");
        stringBuilder.append(string2);
        stringBuilder.append(", version=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

