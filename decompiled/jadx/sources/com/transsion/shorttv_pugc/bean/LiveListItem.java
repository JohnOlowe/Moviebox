package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00106J\u0006\u00107\u001a\u000208J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u000208HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u000208R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\r\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010\u0014¨\u0006D"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/LiveListItem;", "Landroid/os/Parcelable;", "matchId", "", "image", "Lcom/transsion/shorttv_pugc/bean/Image;", "startTime", "", "content", "status", "deepLink", "team1", "Lcom/transsion/shorttv_pugc/bean/TeamInfo;", "team2", "ops", "<init>", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/Image;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/TeamInfo;Lcom/transsion/shorttv_pugc/bean/TeamInfo;Ljava/lang/String;)V", "getMatchId", "()Ljava/lang/String;", "setMatchId", "(Ljava/lang/String;)V", "getImage", "()Lcom/transsion/shorttv_pugc/bean/Image;", "setImage", "(Lcom/transsion/shorttv_pugc/bean/Image;)V", "getStartTime", "()Ljava/lang/Long;", "setStartTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getContent", "setContent", "getStatus", "setStatus", "getDeepLink", "setDeepLink", "getTeam1", "()Lcom/transsion/shorttv_pugc/bean/TeamInfo;", "setTeam1", "(Lcom/transsion/shorttv_pugc/bean/TeamInfo;)V", "getTeam2", "setTeam2", "getOps", "setOps", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/Image;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/TeamInfo;Lcom/transsion/shorttv_pugc/bean/TeamInfo;Ljava/lang/String;)Lcom/transsion/shorttv_pugc/bean/LiveListItem;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LiveListItem implements Parcelable {
    public static final Parcelable.Creator<LiveListItem> CREATOR = new a();
    private String content;
    private String deepLink;
    private Image image;
    private String matchId;
    private String ops;
    private Long startTime;
    private String status;
    private TeamInfo team1;
    private TeamInfo team2;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LiveListItem createFromParcel(Parcel parcel) {
            Long l11;
            TeamInfo teamInfo;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            Image image = (Image) parcel.readSerializable();
            TeamInfo teamInfo2 = null;
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                teamInfo = null;
            } else {
                teamInfo = TeamInfo.CREATOR.createFromParcel(parcel);
            }
            TeamInfo teamInfo3 = teamInfo;
            if (parcel.readInt() != 0) {
                teamInfo2 = TeamInfo.CREATOR.createFromParcel(parcel);
            }
            return new LiveListItem(readString, image, l11, readString2, readString3, readString4, teamInfo3, teamInfo2, parcel.readString());
        }

        /* renamed from: b */
        public final LiveListItem[] newArray(int i11) {
            return new LiveListItem[i11];
        }
    }

    public LiveListItem() {
        this((String) null, (Image) null, (Long) null, (String) null, (String) null, (String) null, (TeamInfo) null, (TeamInfo) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LiveListItem copy$default(LiveListItem liveListItem, String str, Image image2, Long l11, String str2, String str3, String str4, TeamInfo teamInfo, TeamInfo teamInfo2, String str5, int i11, Object obj) {
        String str6;
        Image image3;
        Long l12;
        String str7;
        String str8;
        String str9;
        TeamInfo teamInfo3;
        TeamInfo teamInfo4;
        String str10;
        LiveListItem liveListItem2 = liveListItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str6 = liveListItem2.matchId;
        } else {
            str6 = str;
        }
        if ((i12 & 2) != 0) {
            image3 = liveListItem2.image;
        } else {
            image3 = image2;
        }
        if ((i12 & 4) != 0) {
            l12 = liveListItem2.startTime;
        } else {
            l12 = l11;
        }
        if ((i12 & 8) != 0) {
            str7 = liveListItem2.content;
        } else {
            str7 = str2;
        }
        if ((i12 & 16) != 0) {
            str8 = liveListItem2.status;
        } else {
            str8 = str3;
        }
        if ((i12 & 32) != 0) {
            str9 = liveListItem2.deepLink;
        } else {
            str9 = str4;
        }
        if ((i12 & 64) != 0) {
            teamInfo3 = liveListItem2.team1;
        } else {
            teamInfo3 = teamInfo;
        }
        if ((i12 & 128) != 0) {
            teamInfo4 = liveListItem2.team2;
        } else {
            teamInfo4 = teamInfo2;
        }
        if ((i12 & 256) != 0) {
            str10 = liveListItem2.ops;
        } else {
            str10 = str5;
        }
        return liveListItem.copy(str6, image3, l12, str7, str8, str9, teamInfo3, teamInfo4, str10);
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

    public final LiveListItem copy(String str, Image image2, Long l11, String str2, String str3, String str4, TeamInfo teamInfo, TeamInfo teamInfo2, String str5) {
        return new LiveListItem(str, image2, l11, str2, str3, str4, teamInfo, teamInfo2, str5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveListItem)) {
            return false;
        }
        LiveListItem liveListItem = (LiveListItem) obj;
        if (Intrinsics.c(this.matchId, liveListItem.matchId) && Intrinsics.c(this.image, liveListItem.image) && Intrinsics.c(this.startTime, liveListItem.startTime) && Intrinsics.c(this.content, liveListItem.content) && Intrinsics.c(this.status, liveListItem.status) && Intrinsics.c(this.deepLink, liveListItem.deepLink) && Intrinsics.c(this.team1, liveListItem.team1) && Intrinsics.c(this.team2, liveListItem.team2) && Intrinsics.c(this.ops, liveListItem.ops)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String str = this.matchId;
        int i19 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i20 = i11 * 31;
        Image image2 = this.image;
        if (image2 == null) {
            i12 = 0;
        } else {
            i12 = image2.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        Long l11 = this.startTime;
        if (l11 == null) {
            i13 = 0;
        } else {
            i13 = l11.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        String str2 = this.content;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = str2.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        String str3 = this.status;
        if (str3 == null) {
            i15 = 0;
        } else {
            i15 = str3.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        String str4 = this.deepLink;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        TeamInfo teamInfo = this.team1;
        if (teamInfo == null) {
            i17 = 0;
        } else {
            i17 = teamInfo.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        TeamInfo teamInfo2 = this.team2;
        if (teamInfo2 == null) {
            i18 = 0;
        } else {
            i18 = teamInfo2.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        String str5 = this.ops;
        if (str5 != null) {
            i19 = str5.hashCode();
        }
        return i27 + i19;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setImage(Image image2) {
        this.image = image2;
    }

    public final void setMatchId(String str) {
        this.matchId = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setStartTime(Long l11) {
        this.startTime = l11;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setTeam1(TeamInfo teamInfo) {
        this.team1 = teamInfo;
    }

    public final void setTeam2(TeamInfo teamInfo) {
        this.team2 = teamInfo;
    }

    public String toString() {
        String str = this.matchId;
        Image image2 = this.image;
        Long l11 = this.startTime;
        String str2 = this.content;
        String str3 = this.status;
        String str4 = this.deepLink;
        TeamInfo teamInfo = this.team1;
        TeamInfo teamInfo2 = this.team2;
        String str5 = this.ops;
        return "LiveListItem(matchId=" + str + ", image=" + image2 + ", startTime=" + l11 + ", content=" + str2 + ", status=" + str3 + ", deepLink=" + str4 + ", team1=" + teamInfo + ", team2=" + teamInfo2 + ", ops=" + str5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.matchId);
        parcel.writeSerializable(this.image);
        Long l11 = this.startTime;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        parcel.writeString(this.content);
        parcel.writeString(this.status);
        parcel.writeString(this.deepLink);
        TeamInfo teamInfo = this.team1;
        if (teamInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            teamInfo.writeToParcel(parcel, i11);
        }
        TeamInfo teamInfo2 = this.team2;
        if (teamInfo2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            teamInfo2.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.ops);
    }

    public LiveListItem(String str, Image image2, Long l11, String str2, String str3, String str4, TeamInfo teamInfo, TeamInfo teamInfo2, String str5) {
        this.matchId = str;
        this.image = image2;
        this.startTime = l11;
        this.content = str2;
        this.status = str3;
        this.deepLink = str4;
        this.team1 = teamInfo;
        this.team2 = teamInfo2;
        this.ops = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LiveListItem(java.lang.String r11, com.transsion.shorttv_pugc.bean.Image r12, java.lang.Long r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, com.transsion.shorttv_pugc.bean.TeamInfo r17, com.transsion.shorttv_pugc.bean.TeamInfo r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x001c
            r4 = 0
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            goto L_0x001d
        L_0x001c:
            r4 = r13
        L_0x001d:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0023
            r5 = r2
            goto L_0x0024
        L_0x0023:
            r5 = r14
        L_0x0024:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x002a
            r6 = r2
            goto L_0x002b
        L_0x002a:
            r6 = r15
        L_0x002b:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0031
            r7 = r2
            goto L_0x0033
        L_0x0031:
            r7 = r16
        L_0x0033:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0039
            r8 = r2
            goto L_0x003b
        L_0x0039:
            r8 = r17
        L_0x003b:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0041
            r9 = r2
            goto L_0x0043
        L_0x0041:
            r9 = r18
        L_0x0043:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0048
            goto L_0x004a
        L_0x0048:
            r2 = r19
        L_0x004a:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.bean.LiveListItem.<init>(java.lang.String, com.transsion.shorttv_pugc.bean.Image, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, com.transsion.shorttv_pugc.bean.TeamInfo, com.transsion.shorttv_pugc.bean.TeamInfo, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
