package com.transsion.baselib.db.video;

import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bg\b\b\u0018\u00002\u00020\u0001BÁ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\u001c\b\u0003\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0015\u0012\b\b\u0002\u0010 \u001a\u00020\u0015\u0012\b\b\u0002\u0010!\u001a\u00020\u0015\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b#\u0010$J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0006HÆ\u0003J\t\u0010e\u001a\u00020\u0006HÆ\u0003J\t\u0010f\u001a\u00020\tHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010k\u001a\u00020\tHÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010n\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00109J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010p\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010BJ\t\u0010q\u001a\u00020\u0015HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010u\u001a\u00020\tHÆ\u0003J\u001d\u0010v\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u001cHÆ\u0003J\u0010\u0010w\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010x\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00109J\t\u0010y\u001a\u00020\u0015HÆ\u0003J\t\u0010z\u001a\u00020\u0015HÆ\u0003J\t\u0010{\u001a\u00020\u0015HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÌ\u0002\u0010}\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0019\u001a\u00020\t2\u001c\b\u0003\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u001f\u001a\u00020\u00152\b\b\u0002\u0010 \u001a\u00020\u00152\b\b\u0002\u0010!\u001a\u00020\u00152\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010~J\u0014\u0010\u001a\u00020\u00152\t\u0010\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0001\u001a\u00020\u0006HÖ\u0001J\n\u0010\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u001a\u0010\u000e\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010&\"\u0004\b6\u00107R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010&\"\u0004\b@\u00107R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010\u0016\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010&\"\u0004\bK\u00107R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010&\"\u0004\bM\u00107R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010&\"\u0004\bO\u00107R\u001a\u0010\u0019\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010,\"\u0004\bQ\u0010.R.\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\bV\u00109\"\u0004\bW\u0010;R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\bX\u00109\"\u0004\bY\u0010;R\u001a\u0010\u001f\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010G\"\u0004\b[\u0010IR\u001a\u0010 \u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010G\"\u0004\b]\u0010IR\u001a\u0010!\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010G\"\u0004\b_\u0010IR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010&\"\u0004\ba\u00107¨\u0006\u0001"}, d2 = {"Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "", "subjectId", "", "id", "ep", "", "se", "progress", "", "title", "coverUrl", "thumbnail", "videoUrl", "timeStamp", "subtitleSelectId", "totalDuration", "subjectDurationSeconds", "averageHueLight", "subjectType", "hasDelete", "", "playMode", "downloadUrl", "downloadFilePath", "downloadSize", "dubs", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "lastAdStartTimeStamp", "lastAdEndTimeStamp", "rewardPlayed", "rewardUnlock", "rewardFree", "ops", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/ArrayList;Ljava/lang/Long;Ljava/lang/Long;ZZZLjava/lang/String;)V", "getSubjectId", "()Ljava/lang/String;", "getId", "getEp", "()I", "getSe", "getProgress", "()J", "setProgress", "(J)V", "getTitle", "getCoverUrl", "getThumbnail", "getVideoUrl", "getTimeStamp", "setTimeStamp", "getSubtitleSelectId", "setSubtitleSelectId", "(Ljava/lang/String;)V", "getTotalDuration", "()Ljava/lang/Long;", "setTotalDuration", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getSubjectDurationSeconds", "setSubjectDurationSeconds", "getAverageHueLight", "setAverageHueLight", "getSubjectType", "()Ljava/lang/Integer;", "setSubjectType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getHasDelete", "()Z", "setHasDelete", "(Z)V", "getPlayMode", "setPlayMode", "getDownloadUrl", "setDownloadUrl", "getDownloadFilePath", "setDownloadFilePath", "getDownloadSize", "setDownloadSize", "getDubs", "()Ljava/util/ArrayList;", "setDubs", "(Ljava/util/ArrayList;)V", "getLastAdStartTimeStamp", "setLastAdStartTimeStamp", "getLastAdEndTimeStamp", "setLastAdEndTimeStamp", "getRewardPlayed", "setRewardPlayed", "getRewardUnlock", "setRewardUnlock", "getRewardFree", "setRewardFree", "getOps", "setOps", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "(Ljava/lang/String;Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/ArrayList;Ljava/lang/Long;Ljava/lang/Long;ZZZLjava/lang/String;)Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "equals", "other", "hashCode", "toString", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class VideoDetailPlayBean {
    private String averageHueLight;
    private final String coverUrl;
    private String downloadFilePath;
    private long downloadSize;
    private String downloadUrl;
    private ArrayList<String> dubs;

    /* renamed from: ep  reason: collision with root package name */
    private final int f52366ep;
    private boolean hasDelete;

    /* renamed from: id  reason: collision with root package name */
    private final String f52367id;
    private Long lastAdEndTimeStamp;
    private Long lastAdStartTimeStamp;
    private String ops;
    private String playMode;
    private long progress;
    private boolean rewardFree;
    private boolean rewardPlayed;
    private boolean rewardUnlock;

    /* renamed from: se  reason: collision with root package name */
    private final int f52368se;
    private Long subjectDurationSeconds;
    private final String subjectId;
    private Integer subjectType;
    private String subtitleSelectId;
    private final String thumbnail;
    private long timeStamp;
    private final String title;
    private Long totalDuration;
    private final String videoUrl;

    public VideoDetailPlayBean(String str, String str2, int i11, int i12, long j11, String str3, String str4, String str5, String str6, long j12, String str7, Long l11, Long l12, String str8, Integer num, boolean z10, String str9, String str10, String str11, long j13, ArrayList<String> arrayList, Long l13, Long l14, boolean z11, boolean z12, boolean z13, String str12) {
        String str13 = str9;
        Intrinsics.h(str, "subjectId");
        Intrinsics.h(str2, "id");
        Intrinsics.h(str13, "playMode");
        this.subjectId = str;
        this.f52367id = str2;
        this.f52366ep = i11;
        this.f52368se = i12;
        this.progress = j11;
        this.title = str3;
        this.coverUrl = str4;
        this.thumbnail = str5;
        this.videoUrl = str6;
        this.timeStamp = j12;
        this.subtitleSelectId = str7;
        this.totalDuration = l11;
        this.subjectDurationSeconds = l12;
        this.averageHueLight = str8;
        this.subjectType = num;
        this.hasDelete = z10;
        this.playMode = str13;
        this.downloadUrl = str10;
        this.downloadFilePath = str11;
        this.downloadSize = j13;
        this.dubs = arrayList;
        this.lastAdStartTimeStamp = l13;
        this.lastAdEndTimeStamp = l14;
        this.rewardPlayed = z11;
        this.rewardUnlock = z12;
        this.rewardFree = z13;
        this.ops = str12;
    }

    public static /* synthetic */ VideoDetailPlayBean copy$default(VideoDetailPlayBean videoDetailPlayBean, String str, String str2, int i11, int i12, long j11, String str3, String str4, String str5, String str6, long j12, String str7, Long l11, Long l12, String str8, Integer num, boolean z10, String str9, String str10, String str11, long j13, ArrayList arrayList, Long l13, Long l14, boolean z11, boolean z12, boolean z13, String str12, int i13, Object obj) {
        VideoDetailPlayBean videoDetailPlayBean2 = videoDetailPlayBean;
        int i14 = i13;
        return videoDetailPlayBean.copy((i14 & 1) != 0 ? videoDetailPlayBean2.subjectId : str, (i14 & 2) != 0 ? videoDetailPlayBean2.f52367id : str2, (i14 & 4) != 0 ? videoDetailPlayBean2.f52366ep : i11, (i14 & 8) != 0 ? videoDetailPlayBean2.f52368se : i12, (i14 & 16) != 0 ? videoDetailPlayBean2.progress : j11, (i14 & 32) != 0 ? videoDetailPlayBean2.title : str3, (i14 & 64) != 0 ? videoDetailPlayBean2.coverUrl : str4, (i14 & 128) != 0 ? videoDetailPlayBean2.thumbnail : str5, (i14 & 256) != 0 ? videoDetailPlayBean2.videoUrl : str6, (i14 & 512) != 0 ? videoDetailPlayBean2.timeStamp : j12, (i14 & 1024) != 0 ? videoDetailPlayBean2.subtitleSelectId : str7, (i14 & 2048) != 0 ? videoDetailPlayBean2.totalDuration : l11, (i14 & 4096) != 0 ? videoDetailPlayBean2.subjectDurationSeconds : l12, (i14 & 8192) != 0 ? videoDetailPlayBean2.averageHueLight : str8, (i14 & 16384) != 0 ? videoDetailPlayBean2.subjectType : num, (i14 & 32768) != 0 ? videoDetailPlayBean2.hasDelete : z10, (i14 & 65536) != 0 ? videoDetailPlayBean2.playMode : str9, (i14 & 131072) != 0 ? videoDetailPlayBean2.downloadUrl : str10, (i14 & 262144) != 0 ? videoDetailPlayBean2.downloadFilePath : str11, (i14 & 524288) != 0 ? videoDetailPlayBean2.downloadSize : j13, (i14 & 1048576) != 0 ? videoDetailPlayBean2.dubs : arrayList, (2097152 & i14) != 0 ? videoDetailPlayBean2.lastAdStartTimeStamp : l13, (i14 & 4194304) != 0 ? videoDetailPlayBean2.lastAdEndTimeStamp : l14, (i14 & 8388608) != 0 ? videoDetailPlayBean2.rewardPlayed : z11, (i14 & 16777216) != 0 ? videoDetailPlayBean2.rewardUnlock : z12, (i14 & ASTNode.PCTX_STORED) != 0 ? videoDetailPlayBean2.rewardFree : z13, (i14 & 67108864) != 0 ? videoDetailPlayBean2.ops : str12);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final long component10() {
        return this.timeStamp;
    }

    public final String component11() {
        return this.subtitleSelectId;
    }

    public final Long component12() {
        return this.totalDuration;
    }

    public final Long component13() {
        return this.subjectDurationSeconds;
    }

    public final String component14() {
        return this.averageHueLight;
    }

    public final Integer component15() {
        return this.subjectType;
    }

    public final boolean component16() {
        return this.hasDelete;
    }

    public final String component17() {
        return this.playMode;
    }

    public final String component18() {
        return this.downloadUrl;
    }

    public final String component19() {
        return this.downloadFilePath;
    }

    public final String component2() {
        return this.f52367id;
    }

    public final long component20() {
        return this.downloadSize;
    }

    public final ArrayList<String> component21() {
        return this.dubs;
    }

    public final Long component22() {
        return this.lastAdStartTimeStamp;
    }

    public final Long component23() {
        return this.lastAdEndTimeStamp;
    }

    public final boolean component24() {
        return this.rewardPlayed;
    }

    public final boolean component25() {
        return this.rewardUnlock;
    }

    public final boolean component26() {
        return this.rewardFree;
    }

    public final String component27() {
        return this.ops;
    }

    public final int component3() {
        return this.f52366ep;
    }

    public final int component4() {
        return this.f52368se;
    }

    public final long component5() {
        return this.progress;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.coverUrl;
    }

    public final String component8() {
        return this.thumbnail;
    }

    public final String component9() {
        return this.videoUrl;
    }

    public final VideoDetailPlayBean copy(String str, String str2, int i11, int i12, long j11, String str3, String str4, String str5, String str6, long j12, String str7, Long l11, Long l12, String str8, Integer num, boolean z10, String str9, String str10, String str11, long j13, ArrayList<String> arrayList, Long l13, Long l14, boolean z11, boolean z12, boolean z13, String str12) {
        String str13 = str;
        Intrinsics.h(str13, "subjectId");
        Intrinsics.h(str2, "id");
        Intrinsics.h(str9, "playMode");
        return new VideoDetailPlayBean(str13, str2, i11, i12, j11, str3, str4, str5, str6, j12, str7, l11, l12, str8, num, z10, str9, str10, str11, j13, arrayList, l13, l14, z11, z12, z13, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoDetailPlayBean)) {
            return false;
        }
        VideoDetailPlayBean videoDetailPlayBean = (VideoDetailPlayBean) obj;
        if (Intrinsics.c(this.subjectId, videoDetailPlayBean.subjectId) && Intrinsics.c(this.f52367id, videoDetailPlayBean.f52367id) && this.f52366ep == videoDetailPlayBean.f52366ep && this.f52368se == videoDetailPlayBean.f52368se && this.progress == videoDetailPlayBean.progress && Intrinsics.c(this.title, videoDetailPlayBean.title) && Intrinsics.c(this.coverUrl, videoDetailPlayBean.coverUrl) && Intrinsics.c(this.thumbnail, videoDetailPlayBean.thumbnail) && Intrinsics.c(this.videoUrl, videoDetailPlayBean.videoUrl) && this.timeStamp == videoDetailPlayBean.timeStamp && Intrinsics.c(this.subtitleSelectId, videoDetailPlayBean.subtitleSelectId) && Intrinsics.c(this.totalDuration, videoDetailPlayBean.totalDuration) && Intrinsics.c(this.subjectDurationSeconds, videoDetailPlayBean.subjectDurationSeconds) && Intrinsics.c(this.averageHueLight, videoDetailPlayBean.averageHueLight) && Intrinsics.c(this.subjectType, videoDetailPlayBean.subjectType) && this.hasDelete == videoDetailPlayBean.hasDelete && Intrinsics.c(this.playMode, videoDetailPlayBean.playMode) && Intrinsics.c(this.downloadUrl, videoDetailPlayBean.downloadUrl) && Intrinsics.c(this.downloadFilePath, videoDetailPlayBean.downloadFilePath) && this.downloadSize == videoDetailPlayBean.downloadSize && Intrinsics.c(this.dubs, videoDetailPlayBean.dubs) && Intrinsics.c(this.lastAdStartTimeStamp, videoDetailPlayBean.lastAdStartTimeStamp) && Intrinsics.c(this.lastAdEndTimeStamp, videoDetailPlayBean.lastAdEndTimeStamp) && this.rewardPlayed == videoDetailPlayBean.rewardPlayed && this.rewardUnlock == videoDetailPlayBean.rewardUnlock && this.rewardFree == videoDetailPlayBean.rewardFree && Intrinsics.c(this.ops, videoDetailPlayBean.ops)) {
            return true;
        }
        return false;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDownloadFilePath() {
        return this.downloadFilePath;
    }

    public final long getDownloadSize() {
        return this.downloadSize;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final ArrayList<String> getDubs() {
        return this.dubs;
    }

    public final int getEp() {
        return this.f52366ep;
    }

    public final boolean getHasDelete() {
        return this.hasDelete;
    }

    public final String getId() {
        return this.f52367id;
    }

    public final Long getLastAdEndTimeStamp() {
        return this.lastAdEndTimeStamp;
    }

    public final Long getLastAdStartTimeStamp() {
        return this.lastAdStartTimeStamp;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPlayMode() {
        return this.playMode;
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

    public final int getSe() {
        return this.f52368se;
    }

    public final Long getSubjectDurationSeconds() {
        return this.subjectDurationSeconds;
    }

    public final String getSubjectId() {
        return this.subjectId;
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

    public final String getVideoUrl() {
        return this.videoUrl;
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
        int hashCode = ((((((((this.subjectId.hashCode() * 31) + this.f52367id.hashCode()) * 31) + this.f52366ep) * 31) + this.f52368se) * 31) + s.a(this.progress)) * 31;
        String str = this.title;
        int i25 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i26 = (hashCode + i11) * 31;
        String str2 = this.coverUrl;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i27 = (i26 + i12) * 31;
        String str3 = this.thumbnail;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i28 = (i27 + i13) * 31;
        String str4 = this.videoUrl;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int a11 = (((i28 + i14) * 31) + s.a(this.timeStamp)) * 31;
        String str5 = this.subtitleSelectId;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i29 = (a11 + i15) * 31;
        Long l11 = this.totalDuration;
        if (l11 == null) {
            i16 = 0;
        } else {
            i16 = l11.hashCode();
        }
        int i30 = (i29 + i16) * 31;
        Long l12 = this.subjectDurationSeconds;
        if (l12 == null) {
            i17 = 0;
        } else {
            i17 = l12.hashCode();
        }
        int i31 = (i30 + i17) * 31;
        String str6 = this.averageHueLight;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i32 = (i31 + i18) * 31;
        Integer num = this.subjectType;
        if (num == null) {
            i19 = 0;
        } else {
            i19 = num.hashCode();
        }
        int a12 = (((((i32 + i19) * 31) + e.a(this.hasDelete)) * 31) + this.playMode.hashCode()) * 31;
        String str7 = this.downloadUrl;
        if (str7 == null) {
            i20 = 0;
        } else {
            i20 = str7.hashCode();
        }
        int i33 = (a12 + i20) * 31;
        String str8 = this.downloadFilePath;
        if (str8 == null) {
            i21 = 0;
        } else {
            i21 = str8.hashCode();
        }
        int a13 = (((i33 + i21) * 31) + s.a(this.downloadSize)) * 31;
        ArrayList<String> arrayList = this.dubs;
        if (arrayList == null) {
            i22 = 0;
        } else {
            i22 = arrayList.hashCode();
        }
        int i34 = (a13 + i22) * 31;
        Long l13 = this.lastAdStartTimeStamp;
        if (l13 == null) {
            i23 = 0;
        } else {
            i23 = l13.hashCode();
        }
        int i35 = (i34 + i23) * 31;
        Long l14 = this.lastAdEndTimeStamp;
        if (l14 == null) {
            i24 = 0;
        } else {
            i24 = l14.hashCode();
        }
        int a14 = (((((((i35 + i24) * 31) + e.a(this.rewardPlayed)) * 31) + e.a(this.rewardUnlock)) * 31) + e.a(this.rewardFree)) * 31;
        String str9 = this.ops;
        if (str9 != null) {
            i25 = str9.hashCode();
        }
        return a14 + i25;
    }

    public final void setAverageHueLight(String str) {
        this.averageHueLight = str;
    }

    public final void setDownloadFilePath(String str) {
        this.downloadFilePath = str;
    }

    public final void setDownloadSize(long j11) {
        this.downloadSize = j11;
    }

    public final void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public final void setDubs(ArrayList<String> arrayList) {
        this.dubs = arrayList;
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

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPlayMode(String str) {
        Intrinsics.h(str, "<set-?>");
        this.playMode = str;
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
        String str = this.subjectId;
        String str2 = this.f52367id;
        int i11 = this.f52366ep;
        int i12 = this.f52368se;
        long j11 = this.progress;
        String str3 = this.title;
        String str4 = this.coverUrl;
        String str5 = this.thumbnail;
        String str6 = this.videoUrl;
        long j12 = this.timeStamp;
        String str7 = this.subtitleSelectId;
        Long l11 = this.totalDuration;
        Long l12 = this.subjectDurationSeconds;
        String str8 = this.averageHueLight;
        Integer num = this.subjectType;
        boolean z10 = this.hasDelete;
        String str9 = this.playMode;
        String str10 = this.downloadUrl;
        Long l13 = l11;
        String str11 = this.downloadFilePath;
        long j13 = this.downloadSize;
        ArrayList<String> arrayList = this.dubs;
        Long l14 = this.lastAdStartTimeStamp;
        Long l15 = this.lastAdEndTimeStamp;
        boolean z11 = this.rewardPlayed;
        boolean z12 = this.rewardUnlock;
        boolean z13 = this.rewardFree;
        String str12 = this.ops;
        return "VideoDetailPlayBean(subjectId=" + str + ", id=" + str2 + ", ep=" + i11 + ", se=" + i12 + ", progress=" + j11 + ", title=" + str3 + ", coverUrl=" + str4 + ", thumbnail=" + str5 + ", videoUrl=" + str6 + ", timeStamp=" + j12 + ", subtitleSelectId=" + str7 + ", totalDuration=" + l13 + ", subjectDurationSeconds=" + l12 + ", averageHueLight=" + str8 + ", subjectType=" + num + ", hasDelete=" + z10 + ", playMode=" + str9 + ", downloadUrl=" + str10 + ", downloadFilePath=" + str11 + ", downloadSize=" + j13 + ", dubs=" + arrayList + ", lastAdStartTimeStamp=" + l14 + ", lastAdEndTimeStamp=" + l15 + ", rewardPlayed=" + z11 + ", rewardUnlock=" + z12 + ", rewardFree=" + z13 + ", ops=" + str12 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ VideoDetailPlayBean(java.lang.String r35, java.lang.String r36, int r37, int r38, long r39, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, long r45, java.lang.String r47, java.lang.Long r48, java.lang.Long r49, java.lang.String r50, java.lang.Integer r51, boolean r52, java.lang.String r53, java.lang.String r54, java.lang.String r55, long r56, java.util.ArrayList r58, java.lang.Long r59, java.lang.Long r60, boolean r61, boolean r62, boolean r63, java.lang.String r64, int r65, kotlin.jvm.internal.DefaultConstructorMarker r66) {
        /*
            r34 = this;
            r0 = r65
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r6 = r2
            goto L_0x000b
        L_0x0009:
            r6 = r37
        L_0x000b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0011
            r7 = r2
            goto L_0x0013
        L_0x0011:
            r7 = r38
        L_0x0013:
            r1 = r0 & 16
            r3 = 0
            if (r1 == 0) goto L_0x001b
            r8 = r3
            goto L_0x001d
        L_0x001b:
            r8 = r39
        L_0x001d:
            r1 = r0 & 32
            r5 = 0
            if (r1 == 0) goto L_0x0024
            r10 = r5
            goto L_0x0026
        L_0x0024:
            r10 = r41
        L_0x0026:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x002c
            r11 = r5
            goto L_0x002e
        L_0x002c:
            r11 = r42
        L_0x002e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0034
            r12 = r5
            goto L_0x0036
        L_0x0034:
            r12 = r43
        L_0x0036:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x003c
            r13 = r5
            goto L_0x003e
        L_0x003c:
            r13 = r44
        L_0x003e:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x0044
            r14 = r3
            goto L_0x0046
        L_0x0044:
            r14 = r45
        L_0x0046:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x004d
            r16 = r5
            goto L_0x004f
        L_0x004d:
            r16 = r47
        L_0x004f:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x005a
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r17 = r1
            goto L_0x005c
        L_0x005a:
            r17 = r48
        L_0x005c:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0067
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r18 = r1
            goto L_0x0069
        L_0x0067:
            r18 = r49
        L_0x0069:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L_0x0070
            r19 = r5
            goto L_0x0072
        L_0x0070:
            r19 = r50
        L_0x0072:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x007e
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r20 = r1
            goto L_0x0080
        L_0x007e:
            r20 = r51
        L_0x0080:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0089
            r21 = r2
            goto L_0x008b
        L_0x0089:
            r21 = r52
        L_0x008b:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0099
            com.transsion.baselib.utils.PlayMode r1 = com.transsion.baselib.utils.PlayMode.STREAM
            java.lang.String r1 = r1.getValue()
            r22 = r1
            goto L_0x009b
        L_0x0099:
            r22 = r53
        L_0x009b:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00a3
            r23 = r5
            goto L_0x00a5
        L_0x00a3:
            r23 = r54
        L_0x00a5:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00ad
            r24 = r5
            goto L_0x00af
        L_0x00ad:
            r24 = r55
        L_0x00af:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00b7
            r25 = r3
            goto L_0x00b9
        L_0x00b7:
            r25 = r56
        L_0x00b9:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00c1
            r27 = r5
            goto L_0x00c3
        L_0x00c1:
            r27 = r58
        L_0x00c3:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00cb
            r28 = r5
            goto L_0x00cd
        L_0x00cb:
            r28 = r59
        L_0x00cd:
            r1 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00d5
            r29 = r5
            goto L_0x00d7
        L_0x00d5:
            r29 = r60
        L_0x00d7:
            r1 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00df
            r30 = r2
            goto L_0x00e1
        L_0x00df:
            r30 = r61
        L_0x00e1:
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00e9
            r31 = r2
            goto L_0x00eb
        L_0x00e9:
            r31 = r62
        L_0x00eb:
            r1 = 33554432(0x2000000, float:9.403955E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00f3
            r32 = r2
            goto L_0x00f5
        L_0x00f3:
            r32 = r63
        L_0x00f5:
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x00fd
            r33 = r5
            goto L_0x00ff
        L_0x00fd:
            r33 = r64
        L_0x00ff:
            r3 = r34
            r4 = r35
            r5 = r36
            r3.<init>(r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r27, r28, r29, r30, r31, r32, r33)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.VideoDetailPlayBean.<init>(java.lang.String, java.lang.String, int, int, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, java.lang.String, java.lang.Long, java.lang.Long, java.lang.String, java.lang.Integer, boolean, java.lang.String, java.lang.String, java.lang.String, long, java.util.ArrayList, java.lang.Long, java.lang.Long, boolean, boolean, boolean, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
