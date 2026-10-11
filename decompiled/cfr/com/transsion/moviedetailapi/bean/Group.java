/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.text.TextUtils;
import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class Group
implements Serializable {
    private String avatar;
    private String avatarAverageHueDark;
    private String avatarAverageHueLight;
    private Cover cover;
    private String desc;
    private String groupId;
    private Boolean hasJoin;
    private String level;
    private String name;
    private String newPostCount;
    private Long postCount;
    private List tags;
    private Long userCount;

    public Group(String string2, String string3, String string4, Long l8, Long l9, String string5, Boolean bl, String string6, String string7, String string8, String string9, Cover cover, List list2) {
        this.avatar = string2;
        this.groupId = string3;
        this.name = string4;
        this.userCount = l8;
        this.postCount = l9;
        this.level = string5;
        this.hasJoin = bl;
        this.desc = string6;
        this.avatarAverageHueLight = string7;
        this.avatarAverageHueDark = string8;
        this.newPostCount = string9;
        this.cover = cover;
        this.tags = list2;
    }

    public static /* synthetic */ Group copy$default(Group group, String string2, String string3, String string4, Long l8, Long l9, String string5, Boolean bl, String string6, String string7, String string8, String string9, Cover cover, List list2, int n8, Object object) {
        Group group2 = group;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = n10 != 0 ? group.avatar : string2;
        int n11 = n9 & 2;
        String string11 = n11 != 0 ? group2.groupId : string3;
        int n12 = n9 & 4;
        String string12 = n12 != 0 ? group2.name : string4;
        int n13 = n9 & 8;
        Long l10 = n13 != 0 ? group2.userCount : l8;
        int n14 = n9 & 0x10;
        Long l11 = n14 != 0 ? group2.postCount : l9;
        int n15 = n9 & 0x20;
        String string13 = n15 != 0 ? group2.level : string5;
        int n16 = n9 & 0x40;
        Boolean bl2 = n16 != 0 ? group2.hasJoin : bl;
        int n17 = n9 & 0x80;
        String string14 = n17 != 0 ? group2.desc : string6;
        int n18 = n9 & 0x100;
        String string15 = n18 != 0 ? group2.avatarAverageHueLight : string7;
        int n19 = n9 & 0x200;
        String string16 = n19 != 0 ? group2.avatarAverageHueDark : string8;
        int n20 = n9 & 0x400;
        String string17 = n20 != 0 ? group2.newPostCount : string9;
        int n21 = n9 & 0x800;
        Cover cover2 = n21 != 0 ? group2.cover : cover;
        List list3 = (n9 &= 0x1000) != 0 ? group2.tags : list2;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        l8 = l10;
        l9 = l11;
        string5 = string13;
        bl = bl2;
        string6 = string14;
        string7 = string15;
        string8 = string16;
        string9 = string17;
        cover = cover2;
        list2 = list3;
        return group.copy(string10, string11, string12, l10, l11, string13, bl2, string14, string15, string16, string17, cover2, list3);
    }

    public final String component1() {
        return this.avatar;
    }

    public final String component10() {
        return this.avatarAverageHueDark;
    }

    public final String component11() {
        return this.newPostCount;
    }

    public final Cover component12() {
        return this.cover;
    }

    public final List component13() {
        return this.tags;
    }

    public final String component2() {
        return this.groupId;
    }

    public final String component3() {
        return this.name;
    }

    public final Long component4() {
        return this.userCount;
    }

    public final Long component5() {
        return this.postCount;
    }

    public final String component6() {
        return this.level;
    }

    public final Boolean component7() {
        return this.hasJoin;
    }

    public final String component8() {
        return this.desc;
    }

    public final String component9() {
        return this.avatarAverageHueLight;
    }

    public final Group copy(String string2, String string3, String string4, Long l8, Long l9, String string5, Boolean bl, String string6, String string7, String string8, String string9, Cover cover, List list2) {
        Group group = new Group(string2, string3, string4, l8, l9, string5, bl, string6, string7, string8, string9, cover, list2);
        return group;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Group;
        if (!bl2) {
            return false;
        }
        object = (Group)object;
        Object object2 = this.avatar;
        Object object3 = ((Group)object).avatar;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groupId;
        object3 = ((Group)object).groupId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((Group)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userCount;
        object3 = ((Group)object).userCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postCount;
        object3 = ((Group)object).postCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.level;
        object3 = ((Group)object).level;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hasJoin;
        object3 = ((Group)object).hasJoin;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.desc;
        object3 = ((Group)object).desc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.avatarAverageHueLight;
        object3 = ((Group)object).avatarAverageHueLight;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.avatarAverageHueDark;
        object3 = ((Group)object).avatarAverageHueDark;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.newPostCount;
        object3 = ((Group)object).newPostCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((Group)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tags;
        object = ((Group)object).tags;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getAvatarAverageHueDark() {
        return this.avatarAverageHueDark;
    }

    public final String getAvatarAverageHueLight() {
        return this.avatarAverageHueLight;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getDesc() {
        return this.desc;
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

    public final String getNewPostCount() {
        return this.newPostCount;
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
        Object object = this.groupId;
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
        object = this.userCount;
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
        object = this.level;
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
        object = this.desc;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.avatarAverageHueLight;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.avatarAverageHueDark;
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
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.tags;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setAvatarAverageHueDark(String string2) {
        this.avatarAverageHueDark = string2;
    }

    public final void setAvatarAverageHueLight(String string2) {
        this.avatarAverageHueLight = string2;
    }

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setDesc(String string2) {
        this.desc = string2;
    }

    public final void setGroupId(String string2) {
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

    public final void setNewPostCount(String string2) {
        this.newPostCount = string2;
    }

    public final void setPostCount(Long l8) {
        this.postCount = l8;
    }

    public final void setTags(List list2) {
        this.tags = list2;
    }

    public final void setUserCount(Long l8) {
        this.userCount = l8;
    }

    public final boolean showAdultRestricted() {
        return TextUtils.equals(this.level, "LIMIT");
    }

    public String toString() {
        String string2 = this.avatar;
        String string3 = this.groupId;
        String string4 = this.name;
        Long l8 = this.userCount;
        Long l9 = this.postCount;
        String string5 = this.level;
        Boolean bl = this.hasJoin;
        String string6 = this.desc;
        String string7 = this.avatarAverageHueLight;
        String string8 = this.avatarAverageHueDark;
        String string9 = this.newPostCount;
        Cover cover = this.cover;
        List list2 = this.tags;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Group(avatar=");
        stringBuilder.append(string2);
        stringBuilder.append(", groupId=");
        stringBuilder.append(string3);
        stringBuilder.append(", name=");
        stringBuilder.append(string4);
        stringBuilder.append(", userCount=");
        stringBuilder.append(l8);
        stringBuilder.append(", postCount=");
        stringBuilder.append(l9);
        stringBuilder.append(", level=");
        stringBuilder.append(string5);
        stringBuilder.append(", hasJoin=");
        stringBuilder.append(bl);
        stringBuilder.append(", desc=");
        stringBuilder.append(string6);
        stringBuilder.append(", avatarAverageHueLight=");
        stringBuilder.append(string7);
        stringBuilder.append(", avatarAverageHueDark=");
        stringBuilder.append(string8);
        stringBuilder.append(", newPostCount=");
        stringBuilder.append(string9);
        stringBuilder.append(", cover=");
        stringBuilder.append(cover);
        stringBuilder.append(", tags=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

