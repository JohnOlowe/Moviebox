package com.transsion.shorttv_pugc.bean;

import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\bb\b\b\u0018\u00002\u00020\u0001B\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0006HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u000bHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0006HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00105J\u0010\u0010c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010>J\t\u0010f\u001a\u00020\u0014HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0006HÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00105J\u0010\u0010l\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00105J\t\u0010m\u001a\u00020\u0014HÆ\u0003J\t\u0010n\u001a\u00020\u0014HÆ\u0003J\t\u0010o\u001a\u00020\u0014HÆ\u0003J\u0002\u0010p\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u0014HÆ\u0001¢\u0006\u0002\u0010qJ\u0013\u0010r\u001a\u00020\u00142\b\u0010s\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010t\u001a\u00020\u000bHÖ\u0001J\t\u0010u\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u001a\u0010\r\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010$\"\u0004\b0\u0010&R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010!\"\u0004\b2\u00103R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010!\"\u0004\b<\u00103R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010!\"\u0004\bG\u00103R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010!\"\u0004\bI\u00103R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010!\"\u0004\bK\u00103R\u001a\u0010\u0018\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010$\"\u0004\bM\u0010&R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\bN\u00105\"\u0004\bO\u00107R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\bP\u00105\"\u0004\bQ\u00107R\u001a\u0010\u001b\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010C\"\u0004\bS\u0010ER\u001a\u0010\u001c\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010C\"\u0004\bU\u0010ER\u001a\u0010\u001d\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010C\"\u0004\bW\u0010E¨\u0006v"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/ShortTvInnerPlayBean;", "", "collectionId", "", "ugcVideoId", "progress", "", "title", "coverUrl", "thumbnail", "position", "", "type", "timeStamp", "subtitleSelectId", "totalDuration", "subjectDurationSeconds", "averageHueLight", "subjectType", "hasDelete", "", "downloadUrl", "downloadResid", "downloadFilePath", "downloadSize", "lastAdStartTimeStamp", "lastAdEndTimeStamp", "rewardPlayed", "rewardUnlock", "rewardFree", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;ZZZ)V", "getCollectionId", "()Ljava/lang/String;", "getUgcVideoId", "getProgress", "()J", "setProgress", "(J)V", "getTitle", "getCoverUrl", "getThumbnail", "getPosition", "()I", "setPosition", "(I)V", "getType", "getTimeStamp", "setTimeStamp", "getSubtitleSelectId", "setSubtitleSelectId", "(Ljava/lang/String;)V", "getTotalDuration", "()Ljava/lang/Long;", "setTotalDuration", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getSubjectDurationSeconds", "setSubjectDurationSeconds", "getAverageHueLight", "setAverageHueLight", "getSubjectType", "()Ljava/lang/Integer;", "setSubjectType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getHasDelete", "()Z", "setHasDelete", "(Z)V", "getDownloadUrl", "setDownloadUrl", "getDownloadResid", "setDownloadResid", "getDownloadFilePath", "setDownloadFilePath", "getDownloadSize", "setDownloadSize", "getLastAdStartTimeStamp", "setLastAdStartTimeStamp", "getLastAdEndTimeStamp", "setLastAdEndTimeStamp", "getRewardPlayed", "setRewardPlayed", "getRewardUnlock", "setRewardUnlock", "getRewardFree", "setRewardFree", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;ZZZ)Lcom/transsion/shorttv_pugc/bean/ShortTvInnerPlayBean;", "equals", "other", "hashCode", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTvInnerPlayBean {
    private String averageHueLight;
    private final String collectionId;
    private final String coverUrl;
    private String downloadFilePath;
    private String downloadResid;
    private long downloadSize;
    private String downloadUrl;
    private boolean hasDelete;
    private Long lastAdEndTimeStamp;
    private Long lastAdStartTimeStamp;
    private int position;
    private long progress;
    private boolean rewardFree;
    private boolean rewardPlayed;
    private boolean rewardUnlock;
    private Long subjectDurationSeconds;
    private Integer subjectType;
    private String subtitleSelectId;
    private final String thumbnail;
    private long timeStamp;
    private final String title;
    private Long totalDuration;
    private final String type;
    private final String ugcVideoId;

    public ShortTvInnerPlayBean(String str, String str2, long j11, String str3, String str4, String str5, int i11, String str6, long j12, String str7, Long l11, Long l12, String str8, Integer num, boolean z10, String str9, String str10, String str11, long j13, Long l13, Long l14, boolean z11, boolean z12, boolean z13) {
        Intrinsics.h(str, "collectionId");
        Intrinsics.h(str2, "ugcVideoId");
        this.collectionId = str;
        this.ugcVideoId = str2;
        this.progress = j11;
        this.title = str3;
        this.coverUrl = str4;
        this.thumbnail = str5;
        this.position = i11;
        this.type = str6;
        this.timeStamp = j12;
        this.subtitleSelectId = str7;
        this.totalDuration = l11;
        this.subjectDurationSeconds = l12;
        this.averageHueLight = str8;
        this.subjectType = num;
        this.hasDelete = z10;
        this.downloadUrl = str9;
        this.downloadResid = str10;
        this.downloadFilePath = str11;
        this.downloadSize = j13;
        this.lastAdStartTimeStamp = l13;
        this.lastAdEndTimeStamp = l14;
        this.rewardPlayed = z11;
        this.rewardUnlock = z12;
        this.rewardFree = z13;
    }

    public static /* synthetic */ ShortTvInnerPlayBean copy$default(ShortTvInnerPlayBean shortTvInnerPlayBean, String str, String str2, long j11, String str3, String str4, String str5, int i11, String str6, long j12, String str7, Long l11, Long l12, String str8, Integer num, boolean z10, String str9, String str10, String str11, long j13, Long l13, Long l14, boolean z11, boolean z12, boolean z13, int i12, Object obj) {
        ShortTvInnerPlayBean shortTvInnerPlayBean2 = shortTvInnerPlayBean;
        int i13 = i12;
        return shortTvInnerPlayBean.copy((i13 & 1) != 0 ? shortTvInnerPlayBean2.collectionId : str, (i13 & 2) != 0 ? shortTvInnerPlayBean2.ugcVideoId : str2, (i13 & 4) != 0 ? shortTvInnerPlayBean2.progress : j11, (i13 & 8) != 0 ? shortTvInnerPlayBean2.title : str3, (i13 & 16) != 0 ? shortTvInnerPlayBean2.coverUrl : str4, (i13 & 32) != 0 ? shortTvInnerPlayBean2.thumbnail : str5, (i13 & 64) != 0 ? shortTvInnerPlayBean2.position : i11, (i13 & 128) != 0 ? shortTvInnerPlayBean2.type : str6, (i13 & 256) != 0 ? shortTvInnerPlayBean2.timeStamp : j12, (i13 & 512) != 0 ? shortTvInnerPlayBean2.subtitleSelectId : str7, (i13 & 1024) != 0 ? shortTvInnerPlayBean2.totalDuration : l11, (i13 & 2048) != 0 ? shortTvInnerPlayBean2.subjectDurationSeconds : l12, (i13 & 4096) != 0 ? shortTvInnerPlayBean2.averageHueLight : str8, (i13 & 8192) != 0 ? shortTvInnerPlayBean2.subjectType : num, (i13 & 16384) != 0 ? shortTvInnerPlayBean2.hasDelete : z10, (i13 & 32768) != 0 ? shortTvInnerPlayBean2.downloadUrl : str9, (i13 & 65536) != 0 ? shortTvInnerPlayBean2.downloadResid : str10, (i13 & 131072) != 0 ? shortTvInnerPlayBean2.downloadFilePath : str11, (i13 & 262144) != 0 ? shortTvInnerPlayBean2.downloadSize : j13, (i13 & 524288) != 0 ? shortTvInnerPlayBean2.lastAdStartTimeStamp : l13, (1048576 & i13) != 0 ? shortTvInnerPlayBean2.lastAdEndTimeStamp : l14, (i13 & 2097152) != 0 ? shortTvInnerPlayBean2.rewardPlayed : z11, (i13 & 4194304) != 0 ? shortTvInnerPlayBean2.rewardUnlock : z12, (i13 & 8388608) != 0 ? shortTvInnerPlayBean2.rewardFree : z13);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final String component10() {
        return this.subtitleSelectId;
    }

    public final Long component11() {
        return this.totalDuration;
    }

    public final Long component12() {
        return this.subjectDurationSeconds;
    }

    public final String component13() {
        return this.averageHueLight;
    }

    public final Integer component14() {
        return this.subjectType;
    }

    public final boolean component15() {
        return this.hasDelete;
    }

    public final String component16() {
        return this.downloadUrl;
    }

    public final String component17() {
        return this.downloadResid;
    }

    public final String component18() {
        return this.downloadFilePath;
    }

    public final long component19() {
        return this.downloadSize;
    }

    public final String component2() {
        return this.ugcVideoId;
    }

    public final Long component20() {
        return this.lastAdStartTimeStamp;
    }

    public final Long component21() {
        return this.lastAdEndTimeStamp;
    }

    public final boolean component22() {
        return this.rewardPlayed;
    }

    public final boolean component23() {
        return this.rewardUnlock;
    }

    public final boolean component24() {
        return this.rewardFree;
    }

    public final long component3() {
        return this.progress;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.coverUrl;
    }

    public final String component6() {
        return this.thumbnail;
    }

    public final int component7() {
        return this.position;
    }

    public final String component8() {
        return this.type;
    }

    public final long component9() {
        return this.timeStamp;
    }

    public final ShortTvInnerPlayBean copy(String str, String str2, long j11, String str3, String str4, String str5, int i11, String str6, long j12, String str7, Long l11, Long l12, String str8, Integer num, boolean z10, String str9, String str10, String str11, long j13, Long l13, Long l14, boolean z11, boolean z12, boolean z13) {
        String str12 = str;
        Intrinsics.h(str12, "collectionId");
        Intrinsics.h(str2, "ugcVideoId");
        return new ShortTvInnerPlayBean(str12, str2, j11, str3, str4, str5, i11, str6, j12, str7, l11, l12, str8, num, z10, str9, str10, str11, j13, l13, l14, z11, z12, z13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvInnerPlayBean)) {
            return false;
        }
        ShortTvInnerPlayBean shortTvInnerPlayBean = (ShortTvInnerPlayBean) obj;
        if (Intrinsics.c(this.collectionId, shortTvInnerPlayBean.collectionId) && Intrinsics.c(this.ugcVideoId, shortTvInnerPlayBean.ugcVideoId) && this.progress == shortTvInnerPlayBean.progress && Intrinsics.c(this.title, shortTvInnerPlayBean.title) && Intrinsics.c(this.coverUrl, shortTvInnerPlayBean.coverUrl) && Intrinsics.c(this.thumbnail, shortTvInnerPlayBean.thumbnail) && this.position == shortTvInnerPlayBean.position && Intrinsics.c(this.type, shortTvInnerPlayBean.type) && this.timeStamp == shortTvInnerPlayBean.timeStamp && Intrinsics.c(this.subtitleSelectId, shortTvInnerPlayBean.subtitleSelectId) && Intrinsics.c(this.totalDuration, shortTvInnerPlayBean.totalDuration) && Intrinsics.c(this.subjectDurationSeconds, shortTvInnerPlayBean.subjectDurationSeconds) && Intrinsics.c(this.averageHueLight, shortTvInnerPlayBean.averageHueLight) && Intrinsics.c(this.subjectType, shortTvInnerPlayBean.subjectType) && this.hasDelete == shortTvInnerPlayBean.hasDelete && Intrinsics.c(this.downloadUrl, shortTvInnerPlayBean.downloadUrl) && Intrinsics.c(this.downloadResid, shortTvInnerPlayBean.downloadResid) && Intrinsics.c(this.downloadFilePath, shortTvInnerPlayBean.downloadFilePath) && this.downloadSize == shortTvInnerPlayBean.downloadSize && Intrinsics.c(this.lastAdStartTimeStamp, shortTvInnerPlayBean.lastAdStartTimeStamp) && Intrinsics.c(this.lastAdEndTimeStamp, shortTvInnerPlayBean.lastAdEndTimeStamp) && this.rewardPlayed == shortTvInnerPlayBean.rewardPlayed && this.rewardUnlock == shortTvInnerPlayBean.rewardUnlock && this.rewardFree == shortTvInnerPlayBean.rewardFree) {
            return true;
        }
        return false;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDownloadFilePath() {
        return this.downloadFilePath;
    }

    public final String getDownloadResid() {
        return this.downloadResid;
    }

    public final long getDownloadSize() {
        return this.downloadSize;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final boolean getHasDelete() {
        return this.hasDelete;
    }

    public final Long getLastAdEndTimeStamp() {
        return this.lastAdEndTimeStamp;
    }

    public final Long getLastAdStartTimeStamp() {
        return this.lastAdStartTimeStamp;
    }

    public final int getPosition() {
        return this.position;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final boolean getRewardFree() {
        return this.rewardFree;
    }

    public final boolean getRewardPlayed() {
        return this.rewardPlayed;
    }

    public final boolean getRewardUnlock() {
        return this.rewardUnlock;
    }

    public final Long getSubjectDurationSeconds() {
        return this.subjectDurationSeconds;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getSubtitleSelectId() {
        return this.subtitleSelectId;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getTotalDuration() {
        return this.totalDuration;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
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
        int hashCode = ((((this.collectionId.hashCode() * 31) + this.ugcVideoId.hashCode()) * 31) + s.a(this.progress)) * 31;
        String str = this.title;
        int i24 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i25 = (hashCode + i11) * 31;
        String str2 = this.coverUrl;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i26 = (i25 + i12) * 31;
        String str3 = this.thumbnail;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i27 = (((i26 + i13) * 31) + this.position) * 31;
        String str4 = this.type;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int a11 = (((i27 + i14) * 31) + s.a(this.timeStamp)) * 31;
        String str5 = this.subtitleSelectId;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i28 = (a11 + i15) * 31;
        Long l11 = this.totalDuration;
        if (l11 == null) {
            i16 = 0;
        } else {
            i16 = l11.hashCode();
        }
        int i29 = (i28 + i16) * 31;
        Long l12 = this.subjectDurationSeconds;
        if (l12 == null) {
            i17 = 0;
        } else {
            i17 = l12.hashCode();
        }
        int i30 = (i29 + i17) * 31;
        String str6 = this.averageHueLight;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i31 = (i30 + i18) * 31;
        Integer num = this.subjectType;
        if (num == null) {
            i19 = 0;
        } else {
            i19 = num.hashCode();
        }
        int a12 = (((i31 + i19) * 31) + e.a(this.hasDelete)) * 31;
        String str7 = this.downloadUrl;
        if (str7 == null) {
            i20 = 0;
        } else {
            i20 = str7.hashCode();
        }
        int i32 = (a12 + i20) * 31;
        String str8 = this.downloadResid;
        if (str8 == null) {
            i21 = 0;
        } else {
            i21 = str8.hashCode();
        }
        int i33 = (i32 + i21) * 31;
        String str9 = this.downloadFilePath;
        if (str9 == null) {
            i22 = 0;
        } else {
            i22 = str9.hashCode();
        }
        int a13 = (((i33 + i22) * 31) + s.a(this.downloadSize)) * 31;
        Long l13 = this.lastAdStartTimeStamp;
        if (l13 == null) {
            i23 = 0;
        } else {
            i23 = l13.hashCode();
        }
        int i34 = (a13 + i23) * 31;
        Long l14 = this.lastAdEndTimeStamp;
        if (l14 != null) {
            i24 = l14.hashCode();
        }
        return ((((((i34 + i24) * 31) + e.a(this.rewardPlayed)) * 31) + e.a(this.rewardUnlock)) * 31) + e.a(this.rewardFree);
    }

    public final void setAverageHueLight(String str) {
        this.averageHueLight = str;
    }

    public final void setDownloadFilePath(String str) {
        this.downloadFilePath = str;
    }

    public final void setDownloadResid(String str) {
        this.downloadResid = str;
    }

    public final void setDownloadSize(long j11) {
        this.downloadSize = j11;
    }

    public final void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public final void setHasDelete(boolean z10) {
        this.hasDelete = z10;
    }

    public final void setLastAdEndTimeStamp(Long l11) {
        this.lastAdEndTimeStamp = l11;
    }

    public final void setLastAdStartTimeStamp(Long l11) {
        this.lastAdStartTimeStamp = l11;
    }

    public final void setPosition(int i11) {
        this.position = i11;
    }

    public final void setProgress(long j11) {
        this.progress = j11;
    }

    public final void setRewardFree(boolean z10) {
        this.rewardFree = z10;
    }

    public final void setRewardPlayed(boolean z10) {
        this.rewardPlayed = z10;
    }

    public final void setRewardUnlock(boolean z10) {
        this.rewardUnlock = z10;
    }

    public final void setSubjectDurationSeconds(Long l11) {
        this.subjectDurationSeconds = l11;
    }

    public final void setSubjectType(Integer num) {
        this.subjectType = num;
    }

    public final void setSubtitleSelectId(String str) {
        this.subtitleSelectId = str;
    }

    public final void setTimeStamp(long j11) {
        this.timeStamp = j11;
    }

    public final void setTotalDuration(Long l11) {
        this.totalDuration = l11;
    }

    public String toString() {
        String str = this.collectionId;
        String str2 = this.ugcVideoId;
        long j11 = this.progress;
        String str3 = this.title;
        String str4 = this.coverUrl;
        String str5 = this.thumbnail;
        int i11 = this.position;
        String str6 = this.type;
        long j12 = this.timeStamp;
        String str7 = this.subtitleSelectId;
        Long l11 = this.totalDuration;
        Long l12 = this.subjectDurationSeconds;
        String str8 = this.averageHueLight;
        Integer num = this.subjectType;
        boolean z10 = this.hasDelete;
        String str9 = this.downloadUrl;
        String str10 = this.downloadResid;
        Long l13 = l12;
        String str11 = this.downloadFilePath;
        long j13 = this.downloadSize;
        Long l14 = this.lastAdStartTimeStamp;
        Long l15 = this.lastAdEndTimeStamp;
        boolean z11 = this.rewardPlayed;
        boolean z12 = this.rewardUnlock;
        boolean z13 = this.rewardFree;
        return "ShortTvInnerPlayBean(collectionId=" + str + ", ugcVideoId=" + str2 + ", progress=" + j11 + ", title=" + str3 + ", coverUrl=" + str4 + ", thumbnail=" + str5 + ", position=" + i11 + ", type=" + str6 + ", timeStamp=" + j12 + ", subtitleSelectId=" + str7 + ", totalDuration=" + l11 + ", subjectDurationSeconds=" + l13 + ", averageHueLight=" + str8 + ", subjectType=" + num + ", hasDelete=" + z10 + ", downloadUrl=" + str9 + ", downloadResid=" + str10 + ", downloadFilePath=" + str11 + ", downloadSize=" + j13 + ", lastAdStartTimeStamp=" + l14 + ", lastAdEndTimeStamp=" + l15 + ", rewardPlayed=" + z11 + ", rewardUnlock=" + z12 + ", rewardFree=" + z13 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ShortTvInnerPlayBean(java.lang.String r34, java.lang.String r35, long r36, java.lang.String r38, java.lang.String r39, java.lang.String r40, int r41, java.lang.String r42, long r43, java.lang.String r45, java.lang.Long r46, java.lang.Long r47, java.lang.String r48, java.lang.Integer r49, boolean r50, java.lang.String r51, java.lang.String r52, java.lang.String r53, long r54, java.lang.Long r56, java.lang.Long r57, boolean r58, boolean r59, boolean r60, int r61, kotlin.jvm.internal.DefaultConstructorMarker r62) {
        /*
            r33 = this;
            r0 = r61
            r1 = r0 & 4
            r2 = 0
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            if (r1 == 0) goto L_0x000e
            r8 = r2
            goto L_0x0010
        L_0x000e:
            r8 = r36
        L_0x0010:
            r1 = r0 & 8
            r5 = 0
            if (r1 == 0) goto L_0x0017
            r10 = r5
            goto L_0x0019
        L_0x0017:
            r10 = r38
        L_0x0019:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x001f
            r11 = r5
            goto L_0x0021
        L_0x001f:
            r11 = r39
        L_0x0021:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0027
            r12 = r5
            goto L_0x0029
        L_0x0027:
            r12 = r40
        L_0x0029:
            r1 = r0 & 64
            r6 = 0
            if (r1 == 0) goto L_0x0030
            r13 = r6
            goto L_0x0032
        L_0x0030:
            r13 = r41
        L_0x0032:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0038
            r14 = r5
            goto L_0x003a
        L_0x0038:
            r14 = r42
        L_0x003a:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0040
            r15 = r2
            goto L_0x0042
        L_0x0040:
            r15 = r43
        L_0x0042:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x0049
            r17 = r5
            goto L_0x004b
        L_0x0049:
            r17 = r45
        L_0x004b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0052
            r18 = r4
            goto L_0x0054
        L_0x0052:
            r18 = r46
        L_0x0054:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x005b
            r19 = r4
            goto L_0x005d
        L_0x005b:
            r19 = r47
        L_0x005d:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0064
            r20 = r5
            goto L_0x0066
        L_0x0064:
            r20 = r48
        L_0x0066:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L_0x0072
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r21 = r1
            goto L_0x0074
        L_0x0072:
            r21 = r49
        L_0x0074:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x007b
            r22 = r6
            goto L_0x007d
        L_0x007b:
            r22 = r50
        L_0x007d:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0086
            r23 = r5
            goto L_0x0088
        L_0x0086:
            r23 = r51
        L_0x0088:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0090
            r24 = r5
            goto L_0x0092
        L_0x0090:
            r24 = r52
        L_0x0092:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x009a
            r25 = r5
            goto L_0x009c
        L_0x009a:
            r25 = r53
        L_0x009c:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00a4
            r26 = r2
            goto L_0x00a6
        L_0x00a4:
            r26 = r54
        L_0x00a6:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00ae
            r28 = r5
            goto L_0x00b0
        L_0x00ae:
            r28 = r56
        L_0x00b0:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00b8
            r29 = r5
            goto L_0x00ba
        L_0x00b8:
            r29 = r57
        L_0x00ba:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00c2
            r30 = r6
            goto L_0x00c4
        L_0x00c2:
            r30 = r58
        L_0x00c4:
            r1 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00cc
            r31 = r6
            goto L_0x00ce
        L_0x00cc:
            r31 = r59
        L_0x00ce:
            r1 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x00d6
            r32 = r6
            goto L_0x00d8
        L_0x00d6:
            r32 = r60
        L_0x00d8:
            r5 = r33
            r6 = r34
            r7 = r35
            r5.<init>(r6, r7, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean.<init>(java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, long, java.lang.String, java.lang.Long, java.lang.Long, java.lang.String, java.lang.Integer, boolean, java.lang.String, java.lang.String, java.lang.String, long, java.lang.Long, java.lang.Long, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
