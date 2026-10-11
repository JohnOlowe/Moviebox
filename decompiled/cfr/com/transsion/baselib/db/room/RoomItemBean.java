/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.room;

import androidx.collection.s;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomItemBean
implements Serializable {
    private String avatar;
    private String description;
    private String groupId;
    private Boolean hasJoin;
    private String level;
    private String name;
    private Long newPostCount;
    private Long postCount;
    private long updateTimeStamp;
    private Long userCount;

    public RoomItemBean(String string2, String string3, String string4, Boolean bl, Long l8, String string5, Long l9, Long l10, String string6, long l11) {
        Intrinsics.h(string2, "groupId");
        this.groupId = string2;
        this.name = string3;
        this.avatar = string4;
        this.hasJoin = bl;
        this.newPostCount = l8;
        this.description = string5;
        this.postCount = l9;
        this.userCount = l10;
        this.level = string6;
        this.updateTimeStamp = l11;
    }

    public /* synthetic */ RoomItemBean(String string2, String string3, String string4, Boolean bl, Long l8, String string5, Long l9, Long l10, String string6, long l11, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        long l12;
        int n9 = n8;
        n9 = n8 & 0x200;
        long l13 = n9 != 0 ? (l12 = System.currentTimeMillis()) : l11;
        this(string2, string3, string4, bl, l8, string5, l9, l10, string6, l13);
    }

    public static /* synthetic */ RoomItemBean copy$default(RoomItemBean roomItemBean, String string2, String string3, String string4, Boolean bl, Long l8, String string5, Long l9, Long l10, String string6, long l11, int n8, Object object) {
        RoomItemBean roomItemBean2 = roomItemBean;
        int n9 = n8;
        int n10 = n8 & 1;
        String string7 = n10 != 0 ? roomItemBean.groupId : string2;
        int n11 = n9 & 2;
        String string8 = n11 != 0 ? roomItemBean2.name : string3;
        int n12 = n9 & 4;
        String string9 = n12 != 0 ? roomItemBean2.avatar : string4;
        int n13 = n9 & 8;
        Boolean bl2 = n13 != 0 ? roomItemBean2.hasJoin : bl;
        int n14 = n9 & 0x10;
        Long l12 = n14 != 0 ? roomItemBean2.newPostCount : l8;
        int n15 = n9 & 0x20;
        String string10 = n15 != 0 ? roomItemBean2.description : string5;
        int n16 = n9 & 0x40;
        Long l13 = n16 != 0 ? roomItemBean2.postCount : l9;
        int n17 = n9 & 0x80;
        Long l14 = n17 != 0 ? roomItemBean2.userCount : l10;
        int n18 = n9 & 0x100;
        String string11 = n18 != 0 ? roomItemBean2.level : string6;
        long l15 = (n9 &= 0x200) != 0 ? roomItemBean2.updateTimeStamp : l11;
        string2 = string7;
        string3 = string8;
        string4 = string9;
        bl = bl2;
        l8 = l12;
        string5 = string10;
        l9 = l13;
        l10 = l14;
        string6 = string11;
        l11 = l15;
        return roomItemBean.copy(string7, string8, string9, bl2, l12, string10, l13, l14, string11, l15);
    }

    public final String component1() {
        return this.groupId;
    }

    public final long component10() {
        return this.updateTimeStamp;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.avatar;
    }

    public final Boolean component4() {
        return this.hasJoin;
    }

    public final Long component5() {
        return this.newPostCount;
    }

    public final String component6() {
        return this.description;
    }

    public final Long component7() {
        return this.postCount;
    }

    public final Long component8() {
        return this.userCount;
    }

    public final String component9() {
        return this.level;
    }

    public final RoomItemBean copy(String string2, String string3, String string4, Boolean bl, Long l8, String string5, Long l9, Long l10, String string6, long l11) {
        Intrinsics.h(string2, "groupId");
        RoomItemBean roomItemBean = new RoomItemBean(string2, string3, string4, bl, l8, string5, l9, l10, string6, l11);
        return roomItemBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomItemBean;
        if (!bl2) {
            return false;
        }
        object = (RoomItemBean)object;
        Object object2 = this.groupId;
        Object object3 = ((RoomItemBean)object).groupId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((RoomItemBean)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.avatar;
        object3 = ((RoomItemBean)object).avatar;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hasJoin;
        object3 = ((RoomItemBean)object).hasJoin;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.newPostCount;
        object3 = ((RoomItemBean)object).newPostCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((RoomItemBean)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postCount;
        object3 = ((RoomItemBean)object).postCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userCount;
        object3 = ((RoomItemBean)object).userCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.level;
        object3 = ((RoomItemBean)object).level;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        long l8 = this.updateTimeStamp;
        long l9 = ((RoomItemBean)object).updateTimeStamp;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final Boolean getHasJoin() {
        return this.hasJoin;
    }

    public final String getLevel() {
        return this.level;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getNewPostCount() {
        return this.newPostCount;
    }

    public final Long getPostCount() {
        return this.postCount;
    }

    public final long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public final Long getUserCount() {
        return this.userCount;
    }

    public int hashCode() {
        int n8;
        String string2 = this.groupId;
        int n9 = string2.hashCode() * 31;
        Object object = this.name;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.avatar;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.hasJoin;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.newPostCount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.description;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.postCount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.userCount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.level;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = s.a(this.updateTimeStamp);
        return n9 + n8;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setGroupId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.groupId = string2;
    }

    public final void setHasJoin(Boolean bl) {
        this.hasJoin = bl;
    }

    public final void setLevel(String string2) {
        this.level = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setNewPostCount(Long l8) {
        this.newPostCount = l8;
    }

    public final void setPostCount(Long l8) {
        this.postCount = l8;
    }

    public final void setUpdateTimeStamp(long l8) {
        this.updateTimeStamp = l8;
    }

    public final void setUserCount(Long l8) {
        this.userCount = l8;
    }

    public String toString() {
        String string2 = this.groupId;
        String string3 = this.name;
        String string4 = this.avatar;
        Boolean bl = this.hasJoin;
        Long l8 = this.newPostCount;
        String string5 = this.description;
        Long l9 = this.postCount;
        Long l10 = this.userCount;
        String string6 = this.level;
        long l11 = this.updateTimeStamp;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomItemBean(groupId=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string4);
        stringBuilder.append(", hasJoin=");
        stringBuilder.append(bl);
        stringBuilder.append(", newPostCount=");
        stringBuilder.append(l8);
        stringBuilder.append(", description=");
        stringBuilder.append(string5);
        stringBuilder.append(", postCount=");
        stringBuilder.append(l9);
        stringBuilder.append(", userCount=");
        stringBuilder.append(l10);
        stringBuilder.append(", level=");
        stringBuilder.append(string6);
        stringBuilder.append(", updateTimeStamp=");
        stringBuilder.append(l11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

