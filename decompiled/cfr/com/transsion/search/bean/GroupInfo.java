/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.bean.GroupInfo$a;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class GroupInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Cover cover;
    private String groupId;
    private String name;
    private String ops;
    private List tags;
    private Long userCount;

    static {
        GroupInfo$a groupInfo$a = new GroupInfo$a();
        CREATOR = groupInfo$a;
    }

    public GroupInfo(String string2, String string3, Cover cover, Long l8, String string4, List list2) {
        Intrinsics.h(string2, "groupId");
        Intrinsics.h(string3, "name");
        Intrinsics.h(cover, "cover");
        Intrinsics.h(string4, "ops");
        this.groupId = string2;
        this.name = string3;
        this.cover = cover;
        this.userCount = l8;
        this.ops = string4;
        this.tags = list2;
    }

    public static /* synthetic */ GroupInfo copy$default(GroupInfo groupInfo, String string2, String object, Cover object2, Long object3, String object4, List object5, int n8, Object object6) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = groupInfo.groupId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = groupInfo.name;
        }
        object6 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = groupInfo.cover;
        }
        Cover cover = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = groupInfo.userCount;
        }
        Long l8 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object4 = groupInfo.ops;
        }
        String string3 = object4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object5 = groupInfo.tags;
        }
        List list2 = object5;
        object = groupInfo;
        object2 = string2;
        object3 = object6;
        object4 = cover;
        object5 = l8;
        object6 = list2;
        return groupInfo.copy(string2, (String)object3, cover, l8, string3, list2);
    }

    public final String component1() {
        return this.groupId;
    }

    public final String component2() {
        return this.name;
    }

    public final Cover component3() {
        return this.cover;
    }

    public final Long component4() {
        return this.userCount;
    }

    public final String component5() {
        return this.ops;
    }

    public final List component6() {
        return this.tags;
    }

    public final GroupInfo copy(String string2, String string3, Cover cover, Long l8, String string4, List list2) {
        Intrinsics.h(string2, "groupId");
        Intrinsics.h(string3, "name");
        Intrinsics.h(cover, "cover");
        Intrinsics.h(string4, "ops");
        GroupInfo groupInfo = new GroupInfo(string2, string3, cover, l8, string4, list2);
        return groupInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GroupInfo;
        if (!bl2) {
            return false;
        }
        object = (GroupInfo)object;
        Object object2 = this.groupId;
        Object object3 = ((GroupInfo)object).groupId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((GroupInfo)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((GroupInfo)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userCount;
        object3 = ((GroupInfo)object).userCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((GroupInfo)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tags;
        object = ((GroupInfo)object).tags;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOps() {
        return this.ops;
    }

    public final List getTags() {
        return this.tags;
    }

    public final Long getUserCount() {
        return this.userCount;
    }

    public int hashCode() {
        String string2 = this.groupId;
        int n8 = string2.hashCode() * 31;
        int n9 = this.name.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.cover.hashCode();
        n8 = (n8 + n9) * 31;
        Object object = this.userCount;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.ops.hashCode();
        n8 = (n8 + n9) * 31;
        object = this.tags;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n8 + n10;
    }

    public final void setCover(Cover cover) {
        Intrinsics.h(cover, "<set-?>");
        this.cover = cover;
    }

    public final void setGroupId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.groupId = string2;
    }

    public final void setName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.name = string2;
    }

    public final void setOps(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.ops = string2;
    }

    public final void setTags(List list2) {
        this.tags = list2;
    }

    public final void setUserCount(Long l8) {
        this.userCount = l8;
    }

    public String toString() {
        String string2 = this.groupId;
        String string3 = this.name;
        Cover cover = this.cover;
        Long l8 = this.userCount;
        String string4 = this.ops;
        List list2 = this.tags;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GroupInfo(groupId=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", cover=");
        stringBuilder.append(cover);
        stringBuilder.append(", userCount=");
        stringBuilder.append(l8);
        stringBuilder.append(", ops=");
        stringBuilder.append(string4);
        stringBuilder.append(", tags=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.groupId;
        parcel.writeString((String)object);
        object = this.name;
        parcel.writeString((String)object);
        object = this.cover;
        parcel.writeSerializable((Serializable)object);
        object = this.userCount;
        if (object == null) {
            object = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.ops;
        parcel.writeString((String)object);
        object = this.tags;
        parcel.writeStringList((List<String>)object);
    }
}

