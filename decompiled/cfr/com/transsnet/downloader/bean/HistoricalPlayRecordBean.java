/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.bean;

import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HistoricalPlayRecordBean
implements Serializable {
    private AudioBean audio;
    private String formatTime;
    private Boolean isLocalFileDelete;
    private String originalFormatTime;
    private VideoDetailPlayBean streamVideo;
    private int type;
    private UGCVideoDetailPlayBean ugcVideo;
    private Long updateTimeStamp;
    private DownloadBean video;

    public HistoricalPlayRecordBean(int n8, Long l8, String string2, String string3, AudioBean audioBean, DownloadBean downloadBean, Boolean bl, VideoDetailPlayBean videoDetailPlayBean, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        this.type = n8;
        this.updateTimeStamp = l8;
        this.originalFormatTime = string2;
        this.formatTime = string3;
        this.audio = audioBean;
        this.video = downloadBean;
        this.isLocalFileDelete = bl;
        this.streamVideo = videoDetailPlayBean;
        this.ugcVideo = uGCVideoDetailPlayBean;
    }

    public /* synthetic */ HistoricalPlayRecordBean(int n8, Long l8, String string2, String string3, AudioBean audioBean, DownloadBean downloadBean, Boolean bl, VideoDetailPlayBean videoDetailPlayBean, UGCVideoDetailPlayBean uGCVideoDetailPlayBean, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bl2;
        int n10 = n9;
        int n11 = n9 & 0x40;
        Boolean bl3 = n11 != 0 ? (bl2 = Boolean.FALSE) : bl;
        n11 = n10 & 0x80;
        VideoDetailPlayBean videoDetailPlayBean2 = n11 != 0 ? null : videoDetailPlayBean;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean2 = (n10 &= 0x100) != 0 ? null : uGCVideoDetailPlayBean;
        this(n8, l8, string2, string3, audioBean, downloadBean, bl3, videoDetailPlayBean2, uGCVideoDetailPlayBean2);
    }

    public static /* synthetic */ HistoricalPlayRecordBean copy$default(HistoricalPlayRecordBean historicalPlayRecordBean, int n8, Long l8, String string2, String string3, AudioBean audioBean, DownloadBean downloadBean, Boolean bl, VideoDetailPlayBean videoDetailPlayBean, UGCVideoDetailPlayBean uGCVideoDetailPlayBean, int n9, Object object) {
        HistoricalPlayRecordBean historicalPlayRecordBean2 = historicalPlayRecordBean;
        int n10 = n9;
        int n11 = n9 & 1;
        n11 = n11 != 0 ? historicalPlayRecordBean.type : n8;
        int n12 = n10 & 2;
        Long l9 = n12 != 0 ? historicalPlayRecordBean2.updateTimeStamp : l8;
        int n13 = n10 & 4;
        String string4 = n13 != 0 ? historicalPlayRecordBean2.originalFormatTime : string2;
        int n14 = n10 & 8;
        String string5 = n14 != 0 ? historicalPlayRecordBean2.formatTime : string3;
        int n15 = n10 & 0x10;
        AudioBean audioBean2 = n15 != 0 ? historicalPlayRecordBean2.audio : audioBean;
        int n16 = n10 & 0x20;
        DownloadBean downloadBean2 = n16 != 0 ? historicalPlayRecordBean2.video : downloadBean;
        int n17 = n10 & 0x40;
        Boolean bl2 = n17 != 0 ? historicalPlayRecordBean2.isLocalFileDelete : bl;
        int n18 = n10 & 0x80;
        VideoDetailPlayBean videoDetailPlayBean2 = n18 != 0 ? historicalPlayRecordBean2.streamVideo : videoDetailPlayBean;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean2 = (n10 &= 0x100) != 0 ? historicalPlayRecordBean2.ugcVideo : uGCVideoDetailPlayBean;
        n8 = n11;
        l8 = l9;
        string2 = string4;
        string3 = string5;
        audioBean = audioBean2;
        downloadBean = downloadBean2;
        bl = bl2;
        videoDetailPlayBean = videoDetailPlayBean2;
        uGCVideoDetailPlayBean = uGCVideoDetailPlayBean2;
        return historicalPlayRecordBean.copy(n11, l9, string4, string5, audioBean2, downloadBean2, bl2, videoDetailPlayBean2, uGCVideoDetailPlayBean2);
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

    public final HistoricalPlayRecordBean copy(int n8, Long l8, String string2, String string3, AudioBean audioBean, DownloadBean downloadBean, Boolean bl, VideoDetailPlayBean videoDetailPlayBean, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        HistoricalPlayRecordBean historicalPlayRecordBean = new HistoricalPlayRecordBean(n8, l8, string2, string3, audioBean, downloadBean, bl, videoDetailPlayBean, uGCVideoDetailPlayBean);
        return historicalPlayRecordBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HistoricalPlayRecordBean;
        if (n8 == 0) {
            return false;
        }
        object = (HistoricalPlayRecordBean)object;
        n8 = this.type;
        int n9 = ((HistoricalPlayRecordBean)object).type;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.updateTimeStamp;
        Object object3 = ((HistoricalPlayRecordBean)object).updateTimeStamp;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.originalFormatTime;
        object3 = ((HistoricalPlayRecordBean)object).originalFormatTime;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.formatTime;
        object3 = ((HistoricalPlayRecordBean)object).formatTime;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.audio;
        object3 = ((HistoricalPlayRecordBean)object).audio;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.video;
        object3 = ((HistoricalPlayRecordBean)object).video;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.isLocalFileDelete;
        object3 = ((HistoricalPlayRecordBean)object).isLocalFileDelete;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.streamVideo;
        object3 = ((HistoricalPlayRecordBean)object).streamVideo;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.ugcVideo;
        object = ((HistoricalPlayRecordBean)object).ugcVideo;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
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
        int n8;
        int n9 = this.type * 31;
        Object object = this.updateTimeStamp;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.originalFormatTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.formatTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.audio;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((AudioBean)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.video;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((DownloadBean)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isLocalFileDelete;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.streamVideo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((VideoDetailPlayBean)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ugcVideo;
        if (object != null) {
            n10 = ((UGCVideoDetailPlayBean)object).hashCode();
        }
        return n9 + n10;
    }

    public final Boolean isLocalFileDelete() {
        return this.isLocalFileDelete;
    }

    public final void setAudio(AudioBean audioBean) {
        this.audio = audioBean;
    }

    public final void setFormatTime(String string2) {
        this.formatTime = string2;
    }

    public final void setLocalFileDelete(Boolean bl) {
        this.isLocalFileDelete = bl;
    }

    public final void setOriginalFormatTime(String string2) {
        this.originalFormatTime = string2;
    }

    public final void setStreamVideo(VideoDetailPlayBean videoDetailPlayBean) {
        this.streamVideo = videoDetailPlayBean;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public final void setUgcVideo(UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        this.ugcVideo = uGCVideoDetailPlayBean;
    }

    public final void setUpdateTimeStamp(Long l8) {
        this.updateTimeStamp = l8;
    }

    public final void setVideo(DownloadBean downloadBean) {
        this.video = downloadBean;
    }

    public String toString() {
        int n8 = this.type;
        Long l8 = this.updateTimeStamp;
        String string2 = this.originalFormatTime;
        String string3 = this.formatTime;
        AudioBean audioBean = this.audio;
        DownloadBean downloadBean = this.video;
        Boolean bl = this.isLocalFileDelete;
        VideoDetailPlayBean videoDetailPlayBean = this.streamVideo;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean = this.ugcVideo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HistoricalPlayRecordBean(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", updateTimeStamp=");
        stringBuilder.append(l8);
        stringBuilder.append(", originalFormatTime=");
        stringBuilder.append(string2);
        stringBuilder.append(", formatTime=");
        stringBuilder.append(string3);
        stringBuilder.append(", audio=");
        stringBuilder.append(audioBean);
        stringBuilder.append(", video=");
        stringBuilder.append(downloadBean);
        stringBuilder.append(", isLocalFileDelete=");
        stringBuilder.append(bl);
        stringBuilder.append(", streamVideo=");
        stringBuilder.append(videoDetailPlayBean);
        stringBuilder.append(", ugcVideo=");
        stringBuilder.append(uGCVideoDetailPlayBean);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

