/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import com.transsion.moviedetailapi.bean.Pager;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomEntranceResponse {
    public static final int $stable = 8;
    private List groups;
    private Pager pager;
    private List posts;
    private String title;

    public RoomEntranceResponse() {
        this(null, null, null, null, 15, null);
    }

    public RoomEntranceResponse(List list2, String string2, List list3, Pager pager) {
        this.groups = list2;
        this.title = string2;
        this.posts = list3;
        this.pager = pager;
    }

    public /* synthetic */ RoomEntranceResponse(List list2, String string2, List list3, Pager pager, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            list3 = null;
        }
        if ((n8 &= 8) != 0) {
            pager = null;
        }
        this(list2, string2, list3, pager);
    }

    public static /* synthetic */ RoomEntranceResponse copy$default(RoomEntranceResponse roomEntranceResponse, List list2, String string2, List list3, Pager pager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = roomEntranceResponse.groups;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = roomEntranceResponse.title;
        }
        if ((n9 = n8 & 4) != 0) {
            list3 = roomEntranceResponse.posts;
        }
        if ((n8 &= 8) != 0) {
            pager = roomEntranceResponse.pager;
        }
        return roomEntranceResponse.copy(list2, string2, list3, pager);
    }

    public final List component1() {
        return this.groups;
    }

    public final String component2() {
        return this.title;
    }

    public final List component3() {
        return this.posts;
    }

    public final Pager component4() {
        return this.pager;
    }

    public final RoomEntranceResponse copy(List list2, String string2, List list3, Pager pager) {
        RoomEntranceResponse roomEntranceResponse = new RoomEntranceResponse(list2, string2, list3, pager);
        return roomEntranceResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomEntranceResponse;
        if (!bl2) {
            return false;
        }
        object = (RoomEntranceResponse)object;
        Object object2 = this.groups;
        Object object3 = ((RoomEntranceResponse)object).groups;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((RoomEntranceResponse)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.posts;
        object3 = ((RoomEntranceResponse)object).posts;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object = ((RoomEntranceResponse)object).pager;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getGroups() {
        return this.groups;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final List getPosts() {
        return this.posts;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.groups;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Object object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.posts;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pager;
        if (object != null) {
            n10 = ((Pager)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setGroups(List list2) {
        this.groups = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setPosts(List list2) {
        this.posts = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        List list2 = this.groups;
        String string2 = this.title;
        List list3 = this.posts;
        Pager pager = this.pager;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomEntranceResponse(groups=");
        stringBuilder.append(list2);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(", posts=");
        stringBuilder.append(list3);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

