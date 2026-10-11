/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.blankj.utilcode.util.o;
import com.transsion.moviedetailapi.bean.RoomTabBadge;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class RoomTabItem
implements Serializable {
    private RoomTabBadge badge;
    private String name;
    private String tabId;
    private String type;
    private String url;

    public RoomTabItem(String string2, String string3, String string4, String string5, RoomTabBadge roomTabBadge) {
        Intrinsics.h(string2, "name");
        Intrinsics.h(string3, "tabId");
        Intrinsics.h(string4, "type");
        this.name = string2;
        this.tabId = string3;
        this.type = string4;
        this.url = string5;
        this.badge = roomTabBadge;
    }

    public static /* synthetic */ RoomTabItem copy$default(RoomTabItem roomTabItem, String string2, String object, String string3, String object2, RoomTabBadge object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = roomTabItem.name;
        }
        if ((n9 = n8 & 2) != 0) {
            object = roomTabItem.tabId;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = roomTabItem.type;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = roomTabItem.url;
        }
        String string5 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = roomTabItem.badge;
        }
        RoomTabBadge roomTabBadge = object3;
        object = roomTabItem;
        string3 = string2;
        object2 = object4;
        object3 = string4;
        object4 = roomTabBadge;
        return roomTabItem.copy(string2, (String)object2, string4, string5, roomTabBadge);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.tabId;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.url;
    }

    public final RoomTabBadge component5() {
        return this.badge;
    }

    public final RoomTabItem copy(String string2, String string3, String string4, String string5, RoomTabBadge roomTabBadge) {
        Intrinsics.h(string2, "name");
        Intrinsics.h(string3, "tabId");
        Intrinsics.h(string4, "type");
        RoomTabItem roomTabItem = new RoomTabItem(string2, string3, string4, string5, roomTabBadge);
        return roomTabItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomTabItem;
        if (!bl2) {
            return false;
        }
        object = (RoomTabItem)object;
        Object object2 = this.name;
        String string2 = ((RoomTabItem)object).name;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.tabId;
        string2 = ((RoomTabItem)object).tabId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        string2 = ((RoomTabItem)object).type;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        string2 = ((RoomTabItem)object).url;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.badge;
        object = ((RoomTabItem)object).badge;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final RoomTabBadge getBadge() {
        return this.badge;
    }

    public final String getBadgeJsonStr() {
        Object object = this.badge;
        if (object == null) {
            object = "null";
        } else {
            object = o.j(object);
            String string2 = "toJson(...)";
            Intrinsics.g(object, string2);
        }
        return object;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String string2 = this.name;
        int n8 = string2.hashCode() * 31;
        int n9 = this.tabId.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.type.hashCode();
        n8 = (n8 + n9) * 31;
        Object object = this.url;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.badge;
        if (object != null) {
            n10 = ((RoomTabBadge)object).hashCode();
        }
        return n8 + n10;
    }

    public final void setBadge(RoomTabBadge roomTabBadge) {
        this.badge = roomTabBadge;
    }

    public final void setName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.name = string2;
    }

    public final void setTabId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.tabId = string2;
    }

    public final void setType(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.type = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        String string2 = this.name;
        String string3 = this.tabId;
        String string4 = this.type;
        String string5 = this.url;
        RoomTabBadge roomTabBadge = this.badge;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomTabItem(name=");
        stringBuilder.append(string2);
        stringBuilder.append(", tabId=");
        stringBuilder.append(string3);
        stringBuilder.append(", type=");
        stringBuilder.append(string4);
        stringBuilder.append(", url=");
        stringBuilder.append(string5);
        stringBuilder.append(", badge=");
        stringBuilder.append(roomTabBadge);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

