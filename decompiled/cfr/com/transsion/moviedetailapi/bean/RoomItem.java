/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.RoomItem$a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String avatar;
    private boolean builtIn;
    private Cover cover;
    private String creatorId;
    private String description;
    private String groupId;
    private Boolean hasJoin;
    private boolean isFooter;
    private transient boolean isSelected;
    private String lastPostTime;
    private List latestPosts;
    private String level;
    private List memberAvatars;
    private String name;
    private Long newPostCount;
    private String ops;
    private Long postCount;
    private List tags;
    private Long userCount;

    static {
        RoomItem$a roomItem$a = new RoomItem$a();
        CREATOR = roomItem$a;
    }

    public RoomItem(String string2, String string3, String string4, String string5, Boolean bl, String string6, String string7, Long l8, Long l9, Long l10, List list2, String string8, String string9, List list3, List list4, Cover cover, boolean bl2, boolean bl3) {
        this.avatar = string2;
        this.creatorId = string3;
        this.description = string4;
        this.groupId = string5;
        this.hasJoin = bl;
        this.lastPostTime = string6;
        this.name = string7;
        this.newPostCount = l8;
        this.postCount = l9;
        this.userCount = l10;
        this.memberAvatars = list2;
        this.level = string8;
        this.ops = string9;
        this.tags = list3;
        this.latestPosts = list4;
        this.cover = cover;
        this.builtIn = bl2;
        this.isFooter = bl3;
    }

    public /* synthetic */ RoomItem(String string2, String string3, String string4, String string5, Boolean bl, String string6, String string7, Long l8, Long l9, Long l10, List list2, String string8, String string9, List list3, List list4, Cover cover, boolean bl2, boolean bl3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 0x10000;
        boolean bl4 = n9 != 0 ? false : bl2;
        n9 = n8 & 0x20000;
        boolean bl5 = n9 != 0 ? false : bl3;
        this(string2, string3, string4, string5, bl, string6, string7, l8, l9, l10, list2, string8, string9, list3, list4, cover, bl4, bl5);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ RoomItem copy$default(RoomItem roomItem, String string2, String string3, String string4, String string5, Boolean bl, String string6, String string7, Long l8, Long l9, Long l10, List list2, String string8, String string9, List list3, List list4, Cover object, boolean bl2, boolean bl3, int n8, Object object2) {
        void var49_54;
        void var19_20;
        RoomItem roomItem2 = roomItem;
        int bl4 = var19_20;
        int n9 = var19_20 & 1;
        String string10 = n9 != 0 ? roomItem.avatar : string2;
        int n10 = bl4 & 2;
        String string11 = n10 != 0 ? roomItem2.creatorId : string3;
        int n11 = bl4 & 4;
        String string12 = n11 != 0 ? roomItem2.description : string4;
        int n12 = bl4 & 8;
        String string13 = n12 != 0 ? roomItem2.groupId : string5;
        int n13 = bl4 & 0x10;
        Boolean bl5 = n13 != 0 ? roomItem2.hasJoin : bl;
        int n14 = bl4 & 0x20;
        String string14 = n14 != 0 ? roomItem2.lastPostTime : string6;
        int n15 = bl4 & 0x40;
        String string15 = n15 != 0 ? roomItem2.name : string7;
        int n16 = bl4 & 0x80;
        Long l11 = n16 != 0 ? roomItem2.newPostCount : l8;
        int n17 = bl4 & 0x100;
        Long l12 = n17 != 0 ? roomItem2.postCount : l9;
        int n18 = bl4 & 0x200;
        Long l13 = n18 != 0 ? roomItem2.userCount : l10;
        int n19 = bl4 & 0x400;
        List list5 = n19 != 0 ? roomItem2.memberAvatars : list2;
        int n20 = bl4 & 0x800;
        String string16 = n20 != 0 ? roomItem2.level : string8;
        int n21 = bl4 & 0x1000;
        String string17 = n21 != 0 ? roomItem2.ops : string9;
        int n22 = bl4 & 0x2000;
        Object object3 = n22 != 0 ? roomItem2.tags : list3;
        list3 = object3;
        int n23 = bl4 & 0x4000;
        object3 = n23 != 0 ? roomItem2.latestPosts : list4;
        int n24 = bl4 & 0x8000;
        list4 = object3;
        object3 = n24 != 0 ? roomItem2.cover : object;
        n24 = bl4 & 0x10000;
        object = object3;
        if (n24 != 0) {
            boolean bl6 = roomItem2.builtIn;
        } else {
            boolean bl7 = bl2;
        }
        n24 = 131072;
        bl4 = (bl4 &= n24) ? (int)roomItem2.isFooter : (int)bl3;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        bl = bl5;
        string6 = string14;
        string7 = string15;
        l8 = l11;
        l9 = l12;
        l10 = l13;
        list2 = list5;
        string8 = string16;
        string9 = string17;
        bl2 = var49_54;
        int bl8 = bl4;
        return roomItem.copy(string10, string11, string12, string13, bl5, string14, string15, l11, l12, l13, list5, string16, string17, list3, list4, (Cover)object, (boolean)var49_54, (boolean)bl4);
    }

    public static /* synthetic */ void isSelected$annotations() {
    }

    public final String component1() {
        return this.avatar;
    }

    public final Long component10() {
        return this.userCount;
    }

    public final List component11() {
        return this.memberAvatars;
    }

    public final String component12() {
        return this.level;
    }

    public final String component13() {
        return this.ops;
    }

    public final List component14() {
        return this.tags;
    }

    public final List component15() {
        return this.latestPosts;
    }

    public final Cover component16() {
        return this.cover;
    }

    public final boolean component17() {
        return this.builtIn;
    }

    public final boolean component18() {
        return this.isFooter;
    }

    public final String component2() {
        return this.creatorId;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.groupId;
    }

    public final Boolean component5() {
        return this.hasJoin;
    }

    public final String component6() {
        return this.lastPostTime;
    }

    public final String component7() {
        return this.name;
    }

    public final Long component8() {
        return this.newPostCount;
    }

    public final Long component9() {
        return this.postCount;
    }

    public final RoomItem copy(String string2, String string3, String string4, String string5, Boolean bl, String string6, String string7, Long l8, Long l9, Long l10, List list2, String string8, String string9, List list3, List list4, Cover cover, boolean bl2, boolean bl3) {
        RoomItem roomItem = new RoomItem(string2, string3, string4, string5, bl, string6, string7, l8, l9, l10, list2, string8, string9, list3, list4, cover, bl2, bl3);
        return roomItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomItem;
        if (!bl2) {
            return false;
        }
        object = (RoomItem)object;
        Object object2 = this.avatar;
        Object object3 = ((RoomItem)object).avatar;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.creatorId;
        object3 = ((RoomItem)object).creatorId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((RoomItem)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groupId;
        object3 = ((RoomItem)object).groupId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hasJoin;
        object3 = ((RoomItem)object).hasJoin;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lastPostTime;
        object3 = ((RoomItem)object).lastPostTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((RoomItem)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.newPostCount;
        object3 = ((RoomItem)object).newPostCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postCount;
        object3 = ((RoomItem)object).postCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userCount;
        object3 = ((RoomItem)object).userCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.memberAvatars;
        object3 = ((RoomItem)object).memberAvatars;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.level;
        object3 = ((RoomItem)object).level;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((RoomItem)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tags;
        object3 = ((RoomItem)object).tags;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.latestPosts;
        object3 = ((RoomItem)object).latestPosts;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((RoomItem)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.builtIn;
        boolean bl3 = ((RoomItem)object).builtIn;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.isFooter;
        boolean bl4 = ((RoomItem)object).isFooter;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getCreatorId() {
        return this.creatorId;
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

    public final String getLastPostTime() {
        return this.lastPostTime;
    }

    public final List getLatestPosts() {
        return this.latestPosts;
    }

    public final String getLevel() {
        return this.level;
    }

    public final List getMemberAvatars() {
        return this.memberAvatars;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getNewPostCount() {
        return this.newPostCount;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Long getPostCount() {
        return this.postCount;
    }

    public final List getTags() {
        return this.tags;
    }

    public final Long getUserCount() {
        return this.userCount;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.avatar;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.creatorId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        object = this.groupId;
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
        object = this.lastPostTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.name;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        object = this.memberAvatars;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.level;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.tags;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.latestPosts;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cover;
        if (object != null) {
            n10 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.builtIn);
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.isFooter);
        return n9 + n10;
    }

    public final boolean isFooter() {
        return this.isFooter;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
    }

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setCreatorId(String string2) {
        this.creatorId = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setFooter(boolean bl) {
        this.isFooter = bl;
    }

    public final void setGroupId(String string2) {
        this.groupId = string2;
    }

    public final void setHasJoin(Boolean bl) {
        this.hasJoin = bl;
    }

    public final void setLastPostTime(String string2) {
        this.lastPostTime = string2;
    }

    public final void setLatestPosts(List list2) {
        this.latestPosts = list2;
    }

    public final void setLevel(String string2) {
        this.level = string2;
    }

    public final void setMemberAvatars(List list2) {
        this.memberAvatars = list2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setNewPostCount(Long l8) {
        this.newPostCount = l8;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPostCount(Long l8) {
        this.postCount = l8;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public final void setTags(List list2) {
        this.tags = list2;
    }

    public final void setUserCount(Long l8) {
        this.userCount = l8;
    }

    public String toString() {
        Object object = this;
        Object object2 = this.avatar;
        String string2 = this.creatorId;
        String string3 = this.description;
        String string4 = this.groupId;
        Boolean bl = this.hasJoin;
        String string5 = this.lastPostTime;
        String string6 = this.name;
        Long l8 = this.newPostCount;
        Long l9 = this.postCount;
        Long l10 = this.userCount;
        List list2 = this.memberAvatars;
        String string7 = this.level;
        String string8 = this.ops;
        List list3 = this.tags;
        List list4 = this.latestPosts;
        Cover cover = this.cover;
        boolean bl2 = this.builtIn;
        boolean bl3 = this.isFooter;
        object = new StringBuilder();
        ((StringBuilder)object).append("RoomItem(avatar=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", creatorId=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", description=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", groupId=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", hasJoin=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", lastPostTime=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", name=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", newPostCount=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", postCount=");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", userCount=");
        ((StringBuilder)object).append(l10);
        ((StringBuilder)object).append(", memberAvatars=");
        ((StringBuilder)object).append(list2);
        ((StringBuilder)object).append(", level=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", ops=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", tags=");
        ((StringBuilder)object).append(list3);
        ((StringBuilder)object).append(", latestPosts=");
        object2 = list4;
        ((StringBuilder)object).append(list4);
        ((StringBuilder)object).append(", cover=");
        object2 = cover;
        ((StringBuilder)object).append(cover);
        ((StringBuilder)object).append(", builtIn=");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(", isFooter=");
        ((StringBuilder)object).append(bl3);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        long l8;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.avatar;
        parcel.writeString((String)((Object)iterator));
        iterator = this.creatorId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.description;
        parcel.writeString((String)((Object)iterator));
        iterator = this.groupId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.hasJoin;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)((Object)iterator)).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        iterator = this.lastPostTime;
        parcel.writeString((String)((Object)iterator));
        iterator = this.name;
        parcel.writeString((String)((Object)iterator));
        iterator = this.newPostCount;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)((Object)iterator);
            parcel.writeLong(l8);
        }
        iterator = this.postCount;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)((Object)iterator);
            parcel.writeLong(l8);
        }
        iterator = this.userCount;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)((Object)iterator);
            parcel.writeLong(l8);
        }
        iterator = this.memberAvatars;
        parcel.writeStringList((List<String>)((Object)iterator));
        iterator = this.level;
        parcel.writeString((String)((Object)iterator));
        iterator = this.ops;
        parcel.writeString((String)((Object)iterator));
        iterator = this.tags;
        parcel.writeStringList((List<String>)((Object)iterator));
        iterator = this.latestPosts;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Serializable serializable = (Serializable)iterator.next();
                parcel.writeSerializable(serializable);
            }
        }
        iterator = this.cover;
        parcel.writeSerializable((Serializable)((Object)iterator));
        n8 = this.builtIn ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.isFooter ? 1 : 0;
        parcel.writeInt(n8);
    }
}

