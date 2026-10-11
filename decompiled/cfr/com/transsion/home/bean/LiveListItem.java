/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.LiveListItem$a;
import com.transsion.home.bean.TeamInfo;
import com.transsion.moviedetailapi.bean.Image;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LiveListItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String content;
    private String deepLink;
    private Image image;
    private String matchId;
    private String ops;
    private Long startTime;
    private String status;
    private TeamInfo team1;
    private TeamInfo team2;

    static {
        LiveListItem$a liveListItem$a = new LiveListItem$a();
        CREATOR = liveListItem$a;
        $stable = 8;
    }

    public LiveListItem() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public LiveListItem(String string2, Image image, Long l8, String string3, String string4, String string5, TeamInfo teamInfo, TeamInfo teamInfo2, String string6) {
        this.matchId = string2;
        this.image = image;
        this.startTime = l8;
        this.content = string3;
        this.status = string4;
        this.deepLink = string5;
        this.team1 = teamInfo;
        this.team2 = teamInfo2;
        this.ops = string6;
    }

    public /* synthetic */ LiveListItem(String object, Image object2, Long serializable, String object3, String string2, String string3, TeamInfo object4, TeamInfo teamInfo, String object5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        TeamInfo teamInfo2;
        TeamInfo teamInfo3;
        String string4;
        String string5;
        String string6;
        Long l8;
        Image image;
        String string7;
        int n9 = n8;
        int n10 = n8 & 1;
        String string8 = null;
        if (n10 != 0) {
            n10 = 0;
            string7 = null;
        } else {
            string7 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            image = null;
        } else {
            image = object2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            long l9 = 0L;
            l8 = l9;
        } else {
            l8 = serializable;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string6 = null;
        } else {
            string6 = object3;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            string5 = null;
        } else {
            string5 = string2;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            teamInfo3 = null;
        } else {
            teamInfo3 = object4;
        }
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            teamInfo2 = null;
        } else {
            teamInfo2 = teamInfo;
        }
        if ((n9 &= 0x100) == 0) {
            string8 = object5;
        }
        object = this;
        object2 = string7;
        serializable = image;
        object3 = l8;
        string2 = string6;
        string3 = string5;
        object4 = string4;
        teamInfo = teamInfo3;
        object5 = teamInfo2;
        this(string7, image, l8, string6, string5, string4, teamInfo3, teamInfo2, string8);
    }

    public static /* synthetic */ LiveListItem copy$default(LiveListItem liveListItem, String string2, Image image, Long l8, String string3, String string4, String string5, TeamInfo teamInfo, TeamInfo teamInfo2, String string6, int n8, Object object) {
        LiveListItem liveListItem2 = liveListItem;
        int n9 = n8;
        int n10 = n8 & 1;
        String string7 = n10 != 0 ? liveListItem.matchId : string2;
        int n11 = n9 & 2;
        Image image2 = n11 != 0 ? liveListItem2.image : image;
        int n12 = n9 & 4;
        Long l9 = n12 != 0 ? liveListItem2.startTime : l8;
        int n13 = n9 & 8;
        String string8 = n13 != 0 ? liveListItem2.content : string3;
        int n14 = n9 & 0x10;
        String string9 = n14 != 0 ? liveListItem2.status : string4;
        int n15 = n9 & 0x20;
        String string10 = n15 != 0 ? liveListItem2.deepLink : string5;
        int n16 = n9 & 0x40;
        TeamInfo teamInfo3 = n16 != 0 ? liveListItem2.team1 : teamInfo;
        int n17 = n9 & 0x80;
        TeamInfo teamInfo4 = n17 != 0 ? liveListItem2.team2 : teamInfo2;
        String string11 = (n9 &= 0x100) != 0 ? liveListItem2.ops : string6;
        string2 = string7;
        image = image2;
        l8 = l9;
        string3 = string8;
        string4 = string9;
        string5 = string10;
        teamInfo = teamInfo3;
        teamInfo2 = teamInfo4;
        string6 = string11;
        return liveListItem.copy(string7, image2, l9, string8, string9, string10, teamInfo3, teamInfo4, string11);
    }

    public final String component1() {
        return this.matchId;
    }

    public final Image component2() {
        return this.image;
    }

    public final Long component3() {
        return this.startTime;
    }

    public final String component4() {
        return this.content;
    }

    public final String component5() {
        return this.status;
    }

    public final String component6() {
        return this.deepLink;
    }

    public final TeamInfo component7() {
        return this.team1;
    }

    public final TeamInfo component8() {
        return this.team2;
    }

    public final String component9() {
        return this.ops;
    }

    public final LiveListItem copy(String string2, Image image, Long l8, String string3, String string4, String string5, TeamInfo teamInfo, TeamInfo teamInfo2, String string6) {
        LiveListItem liveListItem = new LiveListItem(string2, image, l8, string3, string4, string5, teamInfo, teamInfo2, string6);
        return liveListItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LiveListItem;
        if (!bl2) {
            return false;
        }
        object = (LiveListItem)object;
        Object object2 = this.matchId;
        Object object3 = ((LiveListItem)object).matchId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.image;
        object3 = ((LiveListItem)object).image;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.startTime;
        object3 = ((LiveListItem)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.content;
        object3 = ((LiveListItem)object).content;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.status;
        object3 = ((LiveListItem)object).status;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deepLink;
        object3 = ((LiveListItem)object).deepLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.team1;
        object3 = ((LiveListItem)object).team1;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.team2;
        object3 = ((LiveListItem)object).team2;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((LiveListItem)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Image getImage() {
        return this.image;
    }

    public final String getMatchId() {
        return this.matchId;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getStatus() {
        return this.status;
    }

    public final TeamInfo getTeam1() {
        return this.team1;
    }

    public final TeamInfo getTeam2() {
        return this.team2;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.matchId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.image;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.startTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.content;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.status;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.deepLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.team1;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((TeamInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.team2;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((TeamInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setImage(Image image) {
        this.image = image;
    }

    public final void setMatchId(String string2) {
        this.matchId = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setStartTime(Long l8) {
        this.startTime = l8;
    }

    public final void setStatus(String string2) {
        this.status = string2;
    }

    public final void setTeam1(TeamInfo teamInfo) {
        this.team1 = teamInfo;
    }

    public final void setTeam2(TeamInfo teamInfo) {
        this.team2 = teamInfo;
    }

    public String toString() {
        String string2 = this.matchId;
        Image image = this.image;
        Long l8 = this.startTime;
        String string3 = this.content;
        String string4 = this.status;
        String string5 = this.deepLink;
        TeamInfo teamInfo = this.team1;
        TeamInfo teamInfo2 = this.team2;
        String string6 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LiveListItem(matchId=");
        stringBuilder.append(string2);
        stringBuilder.append(", image=");
        stringBuilder.append(image);
        stringBuilder.append(", startTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", content=");
        stringBuilder.append(string3);
        stringBuilder.append(", status=");
        stringBuilder.append(string4);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string5);
        stringBuilder.append(", team1=");
        stringBuilder.append(teamInfo);
        stringBuilder.append(", team2=");
        stringBuilder.append(teamInfo2);
        stringBuilder.append(", ops=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.matchId;
        parcel.writeString((String)object);
        object = this.image;
        parcel.writeSerializable((Serializable)object);
        object = this.startTime;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.content;
        parcel.writeString((String)object);
        object = this.status;
        parcel.writeString((String)object);
        object = this.deepLink;
        parcel.writeString((String)object);
        object = this.team1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((TeamInfo)object).writeToParcel(parcel, n8);
        }
        object = this.team2;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((TeamInfo)object).writeToParcel(parcel, n8);
        }
        String string2 = this.ops;
        parcel.writeString(string2);
    }
}

