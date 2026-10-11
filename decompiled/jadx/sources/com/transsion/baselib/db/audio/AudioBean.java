package com.transsion.baselib.db.audio;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b+\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b:\b\b\u0018\u0000 q2\u00020\u0001:\u0001rBã\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0012\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b&\u0010\u001fJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b'\u0010\u001fJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001cJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001cJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001cJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001cJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001cJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001cJ\u0010\u0010.\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001cJ\u0010\u00101\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b1\u0010/J\u0010\u00102\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b2\u0010/Jø\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010\u001cJ\u0010\u00106\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b6\u0010/J\u001a\u0010:\u001a\u0002092\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b:\u0010;R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010?R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010<\u001a\u0004\b@\u0010\u001c\"\u0004\bA\u0010?R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010B\u001a\u0004\bC\u0010\u001f\"\u0004\bD\u0010ER$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010B\u001a\u0004\bF\u0010\u001f\"\u0004\bG\u0010ER$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010<\u001a\u0004\bH\u0010\u001c\"\u0004\bI\u0010?R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010<\u001a\u0004\bJ\u0010\u001c\"\u0004\bK\u0010?R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010<\u001a\u0004\bL\u0010\u001c\"\u0004\bM\u0010?R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010N\u001a\u0004\bO\u0010%\"\u0004\bP\u0010QR$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010B\u001a\u0004\bR\u0010\u001f\"\u0004\bS\u0010ER$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010B\u001a\u0004\bT\u0010\u001f\"\u0004\bU\u0010ER$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010<\u001a\u0004\bV\u0010\u001c\"\u0004\bW\u0010?R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010<\u001a\u0004\bX\u0010\u001c\"\u0004\bY\u0010?R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010<\u001a\u0004\bZ\u0010\u001c\"\u0004\b[\u0010?R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010<\u001a\u0004\b\\\u0010\u001c\"\u0004\b]\u0010?R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010<\u001a\u0004\b^\u0010\u001c\"\u0004\b_\u0010?R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010<\u001a\u0004\b`\u0010\u001c\"\u0004\ba\u0010?R\"\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010b\u001a\u0004\bc\u0010/\"\u0004\bd\u0010eR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010<\u001a\u0004\bf\u0010\u001c\"\u0004\bg\u0010?R\"\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010b\u001a\u0004\bh\u0010/\"\u0004\bi\u0010eR\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010b\u001a\u0004\bj\u0010/\"\u0004\bk\u0010eR\"\u0010l\u001a\u0002098\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bl\u0010n\"\u0004\bo\u0010p¨\u0006s"}, d2 = {"Lcom/transsion/baselib/db/audio/AudioBean;", "Ljava/io/Serializable;", "", "audioUrl", "cover", "", "duration", "size", "url", "title", "desc", "", "bitrate", "updateTimeStamp", "readProcess", "localPath", "ops", "resourceId", "postId", "subjectId", "groupId", "status", "subjectTitle", "se", "ep", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;II)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Long;", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Integer;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "()I", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;II)Lcom/transsion/baselib/db/audio/AudioBean;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAudioUrl", "setAudioUrl", "(Ljava/lang/String;)V", "getCover", "setCover", "Ljava/lang/Long;", "getDuration", "setDuration", "(Ljava/lang/Long;)V", "getSize", "setSize", "getUrl", "setUrl", "getTitle", "setTitle", "getDesc", "setDesc", "Ljava/lang/Integer;", "getBitrate", "setBitrate", "(Ljava/lang/Integer;)V", "getUpdateTimeStamp", "setUpdateTimeStamp", "getReadProcess", "setReadProcess", "getLocalPath", "setLocalPath", "getOps", "setOps", "getResourceId", "setResourceId", "getPostId", "setPostId", "getSubjectId", "setSubjectId", "getGroupId", "setGroupId", "I", "getStatus", "setStatus", "(I)V", "getSubjectTitle", "setSubjectTitle", "getSe", "setSe", "getEp", "setEp", "isChangeToLocalPath", "Z", "()Z", "setChangeToLocalPath", "(Z)V", "Companion", "a", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class AudioBean implements Serializable {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int STATUS_ERROR = 7;
    public static final int STATUS_FINISHED = 6;
    public static final int STATUS_NONE = 0;
    public static final int STATUS_NO_OPEN = 1;
    public static final int STATUS_PAUSED = 4;
    public static final int STATUS_PLAYING = 3;
    private String audioUrl;
    private Integer bitrate;
    private String cover;
    private String desc;
    private Long duration;

    /* renamed from: ep  reason: collision with root package name */
    private int f1638ep;
    private String groupId;
    private boolean isChangeToLocalPath;
    private String localPath;
    private String ops;
    private String postId;
    private Long readProcess;
    private String resourceId;

    /* renamed from: se  reason: collision with root package name */
    private int f1639se;
    private Long size;
    private int status;
    private String subjectId;
    private String subjectTitle;
    private String title;
    private Long updateTimeStamp;
    private String url;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AudioBean(String str, String str2, Long l11, Long l12, String str3, String str4, String str5, Integer num, Long l13, Long l14, String str6, String str7, String str8, String str9, String str10, String str11, int i11, String str12, int i12, int i13) {
        Intrinsics.h(str, "audioUrl");
        this.audioUrl = str;
        this.cover = str2;
        this.duration = l11;
        this.size = l12;
        this.url = str3;
        this.title = str4;
        this.desc = str5;
        this.bitrate = num;
        this.updateTimeStamp = l13;
        this.readProcess = l14;
        this.localPath = str6;
        this.ops = str7;
        this.resourceId = str8;
        this.postId = str9;
        this.subjectId = str10;
        this.groupId = str11;
        this.status = i11;
        this.subjectTitle = str12;
        this.f1639se = i12;
        this.f1638ep = i13;
    }

    public static /* synthetic */ AudioBean copy$default(AudioBean audioBean, String str, String str2, Long l11, Long l12, String str3, String str4, String str5, Integer num, Long l13, Long l14, String str6, String str7, String str8, String str9, String str10, String str11, int i11, String str12, int i12, int i13, int i14, Object obj) {
        AudioBean audioBean2 = audioBean;
        int i15 = i14;
        return audioBean.copy((i15 & 1) != 0 ? audioBean2.audioUrl : str, (i15 & 2) != 0 ? audioBean2.cover : str2, (i15 & 4) != 0 ? audioBean2.duration : l11, (i15 & 8) != 0 ? audioBean2.size : l12, (i15 & 16) != 0 ? audioBean2.url : str3, (i15 & 32) != 0 ? audioBean2.title : str4, (i15 & 64) != 0 ? audioBean2.desc : str5, (i15 & 128) != 0 ? audioBean2.bitrate : num, (i15 & 256) != 0 ? audioBean2.updateTimeStamp : l13, (i15 & 512) != 0 ? audioBean2.readProcess : l14, (i15 & 1024) != 0 ? audioBean2.localPath : str6, (i15 & 2048) != 0 ? audioBean2.ops : str7, (i15 & 4096) != 0 ? audioBean2.resourceId : str8, (i15 & 8192) != 0 ? audioBean2.postId : str9, (i15 & 16384) != 0 ? audioBean2.subjectId : str10, (i15 & 32768) != 0 ? audioBean2.groupId : str11, (i15 & 65536) != 0 ? audioBean2.status : i11, (i15 & 131072) != 0 ? audioBean2.subjectTitle : str12, (i15 & 262144) != 0 ? audioBean2.f1639se : i12, (i15 & 524288) != 0 ? audioBean2.f1638ep : i13);
    }

    public final String component1() {
        return this.audioUrl;
    }

    public final Long component10() {
        return this.readProcess;
    }

    public final String component11() {
        return this.localPath;
    }

    public final String component12() {
        return this.ops;
    }

    public final String component13() {
        return this.resourceId;
    }

    public final String component14() {
        return this.postId;
    }

    public final String component15() {
        return this.subjectId;
    }

    public final String component16() {
        return this.groupId;
    }

    public final int component17() {
        return this.status;
    }

    public final String component18() {
        return this.subjectTitle;
    }

    public final int component19() {
        return this.f1639se;
    }

    public final String component2() {
        return this.cover;
    }

    public final int component20() {
        return this.f1638ep;
    }

    public final Long component3() {
        return this.duration;
    }

    public final Long component4() {
        return this.size;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.desc;
    }

    public final Integer component8() {
        return this.bitrate;
    }

    public final Long component9() {
        return this.updateTimeStamp;
    }

    public final AudioBean copy(String str, String str2, Long l11, Long l12, String str3, String str4, String str5, Integer num, Long l13, Long l14, String str6, String str7, String str8, String str9, String str10, String str11, int i11, String str12, int i12, int i13) {
        String str13 = str;
        String str14 = str13;
        Intrinsics.h(str13, "audioUrl");
        return new AudioBean(str13, str2, l11, l12, str3, str4, str5, num, l13, l14, str6, str7, str8, str9, str10, str11, i11, str12, i12, i13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioBean)) {
            return false;
        }
        AudioBean audioBean = (AudioBean) obj;
        if (Intrinsics.c(this.audioUrl, audioBean.audioUrl) && Intrinsics.c(this.cover, audioBean.cover) && Intrinsics.c(this.duration, audioBean.duration) && Intrinsics.c(this.size, audioBean.size) && Intrinsics.c(this.url, audioBean.url) && Intrinsics.c(this.title, audioBean.title) && Intrinsics.c(this.desc, audioBean.desc) && Intrinsics.c(this.bitrate, audioBean.bitrate) && Intrinsics.c(this.updateTimeStamp, audioBean.updateTimeStamp) && Intrinsics.c(this.readProcess, audioBean.readProcess) && Intrinsics.c(this.localPath, audioBean.localPath) && Intrinsics.c(this.ops, audioBean.ops) && Intrinsics.c(this.resourceId, audioBean.resourceId) && Intrinsics.c(this.postId, audioBean.postId) && Intrinsics.c(this.subjectId, audioBean.subjectId) && Intrinsics.c(this.groupId, audioBean.groupId) && this.status == audioBean.status && Intrinsics.c(this.subjectTitle, audioBean.subjectTitle) && this.f1639se == audioBean.f1639se && this.f1638ep == audioBean.f1638ep) {
            return true;
        }
        return false;
    }

    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final int getEp() {
        return this.f1638ep;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final Long getReadProcess() {
        return this.readProcess;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getSe() {
        return this.f1639se;
    }

    public final Long getSize() {
        return this.size;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubjectTitle() {
        return this.subjectTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public final String getUrl() {
        return this.url;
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
        int hashCode = this.audioUrl.hashCode() * 31;
        String str = this.cover;
        int i26 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i27 = (hashCode + i11) * 31;
        Long l11 = this.duration;
        if (l11 == null) {
            i12 = 0;
        } else {
            i12 = l11.hashCode();
        }
        int i28 = (i27 + i12) * 31;
        Long l12 = this.size;
        if (l12 == null) {
            i13 = 0;
        } else {
            i13 = l12.hashCode();
        }
        int i29 = (i28 + i13) * 31;
        String str2 = this.url;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = str2.hashCode();
        }
        int i30 = (i29 + i14) * 31;
        String str3 = this.title;
        if (str3 == null) {
            i15 = 0;
        } else {
            i15 = str3.hashCode();
        }
        int i31 = (i30 + i15) * 31;
        String str4 = this.desc;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i32 = (i31 + i16) * 31;
        Integer num = this.bitrate;
        if (num == null) {
            i17 = 0;
        } else {
            i17 = num.hashCode();
        }
        int i33 = (i32 + i17) * 31;
        Long l13 = this.updateTimeStamp;
        if (l13 == null) {
            i18 = 0;
        } else {
            i18 = l13.hashCode();
        }
        int i34 = (i33 + i18) * 31;
        Long l14 = this.readProcess;
        if (l14 == null) {
            i19 = 0;
        } else {
            i19 = l14.hashCode();
        }
        int i35 = (i34 + i19) * 31;
        String str5 = this.localPath;
        if (str5 == null) {
            i20 = 0;
        } else {
            i20 = str5.hashCode();
        }
        int i36 = (i35 + i20) * 31;
        String str6 = this.ops;
        if (str6 == null) {
            i21 = 0;
        } else {
            i21 = str6.hashCode();
        }
        int i37 = (i36 + i21) * 31;
        String str7 = this.resourceId;
        if (str7 == null) {
            i22 = 0;
        } else {
            i22 = str7.hashCode();
        }
        int i38 = (i37 + i22) * 31;
        String str8 = this.postId;
        if (str8 == null) {
            i23 = 0;
        } else {
            i23 = str8.hashCode();
        }
        int i39 = (i38 + i23) * 31;
        String str9 = this.subjectId;
        if (str9 == null) {
            i24 = 0;
        } else {
            i24 = str9.hashCode();
        }
        int i40 = (i39 + i24) * 31;
        String str10 = this.groupId;
        if (str10 == null) {
            i25 = 0;
        } else {
            i25 = str10.hashCode();
        }
        int i41 = (((i40 + i25) * 31) + this.status) * 31;
        String str11 = this.subjectTitle;
        if (str11 != null) {
            i26 = str11.hashCode();
        }
        return ((((i41 + i26) * 31) + this.f1639se) * 31) + this.f1638ep;
    }

    public final boolean isChangeToLocalPath() {
        return this.isChangeToLocalPath;
    }

    public final void setAudioUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.audioUrl = str;
    }

    public final void setBitrate(Integer num) {
        this.bitrate = num;
    }

    public final void setChangeToLocalPath(boolean z10) {
        this.isChangeToLocalPath = z10;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDuration(Long l11) {
        this.duration = l11;
    }

    public final void setEp(int i11) {
        this.f1638ep = i11;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setLocalPath(String str) {
        this.localPath = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPostId(String str) {
        this.postId = str;
    }

    public final void setReadProcess(Long l11) {
        this.readProcess = l11;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setSe(int i11) {
        this.f1639se = i11;
    }

    public final void setSize(Long l11) {
        this.size = l11;
    }

    public final void setStatus(int i11) {
        this.status = i11;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setSubjectTitle(String str) {
        this.subjectTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUpdateTimeStamp(Long l11) {
        this.updateTimeStamp = l11;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        String str = this.audioUrl;
        String str2 = this.cover;
        Long l11 = this.duration;
        Long l12 = this.size;
        String str3 = this.url;
        String str4 = this.title;
        String str5 = this.desc;
        Integer num = this.bitrate;
        Long l13 = this.updateTimeStamp;
        Long l14 = this.readProcess;
        String str6 = this.localPath;
        String str7 = this.ops;
        String str8 = this.resourceId;
        String str9 = this.postId;
        String str10 = this.subjectId;
        String str11 = this.groupId;
        int i11 = this.status;
        String str12 = this.subjectTitle;
        int i12 = this.f1639se;
        int i13 = this.f1638ep;
        return "AudioBean(audioUrl=" + str + ", cover=" + str2 + ", duration=" + l11 + ", size=" + l12 + ", url=" + str3 + ", title=" + str4 + ", desc=" + str5 + ", bitrate=" + num + ", updateTimeStamp=" + l13 + ", readProcess=" + l14 + ", localPath=" + str6 + ", ops=" + str7 + ", resourceId=" + str8 + ", postId=" + str9 + ", subjectId=" + str10 + ", groupId=" + str11 + ", status=" + i11 + ", subjectTitle=" + str12 + ", se=" + i12 + ", ep=" + i13 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AudioBean(java.lang.String r25, java.lang.String r26, java.lang.Long r27, java.lang.Long r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.Integer r32, java.lang.Long r33, java.lang.Long r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, int r41, java.lang.String r42, int r43, int r44, int r45, kotlin.jvm.internal.DefaultConstructorMarker r46) {
        /*
            r24 = this;
            r0 = r45
            r1 = r0 & 64
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r10 = r2
            goto L_0x000c
        L_0x000a:
            r10 = r31
        L_0x000c:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r3 = 0
            if (r1 == 0) goto L_0x0017
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r11 = r1
            goto L_0x0019
        L_0x0017:
            r11 = r32
        L_0x0019:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r4 = 0
            if (r1 == 0) goto L_0x0025
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            r12 = r1
            goto L_0x0027
        L_0x0025:
            r12 = r33
        L_0x0027:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x0031
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            r13 = r1
            goto L_0x0033
        L_0x0031:
            r13 = r34
        L_0x0033:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0039
            r14 = r2
            goto L_0x003b
        L_0x0039:
            r14 = r35
        L_0x003b:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0041
            r15 = r2
            goto L_0x0043
        L_0x0041:
            r15 = r36
        L_0x0043:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x004a
            r16 = r2
            goto L_0x004c
        L_0x004a:
            r16 = r37
        L_0x004c:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L_0x0053
            r17 = r2
            goto L_0x0055
        L_0x0053:
            r17 = r38
        L_0x0055:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x005c
            r18 = r2
            goto L_0x005e
        L_0x005c:
            r18 = r39
        L_0x005e:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0067
            r19 = r2
            goto L_0x0069
        L_0x0067:
            r19 = r40
        L_0x0069:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0072
            r1 = 1
            r20 = r1
            goto L_0x0074
        L_0x0072:
            r20 = r41
        L_0x0074:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x007c
            r21 = r2
            goto L_0x007e
        L_0x007c:
            r21 = r42
        L_0x007e:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0086
            r22 = r3
            goto L_0x0088
        L_0x0086:
            r22 = r43
        L_0x0088:
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0090
            r23 = r3
            goto L_0x0092
        L_0x0090:
            r23 = r44
        L_0x0092:
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r9 = r30
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.audio.AudioBean.<init>(java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
