package com.transsion.baselib.db.room;

import androidx.annotation.Keep;
import androidx.collection.s;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b3\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b%\u0010\u001f\"\u0004\b&\u0010!R\u001e\u0010\f\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006A"}, d2 = {"Lcom/transsion/baselib/db/room/RoomItemBean;", "Ljava/io/Serializable;", "groupId", "", "name", "avatar", "hasJoin", "", "newPostCount", "", "description", "postCount", "userCount", "level", "updateTimeStamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;J)V", "getGroupId", "()Ljava/lang/String;", "setGroupId", "(Ljava/lang/String;)V", "getName", "setName", "getAvatar", "setAvatar", "getHasJoin", "()Ljava/lang/Boolean;", "setHasJoin", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getNewPostCount", "()Ljava/lang/Long;", "setNewPostCount", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getDescription", "setDescription", "getPostCount", "setPostCount", "getUserCount", "setUserCount", "getLevel", "setLevel", "getUpdateTimeStamp", "()J", "setUpdateTimeStamp", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;J)Lcom/transsion/baselib/db/room/RoomItemBean;", "equals", "other", "", "hashCode", "", "toString", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RoomItemBean implements Serializable {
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

    public RoomItemBean(String str, String str2, String str3, Boolean bool, Long l11, String str4, Long l12, Long l13, String str5, long j11) {
        Intrinsics.h(str, "groupId");
        this.groupId = str;
        this.name = str2;
        this.avatar = str3;
        this.hasJoin = bool;
        this.newPostCount = l11;
        this.description = str4;
        this.postCount = l12;
        this.userCount = l13;
        this.level = str5;
        this.updateTimeStamp = j11;
    }

    public static /* synthetic */ RoomItemBean copy$default(RoomItemBean roomItemBean, String str, String str2, String str3, Boolean bool, Long l11, String str4, Long l12, Long l13, String str5, long j11, int i11, Object obj) {
        String str6;
        String str7;
        String str8;
        Boolean bool2;
        Long l14;
        String str9;
        Long l15;
        Long l16;
        String str10;
        long j12;
        RoomItemBean roomItemBean2 = roomItemBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str6 = roomItemBean2.groupId;
        } else {
            str6 = str;
        }
        if ((i12 & 2) != 0) {
            str7 = roomItemBean2.name;
        } else {
            str7 = str2;
        }
        if ((i12 & 4) != 0) {
            str8 = roomItemBean2.avatar;
        } else {
            str8 = str3;
        }
        if ((i12 & 8) != 0) {
            bool2 = roomItemBean2.hasJoin;
        } else {
            bool2 = bool;
        }
        if ((i12 & 16) != 0) {
            l14 = roomItemBean2.newPostCount;
        } else {
            l14 = l11;
        }
        if ((i12 & 32) != 0) {
            str9 = roomItemBean2.description;
        } else {
            str9 = str4;
        }
        if ((i12 & 64) != 0) {
            l15 = roomItemBean2.postCount;
        } else {
            l15 = l12;
        }
        if ((i12 & 128) != 0) {
            l16 = roomItemBean2.userCount;
        } else {
            l16 = l13;
        }
        if ((i12 & 256) != 0) {
            str10 = roomItemBean2.level;
        } else {
            str10 = str5;
        }
        if ((i12 & 512) != 0) {
            j12 = roomItemBean2.updateTimeStamp;
        } else {
            j12 = j11;
        }
        return roomItemBean.copy(str6, str7, str8, bool2, l14, str9, l15, l16, str10, j12);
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

    public final RoomItemBean copy(String str, String str2, String str3, Boolean bool, Long l11, String str4, Long l12, Long l13, String str5, long j11) {
        Intrinsics.h(str, "groupId");
        return new RoomItemBean(str, str2, str3, bool, l11, str4, l12, l13, str5, j11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomItemBean)) {
            return false;
        }
        RoomItemBean roomItemBean = (RoomItemBean) obj;
        if (Intrinsics.c(this.groupId, roomItemBean.groupId) && Intrinsics.c(this.name, roomItemBean.name) && Intrinsics.c(this.avatar, roomItemBean.avatar) && Intrinsics.c(this.hasJoin, roomItemBean.hasJoin) && Intrinsics.c(this.newPostCount, roomItemBean.newPostCount) && Intrinsics.c(this.description, roomItemBean.description) && Intrinsics.c(this.postCount, roomItemBean.postCount) && Intrinsics.c(this.userCount, roomItemBean.userCount) && Intrinsics.c(this.level, roomItemBean.level) && this.updateTimeStamp == roomItemBean.updateTimeStamp) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int hashCode = this.groupId.hashCode() * 31;
        String str = this.name;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = (hashCode + i11) * 31;
        String str2 = this.avatar;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        Boolean bool = this.hasJoin;
        if (bool == null) {
            i13 = 0;
        } else {
            i13 = bool.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        Long l11 = this.newPostCount;
        if (l11 == null) {
            i14 = 0;
        } else {
            i14 = l11.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str3 = this.description;
        if (str3 == null) {
            i15 = 0;
        } else {
            i15 = str3.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        Long l12 = this.postCount;
        if (l12 == null) {
            i16 = 0;
        } else {
            i16 = l12.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        Long l13 = this.userCount;
        if (l13 == null) {
            i17 = 0;
        } else {
            i17 = l13.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        String str4 = this.level;
        if (str4 != null) {
            i18 = str4.hashCode();
        }
        return ((i25 + i18) * 31) + s.a(this.updateTimeStamp);
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setGroupId(String str) {
        Intrinsics.h(str, "<set-?>");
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

    public final void setNewPostCount(Long l11) {
        this.newPostCount = l11;
    }

    public final void setPostCount(Long l11) {
        this.postCount = l11;
    }

    public final void setUpdateTimeStamp(long j11) {
        this.updateTimeStamp = j11;
    }

    public final void setUserCount(Long l11) {
        this.userCount = l11;
    }

    public String toString() {
        String str = this.groupId;
        String str2 = this.name;
        String str3 = this.avatar;
        Boolean bool = this.hasJoin;
        Long l11 = this.newPostCount;
        String str4 = this.description;
        Long l12 = this.postCount;
        Long l13 = this.userCount;
        String str5 = this.level;
        long j11 = this.updateTimeStamp;
        return "RoomItemBean(groupId=" + str + ", name=" + str2 + ", avatar=" + str3 + ", hasJoin=" + bool + ", newPostCount=" + l11 + ", description=" + str4 + ", postCount=" + l12 + ", userCount=" + l13 + ", level=" + str5 + ", updateTimeStamp=" + j11 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RoomItemBean(String str, String str2, String str3, Boolean bool, Long l11, String str4, Long l12, Long l13, String str5, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, bool, l11, str4, l12, l13, str5, (i11 & 512) != 0 ? System.currentTimeMillis() : j11);
    }
}
