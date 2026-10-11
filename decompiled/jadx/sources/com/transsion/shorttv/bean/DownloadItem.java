package com.transsion.shorttv.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010U\u001a\u00020D2\b\u0010V\u001a\u0004\u0018\u00010WH\u0002J\b\u0010X\u001a\u00020\u0007H\u0016J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0007HÆ\u0003J\u0010\u0010]\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010`\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010.J\t\u0010a\u001a\u00020\u0007HÆ\u0003J\t\u0010b\u001a\u00020\u0007HÆ\u0003J\t\u0010c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jº\u0001\u0010h\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010iJ\t\u0010j\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010\u0019R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010\u0019R(\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0016\n\u0002\u00101\u0012\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R\u001e\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R\u001a\u0010\u000f\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010!R \u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0017\"\u0004\b9\u0010\u0019R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b:\u0010.\"\u0004\b;\u00100R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b<\u0010.\"\u0004\b=\u00100R \u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0017\"\u0004\b?\u0010\u0019R\"\u0010@\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\bA\u0010#\"\u0004\bB\u0010%R\u001a\u0010C\u001a\u00020DX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010E\"\u0004\bF\u0010GR\u001a\u0010H\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u001f\"\u0004\bJ\u0010!R\u001a\u0010K\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0017\"\u0004\bM\u0010\u0019R\u001c\u0010N\u001a\u0004\u0018\u00010OX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0011\u0010T\u001a\u00020D8F¢\u0006\u0006\u001a\u0004\bT\u0010E¨\u0006k"}, d2 = {"Lcom/transsion/shorttv/bean/DownloadItem;", "Ljava/io/Serializable;", "resourceId", "", "name", "url", "linkType", "", "size", "", "uploadBy", "postId", "epse", "se", "ep", "status", "sourceUrl", "resolution", "requireMemberType", "memberIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IIILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getResourceId", "()Ljava/lang/String;", "setResourceId", "(Ljava/lang/String;)V", "getName", "setName", "getUrl", "setUrl", "getLinkType", "()I", "setLinkType", "(I)V", "getSize", "()Ljava/lang/Long;", "setSize", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getUploadBy", "setUploadBy", "getPostId", "setPostId", "getEpse$annotations", "()V", "getEpse", "()Ljava/lang/Integer;", "setEpse", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSe", "setSe", "getEp", "setEp", "getStatus", "setStatus", "getSourceUrl", "setSourceUrl", "getResolution", "setResolution", "getRequireMemberType", "setRequireMemberType", "getMemberIcon", "setMemberIcon", "duration", "getDuration", "setDuration", "isCheck", "", "()Z", "setCheck", "(Z)V", "position", "getPosition", "setPosition", "taskId", "getTaskId", "setTaskId", "episodeItem", "Lcom/transsion/shorttv/bean/ShortTVItem;", "getEpisodeItem", "()Lcom/transsion/shorttv/bean/ShortTVItem;", "setEpisodeItem", "(Lcom/transsion/shorttv/bean/ShortTVItem;)V", "isAvailable", "equals", "other", "", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IIILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/shorttv/bean/DownloadItem;", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class DownloadItem implements Serializable {
    @SerializedName("duration")
    private Long duration;
    @SerializedName("ep")

    /* renamed from: ep  reason: collision with root package name */
    private int f65202ep;
    private transient ShortTVItem episodeItem;
    @SerializedName("episode")
    private Integer epse;
    private transient boolean isCheck;
    @SerializedName("linkType")
    private int linkType;
    @SerializedName("memberIcon")
    private String memberIcon;
    @SerializedName("title")
    private String name;
    private transient int position;
    @SerializedName("postId")
    private String postId;
    @SerializedName("requireMemberType")
    private Integer requireMemberType;
    @SerializedName("resolution")
    private Integer resolution;
    @SerializedName("resourceId")
    private String resourceId;
    @SerializedName("se")

    /* renamed from: se  reason: collision with root package name */
    private int f65203se;
    @SerializedName("size")
    private Long size;
    @SerializedName("sourceUrl")
    private String sourceUrl;
    private transient int status;
    private transient String taskId;
    @SerializedName("uploadBy")
    private String uploadBy;
    @SerializedName("resourceLink")
    private String url;

    public DownloadItem(String str, String str2, String str3, int i11, Long l11, String str4, String str5, Integer num, int i12, int i13, int i14, String str6, Integer num2, Integer num3, String str7) {
        this.resourceId = str;
        this.name = str2;
        this.url = str3;
        this.linkType = i11;
        this.size = l11;
        this.uploadBy = str4;
        this.postId = str5;
        this.epse = num;
        this.f65203se = i12;
        this.f65202ep = i13;
        this.status = i14;
        this.sourceUrl = str6;
        this.resolution = num2;
        this.requireMemberType = num3;
        this.memberIcon = str7;
        this.position = -1;
        this.taskId = "";
    }

    public static /* synthetic */ DownloadItem copy$default(DownloadItem downloadItem, String str, String str2, String str3, int i11, Long l11, String str4, String str5, Integer num, int i12, int i13, int i14, String str6, Integer num2, Integer num3, String str7, int i15, Object obj) {
        DownloadItem downloadItem2 = downloadItem;
        int i16 = i15;
        return downloadItem.copy((i16 & 1) != 0 ? downloadItem2.resourceId : str, (i16 & 2) != 0 ? downloadItem2.name : str2, (i16 & 4) != 0 ? downloadItem2.url : str3, (i16 & 8) != 0 ? downloadItem2.linkType : i11, (i16 & 16) != 0 ? downloadItem2.size : l11, (i16 & 32) != 0 ? downloadItem2.uploadBy : str4, (i16 & 64) != 0 ? downloadItem2.postId : str5, (i16 & 128) != 0 ? downloadItem2.epse : num, (i16 & 256) != 0 ? downloadItem2.f65203se : i12, (i16 & 512) != 0 ? downloadItem2.f65202ep : i13, (i16 & 1024) != 0 ? downloadItem2.status : i14, (i16 & 2048) != 0 ? downloadItem2.sourceUrl : str6, (i16 & 4096) != 0 ? downloadItem2.resolution : num2, (i16 & 8192) != 0 ? downloadItem2.requireMemberType : num3, (i16 & 16384) != 0 ? downloadItem2.memberIcon : str7);
    }

    public final String component1() {
        return this.resourceId;
    }

    public final int component10() {
        return this.f65202ep;
    }

    public final int component11() {
        return this.status;
    }

    public final String component12() {
        return this.sourceUrl;
    }

    public final Integer component13() {
        return this.resolution;
    }

    public final Integer component14() {
        return this.requireMemberType;
    }

    public final String component15() {
        return this.memberIcon;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.url;
    }

    public final int component4() {
        return this.linkType;
    }

    public final Long component5() {
        return this.size;
    }

    public final String component6() {
        return this.uploadBy;
    }

    public final String component7() {
        return this.postId;
    }

    public final Integer component8() {
        return this.epse;
    }

    public final int component9() {
        return this.f65203se;
    }

    public final DownloadItem copy(String str, String str2, String str3, int i11, Long l11, String str4, String str5, Integer num, int i12, int i13, int i14, String str6, Integer num2, Integer num3, String str7) {
        return new DownloadItem(str, str2, str3, i11, l11, str4, str5, num, i12, i13, i14, str6, num2, num3, str7);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DownloadItem) || TextUtils.isEmpty(this.resourceId) || !TextUtils.equals(this.resourceId, ((DownloadItem) obj).resourceId)) {
            return false;
        }
        return true;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final int getEp() {
        return this.f65202ep;
    }

    public final ShortTVItem getEpisodeItem() {
        return this.episodeItem;
    }

    public final Integer getEpse() {
        return this.epse;
    }

    public final int getLinkType() {
        return this.linkType;
    }

    public final String getMemberIcon() {
        return this.memberIcon;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final Integer getRequireMemberType() {
        return this.requireMemberType;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getSe() {
        return this.f65203se;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getUploadBy() {
        return this.uploadBy;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.resourceId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean isAvailable() {
        int i11 = this.status;
        if (i11 == 0 || i11 == 7) {
            return false;
        }
        return true;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final void setCheck(boolean z10) {
        this.isCheck = z10;
    }

    public final void setDuration(Long l11) {
        this.duration = l11;
    }

    public final void setEp(int i11) {
        this.f65202ep = i11;
    }

    public final void setEpisodeItem(ShortTVItem shortTVItem) {
        this.episodeItem = shortTVItem;
    }

    public final void setEpse(Integer num) {
        this.epse = num;
    }

    public final void setLinkType(int i11) {
        this.linkType = i11;
    }

    public final void setMemberIcon(String str) {
        this.memberIcon = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPosition(int i11) {
        this.position = i11;
    }

    public final void setPostId(String str) {
        this.postId = str;
    }

    public final void setRequireMemberType(Integer num) {
        this.requireMemberType = num;
    }

    public final void setResolution(Integer num) {
        this.resolution = num;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setSe(int i11) {
        this.f65203se = i11;
    }

    public final void setSize(Long l11) {
        this.size = l11;
    }

    public final void setSourceUrl(String str) {
        this.sourceUrl = str;
    }

    public final void setStatus(int i11) {
        this.status = i11;
    }

    public final void setTaskId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.taskId = str;
    }

    public final void setUploadBy(String str) {
        this.uploadBy = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        String str = this.resourceId;
        String str2 = this.name;
        String str3 = this.url;
        int i11 = this.linkType;
        Long l11 = this.size;
        String str4 = this.uploadBy;
        String str5 = this.postId;
        Integer num = this.epse;
        int i12 = this.f65203se;
        int i13 = this.f65202ep;
        int i14 = this.status;
        String str6 = this.sourceUrl;
        Integer num2 = this.resolution;
        Integer num3 = this.requireMemberType;
        String str7 = this.memberIcon;
        return "DownloadItem(resourceId=" + str + ", name=" + str2 + ", url=" + str3 + ", linkType=" + i11 + ", size=" + l11 + ", uploadBy=" + str4 + ", postId=" + str5 + ", epse=" + num + ", se=" + i12 + ", ep=" + i13 + ", status=" + i14 + ", sourceUrl=" + str6 + ", resolution=" + num2 + ", requireMemberType=" + num3 + ", memberIcon=" + str7 + ")";
    }

    @Deprecated
    public static /* synthetic */ void getEpse$annotations() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DownloadItem(java.lang.String r20, java.lang.String r21, java.lang.String r22, int r23, java.lang.Long r24, java.lang.String r25, java.lang.String r26, java.lang.Integer r27, int r28, int r29, int r30, java.lang.String r31, java.lang.Integer r32, java.lang.Integer r33, java.lang.String r34, int r35, kotlin.jvm.internal.DefaultConstructorMarker r36) {
        /*
            r19 = this;
            r0 = r35
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L_0x000d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r11 = r1
            goto L_0x000f
        L_0x000d:
            r11 = r27
        L_0x000f:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0015
            r14 = r2
            goto L_0x0017
        L_0x0015:
            r14 = r30
        L_0x0017:
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r12 = r28
            r13 = r29
            r15 = r31
            r16 = r32
            r17 = r33
            r18 = r34
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.bean.DownloadItem.<init>(java.lang.String, java.lang.String, java.lang.String, int, java.lang.Long, java.lang.String, java.lang.String, java.lang.Integer, int, int, int, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
