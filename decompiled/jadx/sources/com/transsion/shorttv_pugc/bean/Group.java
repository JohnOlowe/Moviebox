package com.transsion.shorttv_pugc.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b:\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010<\u001a\u00020\u000bJ\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0003J°\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020\u000b2\b\u0010M\u001a\u0004\u0018\u00010NHÖ\u0003J\t\u0010O\u001a\u00020PHÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\u0019R\"\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\u0019R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u0019R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u0010\u0019R \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R&\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006R"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/Group;", "Ljava/io/Serializable;", "avatar", "", "groupId", "name", "userCount", "", "postCount", "level", "hasJoin", "", "desc", "avatarAverageHueLight", "avatarAverageHueDark", "newPostCount", "cover", "Lcom/transsion/shorttv_pugc/bean/Cover;", "tags", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/Cover;Ljava/util/List;)V", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "getGroupId", "setGroupId", "getName", "setName", "getUserCount", "()Ljava/lang/Long;", "setUserCount", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getPostCount", "setPostCount", "getLevel", "setLevel", "getHasJoin", "()Ljava/lang/Boolean;", "setHasJoin", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getDesc", "setDesc", "getAvatarAverageHueLight", "setAvatarAverageHueLight", "getAvatarAverageHueDark", "setAvatarAverageHueDark", "getNewPostCount", "setNewPostCount", "getCover", "()Lcom/transsion/shorttv_pugc/bean/Cover;", "setCover", "(Lcom/transsion/shorttv_pugc/bean/Cover;)V", "getTags", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "showAdultRestricted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/Cover;Ljava/util/List;)Lcom/transsion/shorttv_pugc/bean/Group;", "equals", "other", "", "hashCode", "", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Group implements Serializable {
    @SerializedName("avatar")
    private String avatar;
    @SerializedName("avatarAverageHueDark")
    private String avatarAverageHueDark;
    @SerializedName("avatarAverageHueLight")
    private String avatarAverageHueLight;
    @SerializedName("cover")
    private Cover cover;
    @SerializedName("description")
    private String desc;
    @SerializedName("groupId")
    private String groupId;
    @SerializedName("hasJoin")
    private Boolean hasJoin;
    @SerializedName("level")
    private String level;
    @SerializedName("name")
    private String name;
    @SerializedName("newPostCount")
    private String newPostCount;
    @SerializedName("postCount")
    private Long postCount;
    @SerializedName("tags")
    private List<String> tags;
    @SerializedName("userCount")
    private Long userCount;

    public Group(String str, String str2, String str3, Long l11, Long l12, String str4, Boolean bool, String str5, String str6, String str7, String str8, Cover cover2, List<String> list) {
        this.avatar = str;
        this.groupId = str2;
        this.name = str3;
        this.userCount = l11;
        this.postCount = l12;
        this.level = str4;
        this.hasJoin = bool;
        this.desc = str5;
        this.avatarAverageHueLight = str6;
        this.avatarAverageHueDark = str7;
        this.newPostCount = str8;
        this.cover = cover2;
        this.tags = list;
    }

    public static /* synthetic */ Group copy$default(Group group, String str, String str2, String str3, Long l11, Long l12, String str4, Boolean bool, String str5, String str6, String str7, String str8, Cover cover2, List list, int i11, Object obj) {
        String str9;
        String str10;
        String str11;
        Long l13;
        Long l14;
        String str12;
        Boolean bool2;
        String str13;
        String str14;
        String str15;
        String str16;
        Cover cover3;
        List list2;
        Group group2 = group;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = group2.avatar;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            str10 = group2.groupId;
        } else {
            str10 = str2;
        }
        if ((i12 & 4) != 0) {
            str11 = group2.name;
        } else {
            str11 = str3;
        }
        if ((i12 & 8) != 0) {
            l13 = group2.userCount;
        } else {
            l13 = l11;
        }
        if ((i12 & 16) != 0) {
            l14 = group2.postCount;
        } else {
            l14 = l12;
        }
        if ((i12 & 32) != 0) {
            str12 = group2.level;
        } else {
            str12 = str4;
        }
        if ((i12 & 64) != 0) {
            bool2 = group2.hasJoin;
        } else {
            bool2 = bool;
        }
        if ((i12 & 128) != 0) {
            str13 = group2.desc;
        } else {
            str13 = str5;
        }
        if ((i12 & 256) != 0) {
            str14 = group2.avatarAverageHueLight;
        } else {
            str14 = str6;
        }
        if ((i12 & 512) != 0) {
            str15 = group2.avatarAverageHueDark;
        } else {
            str15 = str7;
        }
        if ((i12 & 1024) != 0) {
            str16 = group2.newPostCount;
        } else {
            str16 = str8;
        }
        if ((i12 & 2048) != 0) {
            cover3 = group2.cover;
        } else {
            cover3 = cover2;
        }
        if ((i12 & 4096) != 0) {
            list2 = group2.tags;
        } else {
            list2 = list;
        }
        return group.copy(str9, str10, str11, l13, l14, str12, bool2, str13, str14, str15, str16, cover3, list2);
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

    public final List<String> component13() {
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

    public final Group copy(String str, String str2, String str3, Long l11, Long l12, String str4, Boolean bool, String str5, String str6, String str7, String str8, Cover cover2, List<String> list) {
        return new Group(str, str2, str3, l11, l12, str4, bool, str5, str6, str7, str8, cover2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Group)) {
            return false;
        }
        Group group = (Group) obj;
        if (Intrinsics.c(this.avatar, group.avatar) && Intrinsics.c(this.groupId, group.groupId) && Intrinsics.c(this.name, group.name) && Intrinsics.c(this.userCount, group.userCount) && Intrinsics.c(this.postCount, group.postCount) && Intrinsics.c(this.level, group.level) && Intrinsics.c(this.hasJoin, group.hasJoin) && Intrinsics.c(this.desc, group.desc) && Intrinsics.c(this.avatarAverageHueLight, group.avatarAverageHueLight) && Intrinsics.c(this.avatarAverageHueDark, group.avatarAverageHueDark) && Intrinsics.c(this.newPostCount, group.newPostCount) && Intrinsics.c(this.cover, group.cover) && Intrinsics.c(this.tags, group.tags)) {
            return true;
        }
        return false;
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

    public final List<String> getTags() {
        return this.tags;
    }

    public final Long getUserCount() {
        return this.userCount;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        String str = this.avatar;
        int i23 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i24 = i11 * 31;
        String str2 = this.groupId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i25 = (i24 + i12) * 31;
        String str3 = this.name;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i26 = (i25 + i13) * 31;
        Long l11 = this.userCount;
        if (l11 == null) {
            i14 = 0;
        } else {
            i14 = l11.hashCode();
        }
        int i27 = (i26 + i14) * 31;
        Long l12 = this.postCount;
        if (l12 == null) {
            i15 = 0;
        } else {
            i15 = l12.hashCode();
        }
        int i28 = (i27 + i15) * 31;
        String str4 = this.level;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i29 = (i28 + i16) * 31;
        Boolean bool = this.hasJoin;
        if (bool == null) {
            i17 = 0;
        } else {
            i17 = bool.hashCode();
        }
        int i30 = (i29 + i17) * 31;
        String str5 = this.desc;
        if (str5 == null) {
            i18 = 0;
        } else {
            i18 = str5.hashCode();
        }
        int i31 = (i30 + i18) * 31;
        String str6 = this.avatarAverageHueLight;
        if (str6 == null) {
            i19 = 0;
        } else {
            i19 = str6.hashCode();
        }
        int i32 = (i31 + i19) * 31;
        String str7 = this.avatarAverageHueDark;
        if (str7 == null) {
            i20 = 0;
        } else {
            i20 = str7.hashCode();
        }
        int i33 = (i32 + i20) * 31;
        String str8 = this.newPostCount;
        if (str8 == null) {
            i21 = 0;
        } else {
            i21 = str8.hashCode();
        }
        int i34 = (i33 + i21) * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i22 = 0;
        } else {
            i22 = cover2.hashCode();
        }
        int i35 = (i34 + i22) * 31;
        List<String> list = this.tags;
        if (list != null) {
            i23 = list.hashCode();
        }
        return i35 + i23;
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setAvatarAverageHueDark(String str) {
        this.avatarAverageHueDark = str;
    }

    public final void setAvatarAverageHueLight(String str) {
        this.avatarAverageHueLight = str;
    }

    public final void setCover(Cover cover2) {
        this.cover = cover2;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHasJoin(Boolean bool) {
        this.hasJoin = bool;
    }

    public final void setLevel(String str) {
        this.level = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNewPostCount(String str) {
        this.newPostCount = str;
    }

    public final void setPostCount(Long l11) {
        this.postCount = l11;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setUserCount(Long l11) {
        this.userCount = l11;
    }

    public final boolean showAdultRestricted() {
        return TextUtils.equals(this.level, "LIMIT");
    }

    public String toString() {
        String str = this.avatar;
        String str2 = this.groupId;
        String str3 = this.name;
        Long l11 = this.userCount;
        Long l12 = this.postCount;
        String str4 = this.level;
        Boolean bool = this.hasJoin;
        String str5 = this.desc;
        String str6 = this.avatarAverageHueLight;
        String str7 = this.avatarAverageHueDark;
        String str8 = this.newPostCount;
        Cover cover2 = this.cover;
        List<String> list = this.tags;
        return "Group(avatar=" + str + ", groupId=" + str2 + ", name=" + str3 + ", userCount=" + l11 + ", postCount=" + l12 + ", level=" + str4 + ", hasJoin=" + bool + ", desc=" + str5 + ", avatarAverageHueLight=" + str6 + ", avatarAverageHueDark=" + str7 + ", newPostCount=" + str8 + ", cover=" + cover2 + ", tags=" + list + ")";
    }
}
