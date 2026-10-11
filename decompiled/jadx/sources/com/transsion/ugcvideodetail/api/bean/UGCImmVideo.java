package com.transsion.ugcvideodetail.api.bean;

import androidx.annotation.Keep;
import ao.e;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.p008enum.PlayMimeType;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pv.a;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0016R\"\u0010'\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010+R\"\u0010,\u001a\u00020\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010(\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010+R\"\u0010/\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b/\u0010\u000f\"\u0004\b1\u00102R*\u00104\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@FX\u000e¢\u0006\u0012\n\u0004\b4\u00100\u001a\u0004\b4\u0010\u000f\"\u0004\b5\u00102¨\u00066"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "Ljava/io/Serializable;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "ugcVideo", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;", "playInfo", "<init>", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;)V", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayStream;", "info", "Lcom/transsion/player/enum/PlayMimeType;", "getFormat", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayStream;)Lcom/transsion/player/enum/PlayMimeType;", "", "isDataComplete", "()Z", "Lao/e;", "toMediaSource", "()Lao/e;", "component1", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "component2", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;", "copy", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;)Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "getUgcVideo", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;", "getPlayInfo", "lockStatus", "I", "getLockStatus", "setLockStatus", "(I)V", "downloadStatus", "getDownloadStatus", "setDownloadStatus", "isCollectionList", "Z", "setCollectionList", "(Z)V", "value", "isFree", "setFree", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCImmVideo implements Serializable {
    private transient int downloadStatus = -1;
    private boolean isCollectionList;
    private boolean isFree;
    private transient int lockStatus = 1;
    private final UGCVideoPlayInfo playInfo;
    private final UGCVideo ugcVideo;

    public UGCImmVideo(UGCVideo uGCVideo, UGCVideoPlayInfo uGCVideoPlayInfo) {
        this.ugcVideo = uGCVideo;
        this.playInfo = uGCVideoPlayInfo;
    }

    public static /* synthetic */ UGCImmVideo copy$default(UGCImmVideo uGCImmVideo, UGCVideo uGCVideo, UGCVideoPlayInfo uGCVideoPlayInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            uGCVideo = uGCImmVideo.ugcVideo;
        }
        if ((i11 & 2) != 0) {
            uGCVideoPlayInfo = uGCImmVideo.playInfo;
        }
        return uGCImmVideo.copy(uGCVideo, uGCVideoPlayInfo);
    }

    private final PlayMimeType getFormat(UGCVideoPlayStream uGCVideoPlayStream) {
        String format = uGCVideoPlayStream.getFormat();
        if (Intrinsics.c(format, "DASH")) {
            return PlayMimeType.DASH;
        }
        if (Intrinsics.c(format, "HLS")) {
            return PlayMimeType.HLS;
        }
        return PlayMimeType.DEFAULT;
    }

    public final UGCVideo component1() {
        return this.ugcVideo;
    }

    public final UGCVideoPlayInfo component2() {
        return this.playInfo;
    }

    public final UGCImmVideo copy(UGCVideo uGCVideo, UGCVideoPlayInfo uGCVideoPlayInfo) {
        return new UGCImmVideo(uGCVideo, uGCVideoPlayInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCImmVideo)) {
            return false;
        }
        UGCImmVideo uGCImmVideo = (UGCImmVideo) obj;
        if (Intrinsics.c(this.ugcVideo, uGCImmVideo.ugcVideo) && Intrinsics.c(this.playInfo, uGCImmVideo.playInfo)) {
            return true;
        }
        return false;
    }

    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    public final int getLockStatus() {
        return this.lockStatus;
    }

    public final UGCVideoPlayInfo getPlayInfo() {
        return this.playInfo;
    }

    public final UGCVideo getUgcVideo() {
        return this.ugcVideo;
    }

    public int hashCode() {
        int i11;
        UGCVideo uGCVideo = this.ugcVideo;
        int i12 = 0;
        if (uGCVideo == null) {
            i11 = 0;
        } else {
            i11 = uGCVideo.hashCode();
        }
        int i13 = i11 * 31;
        UGCVideoPlayInfo uGCVideoPlayInfo = this.playInfo;
        if (uGCVideoPlayInfo != null) {
            i12 = uGCVideoPlayInfo.hashCode();
        }
        return i13 + i12;
    }

    public final boolean isCollectionList() {
        return this.isCollectionList;
    }

    public final boolean isDataComplete() {
        if (this.playInfo != null) {
            return true;
        }
        return false;
    }

    public final boolean isFree() {
        if (this.lockStatus == 1) {
            return true;
        }
        return false;
    }

    public final void setCollectionList(boolean z10) {
        this.isCollectionList = z10;
    }

    public final void setDownloadStatus(int i11) {
        this.downloadStatus = i11;
    }

    public final void setFree(boolean z10) {
        this.isFree = z10;
        this.lockStatus = 1;
    }

    public final void setLockStatus(int i11) {
        this.lockStatus = i11;
    }

    public final e toMediaSource() {
        String str;
        LinkedHashMap linkedHashMap;
        int i11;
        String signCookie;
        UGCVideoPlayStream a11 = a.f76216a.a(this.playInfo);
        e eVar = null;
        if (a11 != null) {
            str = a11.getUrl();
        } else {
            str = null;
        }
        if (a11 == null || (signCookie = a11.getSignCookie()) == null || signCookie.length() <= 0) {
            linkedHashMap = null;
        } else {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("cookie", a11.getSignCookie());
        }
        if (!(str == null || str.length() == 0)) {
            UGCVideo uGCVideo = this.ugcVideo;
            if (uGCVideo != null) {
                i11 = uGCVideo.videoUGCPosition();
            } else {
                i11 = 0;
            }
            eVar = new e(str, str, i11, (PlayMimeType) null, (MediaItem) null, 24, (DefaultConstructorMarker) null);
            eVar.u(getFormat(a11));
            eVar.q(linkedHashMap);
        }
        return eVar;
    }

    public String toString() {
        UGCVideo uGCVideo = this.ugcVideo;
        UGCVideoPlayInfo uGCVideoPlayInfo = this.playInfo;
        return "UGCImmVideo(ugcVideo=" + uGCVideo + ", playInfo=" + uGCVideoPlayInfo + ")";
    }
}
