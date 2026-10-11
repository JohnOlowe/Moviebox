package com.transsion.push.feature.sport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\bU\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0014HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0019HÆ\u0003J\t\u0010h\u001a\u00020\u0019HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0002\u0010k\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010l\u001a\u00020\u0014J\u0013\u0010m\u001a\u00020\u00192\b\u0010n\u001a\u0004\u0018\u00010oHÖ\u0003J\t\u0010p\u001a\u00020\u0014HÖ\u0001J\t\u0010q\u001a\u00020\u0003HÖ\u0001J\u0016\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010 \"\u0004\b,\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010 \"\u0004\b0\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010 \"\u0004\b2\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010 \"\u0004\b8\u0010\"R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010 \"\u0004\b:\u0010\"R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010 \"\u0004\b<\u0010\"R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010 \"\u0004\b>\u0010\"R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010 \"\u0004\b@\u0010\"R\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010 \"\u0004\bF\u0010\"R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010 \"\u0004\bH\u0010\"R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010 \"\u0004\bJ\u0010\"R\u001a\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010K\"\u0004\bL\u0010MR\u001a\u0010\u001a\u001a\u00020\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010K\"\u0004\bO\u0010MR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010 \"\u0004\bQ\u0010\"R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010 \"\u0004\bS\u0010\"¨\u0006w"}, d2 = {"Lcom/transsion/push/feature/sport/ServerMatchListItemData;", "Landroid/os/Parcelable;", "id", "", "team1", "Lcom/transsion/push/feature/sport/TeamInfoMatch;", "team2", "status", "playType", "playPath", "startTime", "endTime", "type", "timeDesc", "statusLive", "league", "liveDeviceId", "matchResult", "matchRound", "score", "", "liveType", "liveRegion", "leagueId", "isSub", "", "startTimeTbd", "leagueType", "season", "<init>", "(Ljava/lang/String;Lcom/transsion/push/feature/sport/TeamInfoMatch;Lcom/transsion/push/feature/sport/TeamInfoMatch;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getTeam1", "()Lcom/transsion/push/feature/sport/TeamInfoMatch;", "setTeam1", "(Lcom/transsion/push/feature/sport/TeamInfoMatch;)V", "getTeam2", "setTeam2", "getStatus", "setStatus", "getPlayType", "setPlayType", "getPlayPath", "setPlayPath", "getStartTime", "setStartTime", "getEndTime", "setEndTime", "getType", "setType", "getTimeDesc", "setTimeDesc", "getStatusLive", "setStatusLive", "getLeague", "setLeague", "getLiveDeviceId", "setLiveDeviceId", "getMatchResult", "setMatchResult", "getMatchRound", "setMatchRound", "getScore", "()I", "setScore", "(I)V", "getLiveType", "setLiveType", "getLiveRegion", "setLiveRegion", "getLeagueId", "setLeagueId", "()Z", "setSub", "(Z)V", "getStartTimeTbd", "setStartTimeTbd", "getLeagueType", "setLeagueType", "getSeason", "setSeason", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "push_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ServerMatchListItemData implements Parcelable {
    public static final Parcelable.Creator<ServerMatchListItemData> CREATOR = new a();
    private String endTime;

    /* renamed from: id  reason: collision with root package name */
    private String f59703id;
    private boolean isSub;
    private String league;
    private String leagueId;
    private String leagueType;
    private String liveDeviceId;
    private String liveRegion;
    private String liveType;
    private String matchResult;
    private String matchRound;
    private String playPath;
    private String playType;
    private int score;
    private String season;
    private String startTime;
    private boolean startTimeTbd;
    private String status;
    private String statusLive;
    private TeamInfoMatch team1;
    private TeamInfoMatch team2;
    private String timeDesc;
    private String type;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ServerMatchListItemData createFromParcel(Parcel parcel) {
            TeamInfoMatch teamInfoMatch;
            boolean z10;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            TeamInfoMatch teamInfoMatch2 = null;
            if (parcel.readInt() == 0) {
                teamInfoMatch = null;
            } else {
                teamInfoMatch = TeamInfoMatch.CREATOR.createFromParcel(parcel2);
            }
            TeamInfoMatch teamInfoMatch3 = teamInfoMatch;
            if (parcel.readInt() != 0) {
                teamInfoMatch2 = TeamInfoMatch.CREATOR.createFromParcel(parcel2);
            }
            TeamInfoMatch teamInfoMatch4 = teamInfoMatch2;
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            String readString10 = parcel.readString();
            String readString11 = parcel.readString();
            String readString12 = parcel.readString();
            String readString13 = parcel.readString();
            int readInt = parcel.readInt();
            String readString14 = parcel.readString();
            String readString15 = parcel.readString();
            String readString16 = parcel.readString();
            boolean z11 = true;
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() == 0) {
                z11 = false;
            }
            return new ServerMatchListItemData(readString, teamInfoMatch3, teamInfoMatch4, readString2, readString3, readString4, readString5, readString6, readString7, readString8, readString9, readString10, readString11, readString12, readString13, readInt, readString14, readString15, readString16, z10, z11, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final ServerMatchListItemData[] newArray(int i11) {
            return new ServerMatchListItemData[i11];
        }
    }

    public ServerMatchListItemData() {
        this((String) null, (TeamInfoMatch) null, (TeamInfoMatch) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, (String) null, false, false, (String) null, (String) null, 8388607, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ServerMatchListItemData copy$default(ServerMatchListItemData serverMatchListItemData, String str, TeamInfoMatch teamInfoMatch, TeamInfoMatch teamInfoMatch2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i11, String str14, String str15, String str16, boolean z10, boolean z11, String str17, String str18, int i12, Object obj) {
        ServerMatchListItemData serverMatchListItemData2 = serverMatchListItemData;
        int i13 = i12;
        return serverMatchListItemData.copy((i13 & 1) != 0 ? serverMatchListItemData2.f59703id : str, (i13 & 2) != 0 ? serverMatchListItemData2.team1 : teamInfoMatch, (i13 & 4) != 0 ? serverMatchListItemData2.team2 : teamInfoMatch2, (i13 & 8) != 0 ? serverMatchListItemData2.status : str2, (i13 & 16) != 0 ? serverMatchListItemData2.playType : str3, (i13 & 32) != 0 ? serverMatchListItemData2.playPath : str4, (i13 & 64) != 0 ? serverMatchListItemData2.startTime : str5, (i13 & 128) != 0 ? serverMatchListItemData2.endTime : str6, (i13 & 256) != 0 ? serverMatchListItemData2.type : str7, (i13 & 512) != 0 ? serverMatchListItemData2.timeDesc : str8, (i13 & 1024) != 0 ? serverMatchListItemData2.statusLive : str9, (i13 & 2048) != 0 ? serverMatchListItemData2.league : str10, (i13 & 4096) != 0 ? serverMatchListItemData2.liveDeviceId : str11, (i13 & 8192) != 0 ? serverMatchListItemData2.matchResult : str12, (i13 & 16384) != 0 ? serverMatchListItemData2.matchRound : str13, (i13 & 32768) != 0 ? serverMatchListItemData2.score : i11, (i13 & 65536) != 0 ? serverMatchListItemData2.liveType : str14, (i13 & 131072) != 0 ? serverMatchListItemData2.liveRegion : str15, (i13 & 262144) != 0 ? serverMatchListItemData2.leagueId : str16, (i13 & 524288) != 0 ? serverMatchListItemData2.isSub : z10, (i13 & 1048576) != 0 ? serverMatchListItemData2.startTimeTbd : z11, (i13 & 2097152) != 0 ? serverMatchListItemData2.leagueType : str17, (i13 & 4194304) != 0 ? serverMatchListItemData2.season : str18);
    }

    public final String component1() {
        return this.f59703id;
    }

    public final String component10() {
        return this.timeDesc;
    }

    public final String component11() {
        return this.statusLive;
    }

    public final String component12() {
        return this.league;
    }

    public final String component13() {
        return this.liveDeviceId;
    }

    public final String component14() {
        return this.matchResult;
    }

    public final String component15() {
        return this.matchRound;
    }

    public final int component16() {
        return this.score;
    }

    public final String component17() {
        return this.liveType;
    }

    public final String component18() {
        return this.liveRegion;
    }

    public final String component19() {
        return this.leagueId;
    }

    public final TeamInfoMatch component2() {
        return this.team1;
    }

    public final boolean component20() {
        return this.isSub;
    }

    public final boolean component21() {
        return this.startTimeTbd;
    }

    public final String component22() {
        return this.leagueType;
    }

    public final String component23() {
        return this.season;
    }

    public final TeamInfoMatch component3() {
        return this.team2;
    }

    public final String component4() {
        return this.status;
    }

    public final String component5() {
        return this.playType;
    }

    public final String component6() {
        return this.playPath;
    }

    public final String component7() {
        return this.startTime;
    }

    public final String component8() {
        return this.endTime;
    }

    public final String component9() {
        return this.type;
    }

    public final ServerMatchListItemData copy(String str, TeamInfoMatch teamInfoMatch, TeamInfoMatch teamInfoMatch2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i11, String str14, String str15, String str16, boolean z10, boolean z11, String str17, String str18) {
        return new ServerMatchListItemData(str, teamInfoMatch, teamInfoMatch2, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, i11, str14, str15, str16, z10, z11, str17, str18);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerMatchListItemData)) {
            return false;
        }
        ServerMatchListItemData serverMatchListItemData = (ServerMatchListItemData) obj;
        if (Intrinsics.c(this.f59703id, serverMatchListItemData.f59703id) && Intrinsics.c(this.team1, serverMatchListItemData.team1) && Intrinsics.c(this.team2, serverMatchListItemData.team2) && Intrinsics.c(this.status, serverMatchListItemData.status) && Intrinsics.c(this.playType, serverMatchListItemData.playType) && Intrinsics.c(this.playPath, serverMatchListItemData.playPath) && Intrinsics.c(this.startTime, serverMatchListItemData.startTime) && Intrinsics.c(this.endTime, serverMatchListItemData.endTime) && Intrinsics.c(this.type, serverMatchListItemData.type) && Intrinsics.c(this.timeDesc, serverMatchListItemData.timeDesc) && Intrinsics.c(this.statusLive, serverMatchListItemData.statusLive) && Intrinsics.c(this.league, serverMatchListItemData.league) && Intrinsics.c(this.liveDeviceId, serverMatchListItemData.liveDeviceId) && Intrinsics.c(this.matchResult, serverMatchListItemData.matchResult) && Intrinsics.c(this.matchRound, serverMatchListItemData.matchRound) && this.score == serverMatchListItemData.score && Intrinsics.c(this.liveType, serverMatchListItemData.liveType) && Intrinsics.c(this.liveRegion, serverMatchListItemData.liveRegion) && Intrinsics.c(this.leagueId, serverMatchListItemData.leagueId) && this.isSub == serverMatchListItemData.isSub && this.startTimeTbd == serverMatchListItemData.startTimeTbd && Intrinsics.c(this.leagueType, serverMatchListItemData.leagueType) && Intrinsics.c(this.season, serverMatchListItemData.season)) {
            return true;
        }
        return false;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getId() {
        return this.f59703id;
    }

    public final String getLeague() {
        return this.league;
    }

    public final String getLeagueId() {
        return this.leagueId;
    }

    public final String getLeagueType() {
        return this.leagueType;
    }

    public final String getLiveDeviceId() {
        return this.liveDeviceId;
    }

    public final String getLiveRegion() {
        return this.liveRegion;
    }

    public final String getLiveType() {
        return this.liveType;
    }

    public final String getMatchResult() {
        return this.matchResult;
    }

    public final String getMatchRound() {
        return this.matchRound;
    }

    public final String getPlayPath() {
        return this.playPath;
    }

    public final String getPlayType() {
        return this.playType;
    }

    public final int getScore() {
        return this.score;
    }

    public final String getSeason() {
        return this.season;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final boolean getStartTimeTbd() {
        return this.startTimeTbd;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusLive() {
        return this.statusLive;
    }

    public final TeamInfoMatch getTeam1() {
        return this.team1;
    }

    public final TeamInfoMatch getTeam2() {
        return this.team2;
    }

    public final String getTimeDesc() {
        return this.timeDesc;
    }

    public final String getType() {
        return this.type;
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
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        String str = this.f59703id;
        int i30 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i31 = i11 * 31;
        TeamInfoMatch teamInfoMatch = this.team1;
        if (teamInfoMatch == null) {
            i12 = 0;
        } else {
            i12 = teamInfoMatch.hashCode();
        }
        int i32 = (i31 + i12) * 31;
        TeamInfoMatch teamInfoMatch2 = this.team2;
        if (teamInfoMatch2 == null) {
            i13 = 0;
        } else {
            i13 = teamInfoMatch2.hashCode();
        }
        int i33 = (i32 + i13) * 31;
        String str2 = this.status;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = str2.hashCode();
        }
        int i34 = (i33 + i14) * 31;
        String str3 = this.playType;
        if (str3 == null) {
            i15 = 0;
        } else {
            i15 = str3.hashCode();
        }
        int i35 = (i34 + i15) * 31;
        String str4 = this.playPath;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i36 = (i35 + i16) * 31;
        String str5 = this.startTime;
        if (str5 == null) {
            i17 = 0;
        } else {
            i17 = str5.hashCode();
        }
        int i37 = (i36 + i17) * 31;
        String str6 = this.endTime;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i38 = (i37 + i18) * 31;
        String str7 = this.type;
        if (str7 == null) {
            i19 = 0;
        } else {
            i19 = str7.hashCode();
        }
        int i39 = (i38 + i19) * 31;
        String str8 = this.timeDesc;
        if (str8 == null) {
            i20 = 0;
        } else {
            i20 = str8.hashCode();
        }
        int i40 = (i39 + i20) * 31;
        String str9 = this.statusLive;
        if (str9 == null) {
            i21 = 0;
        } else {
            i21 = str9.hashCode();
        }
        int i41 = (i40 + i21) * 31;
        String str10 = this.league;
        if (str10 == null) {
            i22 = 0;
        } else {
            i22 = str10.hashCode();
        }
        int i42 = (i41 + i22) * 31;
        String str11 = this.liveDeviceId;
        if (str11 == null) {
            i23 = 0;
        } else {
            i23 = str11.hashCode();
        }
        int i43 = (i42 + i23) * 31;
        String str12 = this.matchResult;
        if (str12 == null) {
            i24 = 0;
        } else {
            i24 = str12.hashCode();
        }
        int i44 = (i43 + i24) * 31;
        String str13 = this.matchRound;
        if (str13 == null) {
            i25 = 0;
        } else {
            i25 = str13.hashCode();
        }
        int i45 = (((i44 + i25) * 31) + this.score) * 31;
        String str14 = this.liveType;
        if (str14 == null) {
            i26 = 0;
        } else {
            i26 = str14.hashCode();
        }
        int i46 = (i45 + i26) * 31;
        String str15 = this.liveRegion;
        if (str15 == null) {
            i27 = 0;
        } else {
            i27 = str15.hashCode();
        }
        int i47 = (i46 + i27) * 31;
        String str16 = this.leagueId;
        if (str16 == null) {
            i28 = 0;
        } else {
            i28 = str16.hashCode();
        }
        int a11 = (((((i47 + i28) * 31) + e.a(this.isSub)) * 31) + e.a(this.startTimeTbd)) * 31;
        String str17 = this.leagueType;
        if (str17 == null) {
            i29 = 0;
        } else {
            i29 = str17.hashCode();
        }
        int i48 = (a11 + i29) * 31;
        String str18 = this.season;
        if (str18 != null) {
            i30 = str18.hashCode();
        }
        return i48 + i30;
    }

    public final boolean isSub() {
        return this.isSub;
    }

    public final void setEndTime(String str) {
        this.endTime = str;
    }

    public final void setId(String str) {
        this.f59703id = str;
    }

    public final void setLeague(String str) {
        this.league = str;
    }

    public final void setLeagueId(String str) {
        this.leagueId = str;
    }

    public final void setLeagueType(String str) {
        this.leagueType = str;
    }

    public final void setLiveDeviceId(String str) {
        this.liveDeviceId = str;
    }

    public final void setLiveRegion(String str) {
        this.liveRegion = str;
    }

    public final void setLiveType(String str) {
        this.liveType = str;
    }

    public final void setMatchResult(String str) {
        this.matchResult = str;
    }

    public final void setMatchRound(String str) {
        this.matchRound = str;
    }

    public final void setPlayPath(String str) {
        this.playPath = str;
    }

    public final void setPlayType(String str) {
        this.playType = str;
    }

    public final void setScore(int i11) {
        this.score = i11;
    }

    public final void setSeason(String str) {
        this.season = str;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final void setStartTimeTbd(boolean z10) {
        this.startTimeTbd = z10;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusLive(String str) {
        this.statusLive = str;
    }

    public final void setSub(boolean z10) {
        this.isSub = z10;
    }

    public final void setTeam1(TeamInfoMatch teamInfoMatch) {
        this.team1 = teamInfoMatch;
    }

    public final void setTeam2(TeamInfoMatch teamInfoMatch) {
        this.team2 = teamInfoMatch;
    }

    public final void setTimeDesc(String str) {
        this.timeDesc = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        String str = this.f59703id;
        TeamInfoMatch teamInfoMatch = this.team1;
        TeamInfoMatch teamInfoMatch2 = this.team2;
        String str2 = this.status;
        String str3 = this.playType;
        String str4 = this.playPath;
        String str5 = this.startTime;
        String str6 = this.endTime;
        String str7 = this.type;
        String str8 = this.timeDesc;
        String str9 = this.statusLive;
        String str10 = this.league;
        String str11 = this.liveDeviceId;
        String str12 = this.matchResult;
        String str13 = this.matchRound;
        int i11 = this.score;
        String str14 = this.liveType;
        String str15 = this.liveRegion;
        String str16 = this.leagueId;
        boolean z10 = this.isSub;
        boolean z11 = this.startTimeTbd;
        String str17 = this.leagueType;
        String str18 = this.season;
        return "ServerMatchListItemData(id=" + str + ", team1=" + teamInfoMatch + ", team2=" + teamInfoMatch2 + ", status=" + str2 + ", playType=" + str3 + ", playPath=" + str4 + ", startTime=" + str5 + ", endTime=" + str6 + ", type=" + str7 + ", timeDesc=" + str8 + ", statusLive=" + str9 + ", league=" + str10 + ", liveDeviceId=" + str11 + ", matchResult=" + str12 + ", matchRound=" + str13 + ", score=" + i11 + ", liveType=" + str14 + ", liveRegion=" + str15 + ", leagueId=" + str16 + ", isSub=" + z10 + ", startTimeTbd=" + z11 + ", leagueType=" + str17 + ", season=" + str18 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f59703id);
        TeamInfoMatch teamInfoMatch = this.team1;
        if (teamInfoMatch == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            teamInfoMatch.writeToParcel(parcel, i11);
        }
        TeamInfoMatch teamInfoMatch2 = this.team2;
        if (teamInfoMatch2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            teamInfoMatch2.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.status);
        parcel.writeString(this.playType);
        parcel.writeString(this.playPath);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeString(this.type);
        parcel.writeString(this.timeDesc);
        parcel.writeString(this.statusLive);
        parcel.writeString(this.league);
        parcel.writeString(this.liveDeviceId);
        parcel.writeString(this.matchResult);
        parcel.writeString(this.matchRound);
        parcel.writeInt(this.score);
        parcel.writeString(this.liveType);
        parcel.writeString(this.liveRegion);
        parcel.writeString(this.leagueId);
        parcel.writeInt(this.isSub ? 1 : 0);
        parcel.writeInt(this.startTimeTbd ? 1 : 0);
        parcel.writeString(this.leagueType);
        parcel.writeString(this.season);
    }

    public ServerMatchListItemData(String str, TeamInfoMatch teamInfoMatch, TeamInfoMatch teamInfoMatch2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i11, String str14, String str15, String str16, boolean z10, boolean z11, String str17, String str18) {
        this.f59703id = str;
        this.team1 = teamInfoMatch;
        this.team2 = teamInfoMatch2;
        this.status = str2;
        this.playType = str3;
        this.playPath = str4;
        this.startTime = str5;
        this.endTime = str6;
        this.type = str7;
        this.timeDesc = str8;
        this.statusLive = str9;
        this.league = str10;
        this.liveDeviceId = str11;
        this.matchResult = str12;
        this.matchRound = str13;
        this.score = i11;
        this.liveType = str14;
        this.liveRegion = str15;
        this.leagueId = str16;
        this.isSub = z10;
        this.startTimeTbd = z11;
        this.leagueType = str17;
        this.season = str18;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ServerMatchListItemData(java.lang.String r25, com.transsion.push.feature.sport.TeamInfoMatch r26, com.transsion.push.feature.sport.TeamInfoMatch r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, int r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, boolean r44, boolean r45, java.lang.String r46, java.lang.String r47, int r48, kotlin.jvm.internal.DefaultConstructorMarker r49) {
        /*
            r24 = this;
            r0 = r48
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r25
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r26
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r27
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r28
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r29
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r30
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r31
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r32
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r33
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r34
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r35
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r36
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r37
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r38
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r39
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            r17 = 0
            if (r16 == 0) goto L_0x0086
            r16 = r17
            goto L_0x0088
        L_0x0086:
            r16 = r40
        L_0x0088:
            r18 = 65536(0x10000, float:9.1835E-41)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x0091
            r18 = 0
            goto L_0x0093
        L_0x0091:
            r18 = r41
        L_0x0093:
            r19 = 131072(0x20000, float:1.83671E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x009c
            r19 = 0
            goto L_0x009e
        L_0x009c:
            r19 = r42
        L_0x009e:
            r20 = 262144(0x40000, float:3.67342E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00a7
            r20 = 0
            goto L_0x00a9
        L_0x00a7:
            r20 = r43
        L_0x00a9:
            r21 = 524288(0x80000, float:7.34684E-40)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00b2
            r21 = r17
            goto L_0x00b4
        L_0x00b2:
            r21 = r44
        L_0x00b4:
            r22 = 1048576(0x100000, float:1.469368E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00bb
            goto L_0x00bd
        L_0x00bb:
            r17 = r45
        L_0x00bd:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c6
            r22 = 0
            goto L_0x00c8
        L_0x00c6:
            r22 = r46
        L_0x00c8:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r23
            if (r0 == 0) goto L_0x00d0
            r0 = 0
            goto L_0x00d2
        L_0x00d0:
            r0 = r47
        L_0x00d2:
            r25 = r24
            r26 = r1
            r27 = r3
            r28 = r4
            r29 = r5
            r30 = r6
            r31 = r7
            r32 = r8
            r33 = r9
            r34 = r10
            r35 = r11
            r36 = r12
            r37 = r13
            r38 = r14
            r39 = r15
            r40 = r2
            r41 = r16
            r42 = r18
            r43 = r19
            r44 = r20
            r45 = r21
            r46 = r17
            r47 = r22
            r48 = r0
            r25.<init>(r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.feature.sport.ServerMatchListItemData.<init>(java.lang.String, com.transsion.push.feature.sport.TeamInfoMatch, com.transsion.push.feature.sport.TeamInfoMatch, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
