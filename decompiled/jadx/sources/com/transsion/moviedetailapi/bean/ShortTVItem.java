package com.transsion.moviedetailapi.bean;

import androidx.annotation.Keep;
import ao.e;
import com.google.gson.annotations.SerializedName;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.p008enum.PlayMimeType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tools.zip.UnixStat;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b8\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0010\u0010#\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\u001bJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b)\u0010\u001bJ\u0010\u0010*\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b*\u0010\u001bJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010 J\u0010\u0010,\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b.\u0010\u001bJ\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010 \"\u0004\b4\u00105R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u00102\u001a\u0004\b6\u0010 \"\u0004\b7\u00105R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u00108\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010;R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u00108\u001a\u0004\b<\u0010\u001b\"\u0004\b=\u0010;R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u00102\u001a\u0004\b>\u0010 \"\u0004\b?\u00105R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010@\u001a\u0004\bA\u0010&\"\u0004\bB\u0010CR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010D\u001a\u0004\bE\u0010(\"\u0004\bF\u0010GR\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u00108\u001a\u0004\bH\u0010\u001b\"\u0004\bI\u0010;R\"\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u00108\u001a\u0004\bJ\u0010\u001b\"\u0004\bK\u0010;R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u00102\u001a\u0004\bL\u0010 \"\u0004\bM\u00105R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010N\u001a\u0004\bO\u0010-\"\u0004\bP\u0010QR\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u00108\u001a\u0004\bR\u0010\u001b\"\u0004\bS\u0010;¨\u0006T"}, d2 = {"Lcom/transsion/moviedetailapi/bean/ShortTVItem;", "Ljava/io/Serializable;", "", "id", "subjectId", "", "se", "ep", "videoId", "Lcom/transsion/moviedetailapi/bean/Media;", "video", "Lcom/transsion/moviedetailapi/bean/Link;", "link", "lockStatus", "coin", "description", "", "playProgress", "downloadStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/transsion/moviedetailapi/bean/Media;Lcom/transsion/moviedetailapi/bean/Link;IILjava/lang/String;JI)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lao/e;", "toMediaSource", "()Lao/e;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lcom/transsion/moviedetailapi/bean/Media;", "component7", "()Lcom/transsion/moviedetailapi/bean/Link;", "component8", "component9", "component10", "component11", "()J", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/transsion/moviedetailapi/bean/Media;Lcom/transsion/moviedetailapi/bean/Link;IILjava/lang/String;JI)Lcom/transsion/moviedetailapi/bean/ShortTVItem;", "toString", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getSubjectId", "setSubjectId", "I", "getSe", "setSe", "(I)V", "getEp", "setEp", "getVideoId", "setVideoId", "Lcom/transsion/moviedetailapi/bean/Media;", "getVideo", "setVideo", "(Lcom/transsion/moviedetailapi/bean/Media;)V", "Lcom/transsion/moviedetailapi/bean/Link;", "getLink", "setLink", "(Lcom/transsion/moviedetailapi/bean/Link;)V", "getLockStatus", "setLockStatus", "getCoin", "setCoin", "getDescription", "setDescription", "J", "getPlayProgress", "setPlayProgress", "(J)V", "getDownloadStatus", "setDownloadStatus", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTVItem implements Serializable {
    private int coin;
    private String description;
    private transient int downloadStatus;
    @SerializedName("ep")

    /* renamed from: ep  reason: collision with root package name */
    private int f1987ep;
    @SerializedName("miniId")

    /* renamed from: id  reason: collision with root package name */
    private String f1988id;
    private Link link;
    private int lockStatus;
    private transient long playProgress;
    @SerializedName("se")

    /* renamed from: se  reason: collision with root package name */
    private int f1989se;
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
        ShortTVItem shortTVItem2 = shortTVItem;
        int i17 = i16;
        return shortTVItem.copy((i17 & 1) != 0 ? shortTVItem2.f1988id : str, (i17 & 2) != 0 ? shortTVItem2.subjectId : str2, (i17 & 4) != 0 ? shortTVItem2.f1989se : i11, (i17 & 8) != 0 ? shortTVItem2.f1987ep : i12, (i17 & 16) != 0 ? shortTVItem2.videoId : str3, (i17 & 32) != 0 ? shortTVItem2.video : media, (i17 & 64) != 0 ? shortTVItem2.link : link2, (i17 & 128) != 0 ? shortTVItem2.lockStatus : i13, (i17 & 256) != 0 ? shortTVItem2.coin : i14, (i17 & 512) != 0 ? shortTVItem2.description : str4, (i17 & 1024) != 0 ? shortTVItem2.playProgress : j11, (i17 & 2048) != 0 ? shortTVItem2.downloadStatus : i15);
    }

    public final String component1() {
        return this.f1988id;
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
        return this.f1989se;
    }

    public final int component4() {
        return this.f1987ep;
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
        Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.ShortTVItem");
        ShortTVItem shortTVItem = (ShortTVItem) obj;
        if (Intrinsics.c(this.subjectId, shortTVItem.subjectId) && this.f1989se == shortTVItem.f1989se && this.f1987ep == shortTVItem.f1987ep) {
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
        return this.f1987ep;
    }

    public final String getId() {
        return this.f1988id;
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
        return this.f1989se;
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
        return (((i11 * 31) + this.f1989se) * 31) + this.f1987ep;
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
        this.f1987ep = i11;
    }

    public final void setId(String str) {
        this.f1988id = str;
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
        this.f1989se = i11;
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
        String str2;
        Video videoAddress;
        Media media = this.video;
        e eVar = null;
        if (media == null || (videoAddress = media.getVideoAddress()) == null) {
            str = null;
        } else {
            str = videoAddress.getUrl();
        }
        if (!(str == null || str.length() == 0)) {
            String str3 = this.f1988id;
            if (str3 == null) {
                str2 = str;
            } else {
                str2 = str3;
            }
            eVar = new e(str2, str, this.f1987ep, (PlayMimeType) null, (MediaItem) null, 24, (DefaultConstructorMarker) null);
        }
        return eVar;
    }

    public String toString() {
        String str = this.f1988id;
        String str2 = this.subjectId;
        int i11 = this.f1989se;
        int i12 = this.f1987ep;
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
        this.f1988id = str;
        this.subjectId = str2;
        this.f1989se = i11;
        this.f1987ep = i12;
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
    public /* synthetic */ ShortTVItem(java.lang.String r15, java.lang.String r16, int r17, int r18, java.lang.String r19, com.transsion.moviedetailapi.bean.Media r20, com.transsion.moviedetailapi.bean.Link r21, int r22, int r23, java.lang.String r24, long r25, int r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetailapi.bean.ShortTVItem.<init>(java.lang.String, java.lang.String, int, int, java.lang.String, com.transsion.moviedetailapi.bean.Media, com.transsion.moviedetailapi.bean.Link, int, int, java.lang.String, long, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
