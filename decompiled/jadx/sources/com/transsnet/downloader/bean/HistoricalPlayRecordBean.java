package com.transsnet.downloader.bean;

import androidx.annotation.Keep;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010?\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jx\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u0010BJ\u0013\u0010C\u001a\u00020\u000e2\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020\u0003HÖ\u0001J\t\u0010G\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b\r\u0010,\"\u0004\b-\u0010.R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006H"}, d2 = {"Lcom/transsnet/downloader/bean/HistoricalPlayRecordBean;", "Ljava/io/Serializable;", "type", "", "updateTimeStamp", "", "originalFormatTime", "", "formatTime", "audio", "Lcom/transsion/baselib/db/audio/AudioBean;", "video", "Lcom/transsion/baselib/db/download/DownloadBean;", "isLocalFileDelete", "", "streamVideo", "Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "ugcVideo", "Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;", "<init>", "(ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/baselib/db/audio/AudioBean;Lcom/transsion/baselib/db/download/DownloadBean;Ljava/lang/Boolean;Lcom/transsion/baselib/db/video/VideoDetailPlayBean;Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;)V", "getType", "()I", "setType", "(I)V", "getUpdateTimeStamp", "()Ljava/lang/Long;", "setUpdateTimeStamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getOriginalFormatTime", "()Ljava/lang/String;", "setOriginalFormatTime", "(Ljava/lang/String;)V", "getFormatTime", "setFormatTime", "getAudio", "()Lcom/transsion/baselib/db/audio/AudioBean;", "setAudio", "(Lcom/transsion/baselib/db/audio/AudioBean;)V", "getVideo", "()Lcom/transsion/baselib/db/download/DownloadBean;", "setVideo", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "()Ljava/lang/Boolean;", "setLocalFileDelete", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getStreamVideo", "()Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "setStreamVideo", "(Lcom/transsion/baselib/db/video/VideoDetailPlayBean;)V", "getUgcVideo", "()Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;", "setUgcVideo", "(Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/baselib/db/audio/AudioBean;Lcom/transsion/baselib/db/download/DownloadBean;Ljava/lang/Boolean;Lcom/transsion/baselib/db/video/VideoDetailPlayBean;Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;)Lcom/transsnet/downloader/bean/HistoricalPlayRecordBean;", "equals", "other", "", "hashCode", "toString", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HistoricalPlayRecordBean implements Serializable {
    private AudioBean audio;
    private String formatTime;
    private Boolean isLocalFileDelete;
    private String originalFormatTime;
    private VideoDetailPlayBean streamVideo;
    private int type;
    private UGCVideoDetailPlayBean ugcVideo;
    private Long updateTimeStamp;
    private DownloadBean video;

    public HistoricalPlayRecordBean(int i11, Long l11, String str, String str2, AudioBean audioBean, DownloadBean downloadBean, Boolean bool, VideoDetailPlayBean videoDetailPlayBean, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        this.type = i11;
        this.updateTimeStamp = l11;
        this.originalFormatTime = str;
        this.formatTime = str2;
        this.audio = audioBean;
        this.video = downloadBean;
        this.isLocalFileDelete = bool;
        this.streamVideo = videoDetailPlayBean;
        this.ugcVideo = uGCVideoDetailPlayBean;
    }

    public static /* synthetic */ HistoricalPlayRecordBean copy$default(HistoricalPlayRecordBean historicalPlayRecordBean, int i11, Long l11, String str, String str2, AudioBean audioBean, DownloadBean downloadBean, Boolean bool, VideoDetailPlayBean videoDetailPlayBean, UGCVideoDetailPlayBean uGCVideoDetailPlayBean, int i12, Object obj) {
        int i13;
        Long l12;
        String str3;
        String str4;
        AudioBean audioBean2;
        DownloadBean downloadBean2;
        Boolean bool2;
        VideoDetailPlayBean videoDetailPlayBean2;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean2;
        HistoricalPlayRecordBean historicalPlayRecordBean2 = historicalPlayRecordBean;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            i13 = historicalPlayRecordBean2.type;
        } else {
            i13 = i11;
        }
        if ((i14 & 2) != 0) {
            l12 = historicalPlayRecordBean2.updateTimeStamp;
        } else {
            l12 = l11;
        }
        if ((i14 & 4) != 0) {
            str3 = historicalPlayRecordBean2.originalFormatTime;
        } else {
            str3 = str;
        }
        if ((i14 & 8) != 0) {
            str4 = historicalPlayRecordBean2.formatTime;
        } else {
            str4 = str2;
        }
        if ((i14 & 16) != 0) {
            audioBean2 = historicalPlayRecordBean2.audio;
        } else {
            audioBean2 = audioBean;
        }
        if ((i14 & 32) != 0) {
            downloadBean2 = historicalPlayRecordBean2.video;
        } else {
            downloadBean2 = downloadBean;
        }
        if ((i14 & 64) != 0) {
            bool2 = historicalPlayRecordBean2.isLocalFileDelete;
        } else {
            bool2 = bool;
        }
        if ((i14 & 128) != 0) {
            videoDetailPlayBean2 = historicalPlayRecordBean2.streamVideo;
        } else {
            videoDetailPlayBean2 = videoDetailPlayBean;
        }
        if ((i14 & 256) != 0) {
            uGCVideoDetailPlayBean2 = historicalPlayRecordBean2.ugcVideo;
        } else {
            uGCVideoDetailPlayBean2 = uGCVideoDetailPlayBean;
        }
        return historicalPlayRecordBean.copy(i13, l12, str3, str4, audioBean2, downloadBean2, bool2, videoDetailPlayBean2, uGCVideoDetailPlayBean2);
    }

    public final int component1() {
        return this.type;
    }

    public final Long component2() {
        return this.updateTimeStamp;
    }

    public final String component3() {
        return this.originalFormatTime;
    }

    public final String component4() {
        return this.formatTime;
    }

    public final AudioBean component5() {
        return this.audio;
    }

    public final DownloadBean component6() {
        return this.video;
    }

    public final Boolean component7() {
        return this.isLocalFileDelete;
    }

    public final VideoDetailPlayBean component8() {
        return this.streamVideo;
    }

    public final UGCVideoDetailPlayBean component9() {
        return this.ugcVideo;
    }

    public final HistoricalPlayRecordBean copy(int i11, Long l11, String str, String str2, AudioBean audioBean, DownloadBean downloadBean, Boolean bool, VideoDetailPlayBean videoDetailPlayBean, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        return new HistoricalPlayRecordBean(i11, l11, str, str2, audioBean, downloadBean, bool, videoDetailPlayBean, uGCVideoDetailPlayBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoricalPlayRecordBean)) {
            return false;
        }
        HistoricalPlayRecordBean historicalPlayRecordBean = (HistoricalPlayRecordBean) obj;
        if (this.type == historicalPlayRecordBean.type && Intrinsics.c(this.updateTimeStamp, historicalPlayRecordBean.updateTimeStamp) && Intrinsics.c(this.originalFormatTime, historicalPlayRecordBean.originalFormatTime) && Intrinsics.c(this.formatTime, historicalPlayRecordBean.formatTime) && Intrinsics.c(this.audio, historicalPlayRecordBean.audio) && Intrinsics.c(this.video, historicalPlayRecordBean.video) && Intrinsics.c(this.isLocalFileDelete, historicalPlayRecordBean.isLocalFileDelete) && Intrinsics.c(this.streamVideo, historicalPlayRecordBean.streamVideo) && Intrinsics.c(this.ugcVideo, historicalPlayRecordBean.ugcVideo)) {
            return true;
        }
        return false;
    }

    public final AudioBean getAudio() {
        return this.audio;
    }

    public final String getFormatTime() {
        return this.formatTime;
    }

    public final String getOriginalFormatTime() {
        return this.originalFormatTime;
    }

    public final VideoDetailPlayBean getStreamVideo() {
        return this.streamVideo;
    }

    public final int getType() {
        return this.type;
    }

    public final UGCVideoDetailPlayBean getUgcVideo() {
        return this.ugcVideo;
    }

    public final Long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public final DownloadBean getVideo() {
        return this.video;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = this.type * 31;
        Long l11 = this.updateTimeStamp;
        int i19 = 0;
        if (l11 == null) {
            i11 = 0;
        } else {
            i11 = l11.hashCode();
        }
        int i20 = (i18 + i11) * 31;
        String str = this.originalFormatTime;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        String str2 = this.formatTime;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        AudioBean audioBean = this.audio;
        if (audioBean == null) {
            i14 = 0;
        } else {
            i14 = audioBean.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        DownloadBean downloadBean = this.video;
        if (downloadBean == null) {
            i15 = 0;
        } else {
            i15 = downloadBean.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        Boolean bool = this.isLocalFileDelete;
        if (bool == null) {
            i16 = 0;
        } else {
            i16 = bool.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        VideoDetailPlayBean videoDetailPlayBean = this.streamVideo;
        if (videoDetailPlayBean == null) {
            i17 = 0;
        } else {
            i17 = videoDetailPlayBean.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean = this.ugcVideo;
        if (uGCVideoDetailPlayBean != null) {
            i19 = uGCVideoDetailPlayBean.hashCode();
        }
        return i26 + i19;
    }

    public final Boolean isLocalFileDelete() {
        return this.isLocalFileDelete;
    }

    public final void setAudio(AudioBean audioBean) {
        this.audio = audioBean;
    }

    public final void setFormatTime(String str) {
        this.formatTime = str;
    }

    public final void setLocalFileDelete(Boolean bool) {
        this.isLocalFileDelete = bool;
    }

    public final void setOriginalFormatTime(String str) {
        this.originalFormatTime = str;
    }

    public final void setStreamVideo(VideoDetailPlayBean videoDetailPlayBean) {
        this.streamVideo = videoDetailPlayBean;
    }

    public final void setType(int i11) {
        this.type = i11;
    }

    public final void setUgcVideo(UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        this.ugcVideo = uGCVideoDetailPlayBean;
    }

    public final void setUpdateTimeStamp(Long l11) {
        this.updateTimeStamp = l11;
    }

    public final void setVideo(DownloadBean downloadBean) {
        this.video = downloadBean;
    }

    public String toString() {
        int i11 = this.type;
        Long l11 = this.updateTimeStamp;
        String str = this.originalFormatTime;
        String str2 = this.formatTime;
        AudioBean audioBean = this.audio;
        DownloadBean downloadBean = this.video;
        Boolean bool = this.isLocalFileDelete;
        VideoDetailPlayBean videoDetailPlayBean = this.streamVideo;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean = this.ugcVideo;
        return "HistoricalPlayRecordBean(type=" + i11 + ", updateTimeStamp=" + l11 + ", originalFormatTime=" + str + ", formatTime=" + str2 + ", audio=" + audioBean + ", video=" + downloadBean + ", isLocalFileDelete=" + bool + ", streamVideo=" + videoDetailPlayBean + ", ugcVideo=" + uGCVideoDetailPlayBean + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ HistoricalPlayRecordBean(int r13, java.lang.Long r14, java.lang.String r15, java.lang.String r16, com.transsion.baselib.db.audio.AudioBean r17, com.transsion.baselib.db.download.DownloadBean r18, java.lang.Boolean r19, com.transsion.baselib.db.video.VideoDetailPlayBean r20, com.transsion.baselib.db.video.UGCVideoDetailPlayBean r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 64
            if (r1 == 0) goto L_0x000a
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r9 = r1
            goto L_0x000c
        L_0x000a:
            r9 = r19
        L_0x000c:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L_0x0013
            r10 = r2
            goto L_0x0015
        L_0x0013:
            r10 = r20
        L_0x0015:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x001b
            r11 = r2
            goto L_0x001d
        L_0x001b:
            r11 = r21
        L_0x001d:
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.bean.HistoricalPlayRecordBean.<init>(int, java.lang.Long, java.lang.String, java.lang.String, com.transsion.baselib.db.audio.AudioBean, com.transsion.baselib.db.download.DownloadBean, java.lang.Boolean, com.transsion.baselib.db.video.VideoDetailPlayBean, com.transsion.baselib.db.video.UGCVideoDetailPlayBean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
