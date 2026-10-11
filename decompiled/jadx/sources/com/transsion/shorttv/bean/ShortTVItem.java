package com.transsion.shorttv.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b6\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\u001aJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ\u0012\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001fJ\u0010\u0010*\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b,\u0010\u001aJ\u0010\u0010-\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b-\u0010\u001aJ\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b0\u0010\u001fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u00104R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u00101\u001a\u0004\b5\u0010\u001f\"\u0004\b6\u00104R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u00107\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010:R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u00107\u001a\u0004\b;\u0010\u001a\"\u0004\b<\u0010:R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u00101\u001a\u0004\b=\u0010\u001f\"\u0004\b>\u00104R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010?\u001a\u0004\b@\u0010&\"\u0004\bA\u0010BR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010C\u001a\u0004\bD\u0010(\"\u0004\bE\u0010FR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u00101\u001a\u0004\bG\u0010\u001f\"\u0004\bH\u00104R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010I\u001a\u0004\bJ\u0010+\"\u0004\bK\u0010LR\"\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u00107\u001a\u0004\bM\u0010\u001a\"\u0004\bN\u0010:R\"\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u00107\u001a\u0004\bO\u0010\u001a\"\u0004\bP\u0010:¨\u0006Q"}, d2 = {"Lcom/transsion/shorttv/bean/ShortTVItem;", "Ljava/io/Serializable;", "", "id", "subjectId", "", "se", "ep", "videoId", "Lcom/transsion/shorttv/bean/Media;", "video", "Lcom/transsion/shorttv/bean/Link;", "link", "description", "", "playProgress", "downloadStatus", "needPaid", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/transsion/shorttv/bean/Media;Lcom/transsion/shorttv/bean/Link;Ljava/lang/String;JII)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lao/e;", "toMediaSource", "()Lao/e;", "toStringAboutLock", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "()Lcom/transsion/shorttv/bean/Media;", "component7", "()Lcom/transsion/shorttv/bean/Link;", "component8", "component9", "()J", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/transsion/shorttv/bean/Media;Lcom/transsion/shorttv/bean/Link;Ljava/lang/String;JII)Lcom/transsion/shorttv/bean/ShortTVItem;", "toString", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getSubjectId", "setSubjectId", "I", "getSe", "setSe", "(I)V", "getEp", "setEp", "getVideoId", "setVideoId", "Lcom/transsion/shorttv/bean/Media;", "getVideo", "setVideo", "(Lcom/transsion/shorttv/bean/Media;)V", "Lcom/transsion/shorttv/bean/Link;", "getLink", "setLink", "(Lcom/transsion/shorttv/bean/Link;)V", "getDescription", "setDescription", "J", "getPlayProgress", "setPlayProgress", "(J)V", "getDownloadStatus", "setDownloadStatus", "getNeedPaid", "setNeedPaid", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTVItem implements Serializable {
    private String description;
    private transient int downloadStatus;
    @SerializedName("ep")

    /* renamed from: ep  reason: collision with root package name */
    private int f65206ep;
    @SerializedName("miniId")

    /* renamed from: id  reason: collision with root package name */
    private String f65207id;
    private Link link;
    @SerializedName("needPaid")
    private int needPaid;
    private transient long playProgress;
    @SerializedName("se")

    /* renamed from: se  reason: collision with root package name */
    private int f65208se;
    @SerializedName("subjectId")
    private String subjectId;
    @SerializedName("video")
    private Media video;
    @SerializedName("videoId")
    private String videoId;

    public ShortTVItem() {
        this((String) null, (String) null, 0, 0, (String) null, (Media) null, (Link) null, (String) null, 0, 0, 0, 2047, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ShortTVItem copy$default(ShortTVItem shortTVItem, String str, String str2, int i11, int i12, String str3, Media media, Link link2, String str4, long j11, int i13, int i14, int i15, Object obj) {
        String str5;
        String str6;
        int i16;
        int i17;
        String str7;
        Media media2;
        Link link3;
        String str8;
        long j12;
        int i18;
        int i19;
        ShortTVItem shortTVItem2 = shortTVItem;
        int i20 = i15;
        if ((i20 & 1) != 0) {
            str5 = shortTVItem2.f65207id;
        } else {
            str5 = str;
        }
        if ((i20 & 2) != 0) {
            str6 = shortTVItem2.subjectId;
        } else {
            str6 = str2;
        }
        if ((i20 & 4) != 0) {
            i16 = shortTVItem2.f65208se;
        } else {
            i16 = i11;
        }
        if ((i20 & 8) != 0) {
            i17 = shortTVItem2.f65206ep;
        } else {
            i17 = i12;
        }
        if ((i20 & 16) != 0) {
            str7 = shortTVItem2.videoId;
        } else {
            str7 = str3;
        }
        if ((i20 & 32) != 0) {
            media2 = shortTVItem2.video;
        } else {
            media2 = media;
        }
        if ((i20 & 64) != 0) {
            link3 = shortTVItem2.link;
        } else {
            link3 = link2;
        }
        if ((i20 & 128) != 0) {
            str8 = shortTVItem2.description;
        } else {
            str8 = str4;
        }
        if ((i20 & 256) != 0) {
            j12 = shortTVItem2.playProgress;
        } else {
            j12 = j11;
        }
        if ((i20 & 512) != 0) {
            i18 = shortTVItem2.downloadStatus;
        } else {
            i18 = i13;
        }
        if ((i20 & 1024) != 0) {
            i19 = shortTVItem2.needPaid;
        } else {
            i19 = i14;
        }
        return shortTVItem.copy(str5, str6, i16, i17, str7, media2, link3, str8, j12, i18, i19);
    }

    public final String component1() {
        return this.f65207id;
    }

    public final int component10() {
        return this.downloadStatus;
    }

    public final int component11() {
        return this.needPaid;
    }

    public final String component2() {
        return this.subjectId;
    }

    public final int component3() {
        return this.f65208se;
    }

    public final int component4() {
        return this.f65206ep;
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

    public final String component8() {
        return this.description;
    }

    public final long component9() {
        return this.playProgress;
    }

    public final ShortTVItem copy(String str, String str2, int i11, int i12, String str3, Media media, Link link2, String str4, long j11, int i13, int i14) {
        return new ShortTVItem(str, str2, i11, i12, str3, media, link2, str4, j11, i13, i14);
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
        Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.shorttv.bean.ShortTVItem");
        ShortTVItem shortTVItem = (ShortTVItem) obj;
        if (Intrinsics.c(this.subjectId, shortTVItem.subjectId) && this.f65208se == shortTVItem.f65208se && this.f65206ep == shortTVItem.f65206ep) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDownloadStatus() {
        return this.downloadStatus;
    }

    public final int getEp() {
        return this.f65206ep;
    }

    public final String getId() {
        return this.f65207id;
    }

    public final Link getLink() {
        return this.link;
    }

    public final int getNeedPaid() {
        return this.needPaid;
    }

    public final long getPlayProgress() {
        return this.playProgress;
    }

    public final int getSe() {
        return this.f65208se;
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
        return (((i11 * 31) + this.f65208se) * 31) + this.f65206ep;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDownloadStatus(int i11) {
        this.downloadStatus = i11;
    }

    public final void setEp(int i11) {
        this.f65206ep = i11;
    }

    public final void setId(String str) {
        this.f65207id = str;
    }

    public final void setLink(Link link2) {
        this.link = link2;
    }

    public final void setNeedPaid(int i11) {
        this.needPaid = i11;
    }

    public final void setPlayProgress(long j11) {
        this.playProgress = j11;
    }

    public final void setSe(int i11) {
        this.f65208se = i11;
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

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final ao.e toMediaSource() {
        /*
            r11 = this;
            com.transsion.shorttv.utils.h r0 = com.transsion.shorttv.utils.h.f65860a
            com.tencent.mmkv.MMKV r0 = r0.d()
            java.lang.String r1 = "k_short_tv_resolution"
            r2 = 0
            int r0 = r0.getInt(r1, r2)
            com.transsion.shorttv.bean.Media r1 = r11.video
            r2 = 0
            if (r1 == 0) goto L_0x001d
            java.util.List r1 = r1.getAddressList()
            if (r1 == 0) goto L_0x001d
            com.transsion.shorttv.bean.Video r0 = com.transsion.shorttv.utils.i.d(r1, r0)
            goto L_0x001e
        L_0x001d:
            r0 = r2
        L_0x001e:
            if (r0 == 0) goto L_0x0029
            java.lang.String r0 = r0.getUrl()
            if (r0 != 0) goto L_0x0027
            goto L_0x0029
        L_0x0027:
            r5 = r0
            goto L_0x0039
        L_0x0029:
            com.transsion.shorttv.bean.Media r0 = r11.video
            if (r0 == 0) goto L_0x0038
            com.transsion.shorttv.bean.Video r0 = r0.getVideoAddress()
            if (r0 == 0) goto L_0x0038
            java.lang.String r0 = r0.getUrl()
            goto L_0x0027
        L_0x0038:
            r5 = r2
        L_0x0039:
            if (r5 == 0) goto L_0x0050
            int r0 = r5.length()
            if (r0 != 0) goto L_0x0042
            goto L_0x0050
        L_0x0042:
            ao.e r2 = new ao.e
            int r6 = r11.f65206ep
            r9 = 24
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r2
            r4 = r5
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
        L_0x0050:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.bean.ShortTVItem.toMediaSource():ao.e");
    }

    public String toString() {
        String str = this.f65207id;
        String str2 = this.subjectId;
        int i11 = this.f65208se;
        int i12 = this.f65206ep;
        String str3 = this.videoId;
        Media media = this.video;
        Link link2 = this.link;
        String str4 = this.description;
        long j11 = this.playProgress;
        int i13 = this.downloadStatus;
        int i14 = this.needPaid;
        return "ShortTVItem(id=" + str + ", subjectId=" + str2 + ", se=" + i11 + ", ep=" + i12 + ", videoId=" + str3 + ", video=" + media + ", link=" + link2 + ", description=" + str4 + ", playProgress=" + j11 + ", downloadStatus=" + i13 + ", needPaid=" + i14 + ")";
    }

    public final String toStringAboutLock() {
        String str = this.f65207id;
        int i11 = this.f65206ep;
        int i12 = this.needPaid;
        return "ShortTVItem(miniId=" + str + ", ep=" + i11 + ", needPaid=" + i12 + ")";
    }

    public ShortTVItem(String str, String str2, int i11, int i12, String str3, Media media, Link link2, String str4, long j11, int i13, int i14) {
        this.f65207id = str;
        this.subjectId = str2;
        this.f65208se = i11;
        this.f65206ep = i12;
        this.videoId = str3;
        this.video = media;
        this.link = link2;
        this.description = str4;
        this.playProgress = j11;
        this.downloadStatus = i13;
        this.needPaid = i14;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ShortTVItem(java.lang.String r14, java.lang.String r15, int r16, int r17, java.lang.String r18, com.transsion.shorttv.bean.Media r19, com.transsion.shorttv.bean.Link r20, java.lang.String r21, long r22, int r24, int r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
        /*
            r13 = this;
            r0 = r26
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r14
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r15
        L_0x0011:
            r4 = r0 & 4
            r5 = 0
            if (r4 == 0) goto L_0x0018
            r4 = r5
            goto L_0x001a
        L_0x0018:
            r4 = r16
        L_0x001a:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0020
            r6 = r5
            goto L_0x0022
        L_0x0020:
            r6 = r17
        L_0x0022:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0028
            r7 = r2
            goto L_0x002a
        L_0x0028:
            r7 = r18
        L_0x002a:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0030
            r8 = r2
            goto L_0x0032
        L_0x0030:
            r8 = r19
        L_0x0032:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0038
            r9 = r2
            goto L_0x003a
        L_0x0038:
            r9 = r20
        L_0x003a:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x003f
            goto L_0x0041
        L_0x003f:
            r2 = r21
        L_0x0041:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r22
        L_0x004a:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L_0x0050
            r12 = r5
            goto L_0x0052
        L_0x0050:
            r12 = r24
        L_0x0052:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0057
            goto L_0x0059
        L_0x0057:
            r5 = r25
        L_0x0059:
            r14 = r13
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r2
            r23 = r10
            r25 = r12
            r26 = r5
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.bean.ShortTVItem.<init>(java.lang.String, java.lang.String, int, int, java.lang.String, com.transsion.shorttv.bean.Media, com.transsion.shorttv.bean.Link, java.lang.String, long, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
