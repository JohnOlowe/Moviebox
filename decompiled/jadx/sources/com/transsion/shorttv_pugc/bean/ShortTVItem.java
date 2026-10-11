package com.transsion.shorttv_pugc.bean;

import androidx.annotation.Keep;
import ao.e;
import com.google.gson.annotations.SerializedName;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.shorttv_pugc.ShorttvModel;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tools.zip.UnixStat;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b8\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014B\u0019\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0013\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0010\u0010(\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b.\u0010 J\u0010\u0010/\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b/\u0010 J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010%J\u0010\u00101\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b3\u0010 J\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b6\u0010%R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010%\"\u0004\b9\u0010:R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u00107\u001a\u0004\b;\u0010%\"\u0004\b<\u0010:R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010=\u001a\u0004\b>\u0010 \"\u0004\b?\u0010@R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010=\u001a\u0004\bA\u0010 \"\u0004\bB\u0010@R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u00107\u001a\u0004\bC\u0010%\"\u0004\bD\u0010:R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010E\u001a\u0004\bF\u0010+\"\u0004\bG\u0010HR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010I\u001a\u0004\bJ\u0010-\"\u0004\bK\u0010LR\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010=\u001a\u0004\bM\u0010 \"\u0004\bN\u0010@R\"\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010=\u001a\u0004\bO\u0010 \"\u0004\bP\u0010@R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u00107\u001a\u0004\bQ\u0010%\"\u0004\bR\u0010:R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010S\u001a\u0004\bT\u00102\"\u0004\bU\u0010VR\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010=\u001a\u0004\bW\u0010 \"\u0004\bX\u0010@¨\u0006Y"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/ShortTVItem;", "Ljava/io/Serializable;", "", "id", "subjectId", "", "se", "ep", "videoId", "Lcom/transsion/shorttv_pugc/bean/Media;", "video", "Lcom/transsion/shorttv_pugc/bean/Link;", "link", "lockStatus", "coin", "description", "", "playProgress", "downloadStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/transsion/shorttv_pugc/bean/Media;Lcom/transsion/shorttv_pugc/bean/Link;IILjava/lang/String;JI)V", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "ugcVideo", "Lcom/transsion/shorttv_pugc/ShorttvModel$StreamInfo;", "streamInfo", "(Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;Lcom/transsion/shorttv_pugc/ShorttvModel$StreamInfo;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lao/e;", "toMediaSource", "()Lao/e;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lcom/transsion/shorttv_pugc/bean/Media;", "component7", "()Lcom/transsion/shorttv_pugc/bean/Link;", "component8", "component9", "component10", "component11", "()J", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/transsion/shorttv_pugc/bean/Media;Lcom/transsion/shorttv_pugc/bean/Link;IILjava/lang/String;JI)Lcom/transsion/shorttv_pugc/bean/ShortTVItem;", "toString", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getSubjectId", "setSubjectId", "I", "getSe", "setSe", "(I)V", "getEp", "setEp", "getVideoId", "setVideoId", "Lcom/transsion/shorttv_pugc/bean/Media;", "getVideo", "setVideo", "(Lcom/transsion/shorttv_pugc/bean/Media;)V", "Lcom/transsion/shorttv_pugc/bean/Link;", "getLink", "setLink", "(Lcom/transsion/shorttv_pugc/bean/Link;)V", "getLockStatus", "setLockStatus", "getCoin", "setCoin", "getDescription", "setDescription", "J", "getPlayProgress", "setPlayProgress", "(J)V", "getDownloadStatus", "setDownloadStatus", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTVItem implements Serializable {
    private int coin;
    private String description;
    private transient int downloadStatus;
    @SerializedName("ep")

    /* renamed from: ep  reason: collision with root package name */
    private int f66187ep;
    @SerializedName("miniId")

    /* renamed from: id  reason: collision with root package name */
    private String f66188id;
    private Link link;
    private int lockStatus;
    private transient long playProgress;
    @SerializedName("se")

    /* renamed from: se  reason: collision with root package name */
    private int f66189se;
    @SerializedName("subjectId")
    private String subjectId;
    @SerializedName("video")
    private Media video;
    @SerializedName("videoId")
    private String videoId;

    public ShortTVItem() {
        this((String) null, (String) null, 0, 0, (String) null, (Media) null, (Link) null, 0, 0, (String) null, 0, 0, UnixStat.PERM_MASK, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ShortTVItem copy$default(ShortTVItem shortTVItem, String str, String str2, int i11, int i12, String str3, Media media, Link link2, int i13, int i14, String str4, long j11, int i15, int i16, Object obj) {
        String str5;
        String str6;
        int i17;
        int i18;
        String str7;
        Media media2;
        Link link3;
        int i19;
        int i20;
        String str8;
        long j12;
        int i21;
        ShortTVItem shortTVItem2 = shortTVItem;
        int i22 = i16;
        if ((i22 & 1) != 0) {
            str5 = shortTVItem2.f66188id;
        } else {
            str5 = str;
        }
        if ((i22 & 2) != 0) {
            str6 = shortTVItem2.subjectId;
        } else {
            str6 = str2;
        }
        if ((i22 & 4) != 0) {
            i17 = shortTVItem2.f66189se;
        } else {
            i17 = i11;
        }
        if ((i22 & 8) != 0) {
            i18 = shortTVItem2.f66187ep;
        } else {
            i18 = i12;
        }
        if ((i22 & 16) != 0) {
            str7 = shortTVItem2.videoId;
        } else {
            str7 = str3;
        }
        if ((i22 & 32) != 0) {
            media2 = shortTVItem2.video;
        } else {
            media2 = media;
        }
        if ((i22 & 64) != 0) {
            link3 = shortTVItem2.link;
        } else {
            link3 = link2;
        }
        if ((i22 & 128) != 0) {
            i19 = shortTVItem2.lockStatus;
        } else {
            i19 = i13;
        }
        if ((i22 & 256) != 0) {
            i20 = shortTVItem2.coin;
        } else {
            i20 = i14;
        }
        if ((i22 & 512) != 0) {
            str8 = shortTVItem2.description;
        } else {
            str8 = str4;
        }
        if ((i22 & 1024) != 0) {
            j12 = shortTVItem2.playProgress;
        } else {
            j12 = j11;
        }
        if ((i22 & 2048) != 0) {
            i21 = shortTVItem2.downloadStatus;
        } else {
            i21 = i15;
        }
        return shortTVItem.copy(str5, str6, i17, i18, str7, media2, link3, i19, i20, str8, j12, i21);
    }

    public final String component1() {
        return this.f66188id;
    }

    public final String component10() {
        return this.description;
    }

    public final long component11() {
        return this.playProgress;
    }

    public final int component12() {
        return this.downloadStatus;
    }

    public final String component2() {
        return this.subjectId;
    }

    public final int component3() {
        return this.f66189se;
    }

    public final int component4() {
        return this.f66187ep;
    }

    public final String component5() {
        return this.videoId;
    }

    public final Media component6() {
        return this.video;
    }

    public final Link component7() {
        return this.link;
    }

    public final int component8() {
        return this.lockStatus;
    }

    public final int component9() {
        return this.coin;
    }

    public final ShortTVItem copy(String str, String str2, int i11, int i12, String str3, Media media, Link link2, int i13, int i14, String str4, long j11, int i15) {
        return new ShortTVItem(str, str2, i11, i12, str3, media, link2, i13, i14, str4, j11, i15);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.c(ShortTVItem.class, cls)) {
            return false;
        }
        Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.shorttv_pugc.bean.ShortTVItem");
        ShortTVItem shortTVItem = (ShortTVItem) obj;
        if (Intrinsics.c(this.subjectId, shortTVItem.subjectId) && this.f66189se == shortTVItem.f66189se && this.f66187ep == shortTVItem.f66187ep) {
            return true;
        }
        return false;
    }

    public final int getCoin() {
        return this.coin;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    public final int getEp() {
        return this.f66187ep;
    }

    public final String getId() {
        return this.f66188id;
    }

    public final Link getLink() {
        return this.link;
    }

    public final int getLockStatus() {
        return this.lockStatus;
    }

    public final long getPlayProgress() {
        return this.playProgress;
    }

    public final int getSe() {
        return this.f66189se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Media getVideo() {
        return this.video;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int i11;
        String str = this.subjectId;
        if (str != null) {
            i11 = str.hashCode();
        } else {
            i11 = 0;
        }
        return (((i11 * 31) + this.f66189se) * 31) + this.f66187ep;
    }

    public final void setCoin(int i11) {
        this.coin = i11;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDownloadStatus(int i11) {
        this.downloadStatus = i11;
    }

    public final void setEp(int i11) {
        this.f66187ep = i11;
    }

    public final void setId(String str) {
        this.f66188id = str;
    }

    public final void setLink(Link link2) {
        this.link = link2;
    }

    public final void setLockStatus(int i11) {
        this.lockStatus = i11;
    }

    public final void setPlayProgress(long j11) {
        this.playProgress = j11;
    }

    public final void setSe(int i11) {
        this.f66189se = i11;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setVideo(Media media) {
        this.video = media;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final e toMediaSource() {
        String str;
        Video videoAddress;
        Media media = this.video;
        if (media == null || (videoAddress = media.getVideoAddress()) == null) {
            str = null;
        } else {
            str = videoAddress.getUrl();
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        return new e(str, str, this.f66187ep, (PlayMimeType) null, (MediaItem) null, 24, (DefaultConstructorMarker) null);
    }

    public String toString() {
        String str = this.f66188id;
        String str2 = this.subjectId;
        int i11 = this.f66189se;
        int i12 = this.f66187ep;
        String str3 = this.videoId;
        Media media = this.video;
        Link link2 = this.link;
        int i13 = this.lockStatus;
        int i14 = this.coin;
        String str4 = this.description;
        long j11 = this.playProgress;
        int i15 = this.downloadStatus;
        return "ShortTVItem(id=" + str + ", subjectId=" + str2 + ", se=" + i11 + ", ep=" + i12 + ", videoId=" + str3 + ", video=" + media + ", link=" + link2 + ", lockStatus=" + i13 + ", coin=" + i14 + ", description=" + str4 + ", playProgress=" + j11 + ", downloadStatus=" + i15 + ")";
    }

    public ShortTVItem(String str, String str2, int i11, int i12, String str3, Media media, Link link2, int i13, int i14, String str4, long j11, int i15) {
        this.f66188id = str;
        this.subjectId = str2;
        this.f66189se = i11;
        this.f66187ep = i12;
        this.videoId = str3;
        this.video = media;
        this.link = link2;
        this.lockStatus = i13;
        this.coin = i14;
        this.description = str4;
        this.playProgress = j11;
        this.downloadStatus = i15;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ShortTVItem(java.lang.String r15, java.lang.String r16, int r17, int r18, java.lang.String r19, com.transsion.shorttv_pugc.bean.Media r20, com.transsion.shorttv_pugc.bean.Link r21, int r22, int r23, java.lang.String r24, long r25, int r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r14 = this;
            r0 = r28
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r15
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0012
        L_0x0010:
            r3 = r16
        L_0x0012:
            r4 = r0 & 4
            r5 = 0
            if (r4 == 0) goto L_0x0019
            r4 = r5
            goto L_0x001b
        L_0x0019:
            r4 = r17
        L_0x001b:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0021
            r6 = r5
            goto L_0x0023
        L_0x0021:
            r6 = r18
        L_0x0023:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0029
            r7 = r2
            goto L_0x002b
        L_0x0029:
            r7 = r19
        L_0x002b:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0031
            r8 = r2
            goto L_0x0033
        L_0x0031:
            r8 = r20
        L_0x0033:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0039
            r9 = r2
            goto L_0x003b
        L_0x0039:
            r9 = r21
        L_0x003b:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0041
            r10 = r5
            goto L_0x0043
        L_0x0041:
            r10 = r22
        L_0x0043:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0049
            r11 = r5
            goto L_0x004b
        L_0x0049:
            r11 = r23
        L_0x004b:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L_0x0050
            goto L_0x0052
        L_0x0050:
            r2 = r24
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0059
            r12 = 0
            goto L_0x005b
        L_0x0059:
            r12 = r25
        L_0x005b:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r5 = r27
        L_0x0062:
            r15 = r14
            r16 = r1
            r17 = r3
            r18 = r4
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r2
            r26 = r12
            r28 = r5
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r28)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.bean.ShortTVItem.<init>(java.lang.String, java.lang.String, int, int, java.lang.String, com.transsion.shorttv_pugc.bean.Media, com.transsion.shorttv_pugc.bean.Link, int, int, java.lang.String, long, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTVItem(ShorttvModel.UGCVideo uGCVideo, ShorttvModel.StreamInfo streamInfo) {
        this((String) null, (String) null, 0, 0, (String) null, (Media) null, (Link) null, 0, 0, (String) null, 0, 0, UnixStat.PERM_MASK, (DefaultConstructorMarker) null);
        Integer position;
        String collectionId;
        Intrinsics.h(uGCVideo, "ugcVideo");
        Intrinsics.h(streamInfo, "streamInfo");
        String id2 = streamInfo.getId();
        this.f66188id = id2 == null ? streamInfo.getUrl() : id2;
        this.subjectId = uGCVideo.getUgcVideoId();
        ShorttvModel.UGCVideoCollection belongToCollection = uGCVideo.getBelongToCollection();
        this.f66189se = (belongToCollection == null || (collectionId = belongToCollection.getCollectionId()) == null) ? 0 : collectionId.hashCode();
        ShorttvModel.UGCVideoCollection belongToCollection2 = uGCVideo.getBelongToCollection();
        this.f66187ep = (belongToCollection2 == null || (position = belongToCollection2.getPosition()) == null) ? 0 : position.intValue();
        this.videoId = streamInfo.getId();
        this.description = uGCVideo.getDescription();
        Cover cover = uGCVideo.getCover();
        String format = streamInfo.getFormat();
        Long duration = streamInfo.getDuration();
        this.video = new Media((List<Audio>) null, cover, (FirstFrame) null, (List<Image>) null, format, (List<Video>) null, new Video((Integer) null, (Integer) null, duration != null ? Integer.valueOf((int) duration.longValue()) : null, (Integer) null, (Integer) null, (Integer) null, streamInfo.getUrl(), (Integer) null, (String) null), (List<Video>) null);
        this.lockStatus = 1;
        this.coin = 0;
        this.playProgress = 0;
        this.downloadStatus = 0;
    }
}
