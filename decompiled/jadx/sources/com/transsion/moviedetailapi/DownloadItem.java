package com.transsion.moviedetailapi;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.http2.Settings;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\b\u0018\u00002\u00020\u0001B³\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010P\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010SH\u0002J\b\u0010T\u001a\u00020\u0007H\u0016J\u0006\u0010U\u001a\u00020VJ\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0007HÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00103J\u0011\u0010_\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\t\u0010`\u001a\u00020\u0007HÆ\u0003J\t\u0010a\u001a\u00020\u0007HÆ\u0003J\u0010\u0010b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0018HÆ\u0003JÚ\u0001\u0010h\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0002\u0010iJ\t\u0010j\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010\u001eR \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001c\"\u0004\b/\u0010\u001eR(\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0016\n\u0002\u00106\u0012\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R&\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010$\"\u0004\b<\u0010&R\u001e\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010$\"\u0004\b>\u0010&R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b?\u00103\"\u0004\b@\u00105R \u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001c\"\u0004\bB\u0010\u001eR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\bC\u00103\"\u0004\bD\u00105R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\bE\u00103\"\u0004\bF\u00105R \u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u001c\"\u0004\bH\u0010\u001eR \u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010M\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\bN\u0010(\"\u0004\bO\u0010*¨\u0006k"}, d2 = {"Lcom/transsion/moviedetailapi/DownloadItem;", "Ljava/io/Serializable;", "resourceId", "", "name", "url", "linkType", "", "size", "", "uploadBy", "postId", "epse", "extSubtitle", "", "Lcom/transsion/moviedetailapi/bean/SubtitleItem;", "se", "ep", "status", "sourceUrl", "resolution", "requireMemberType", "memberIcon", "vipInfo", "Lcom/transsion/baselib/db/download/VipInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/baselib/db/download/VipInfo;)V", "getResourceId", "()Ljava/lang/String;", "setResourceId", "(Ljava/lang/String;)V", "getName", "setName", "getUrl", "setUrl", "getLinkType", "()I", "setLinkType", "(I)V", "getSize", "()Ljava/lang/Long;", "setSize", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getUploadBy", "setUploadBy", "getPostId", "setPostId", "getEpse$annotations", "()V", "getEpse", "()Ljava/lang/Integer;", "setEpse", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getExtSubtitle", "()Ljava/util/List;", "setExtSubtitle", "(Ljava/util/List;)V", "getSe", "setSe", "getEp", "setEp", "getStatus", "setStatus", "getSourceUrl", "setSourceUrl", "getResolution", "setResolution", "getRequireMemberType", "setRequireMemberType", "getMemberIcon", "setMemberIcon", "getVipInfo", "()Lcom/transsion/baselib/db/download/VipInfo;", "setVipInfo", "(Lcom/transsion/baselib/db/download/VipInfo;)V", "duration", "getDuration", "setDuration", "equals", "", "other", "", "hashCode", "toDownloadBean", "Lcom/transsion/baselib/db/download/DownloadBean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/baselib/db/download/VipInfo;)Lcom/transsion/moviedetailapi/DownloadItem;", "toString", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class DownloadItem implements Serializable {
    @SerializedName("duration")
    private Long duration;
    @SerializedName("ep")

    /* renamed from: ep  reason: collision with root package name */
    private int f1984ep;
    @SerializedName("episode")
    private Integer epse;
    @SerializedName("extCaptions")
    private List<SubtitleItem> extSubtitle;
    @SerializedName("linkType")
    private int linkType;
    @SerializedName("memberIcon")
    private String memberIcon;
    @SerializedName("title")
    private String name;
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
    private int f1985se;
    @SerializedName("size")
    private Long size;
    @SerializedName("sourceUrl")
    private String sourceUrl;
    private transient Integer status;
    @SerializedName("uploadBy")
    private String uploadBy;
    @SerializedName("resourceLink")
    private String url;
    @SerializedName("vipInfo")
    private VipInfo vipInfo;

    public DownloadItem(String str, String str2, String str3, int i11, Long l11, String str4, String str5, Integer num, List<SubtitleItem> list, int i12, int i13, Integer num2, String str6, Integer num3, Integer num4, String str7, VipInfo vipInfo2) {
        this.resourceId = str;
        this.name = str2;
        this.url = str3;
        this.linkType = i11;
        this.size = l11;
        this.uploadBy = str4;
        this.postId = str5;
        this.epse = num;
        this.extSubtitle = list;
        this.f1985se = i12;
        this.f1984ep = i13;
        this.status = num2;
        this.sourceUrl = str6;
        this.resolution = num3;
        this.requireMemberType = num4;
        this.memberIcon = str7;
        this.vipInfo = vipInfo2;
    }

    public static /* synthetic */ DownloadItem copy$default(DownloadItem downloadItem, String str, String str2, String str3, int i11, Long l11, String str4, String str5, Integer num, List list, int i12, int i13, Integer num2, String str6, Integer num3, Integer num4, String str7, VipInfo vipInfo2, int i14, Object obj) {
        DownloadItem downloadItem2 = downloadItem;
        int i15 = i14;
        return downloadItem.copy((i15 & 1) != 0 ? downloadItem2.resourceId : str, (i15 & 2) != 0 ? downloadItem2.name : str2, (i15 & 4) != 0 ? downloadItem2.url : str3, (i15 & 8) != 0 ? downloadItem2.linkType : i11, (i15 & 16) != 0 ? downloadItem2.size : l11, (i15 & 32) != 0 ? downloadItem2.uploadBy : str4, (i15 & 64) != 0 ? downloadItem2.postId : str5, (i15 & 128) != 0 ? downloadItem2.epse : num, (i15 & 256) != 0 ? downloadItem2.extSubtitle : list, (i15 & 512) != 0 ? downloadItem2.f1985se : i12, (i15 & 1024) != 0 ? downloadItem2.f1984ep : i13, (i15 & 2048) != 0 ? downloadItem2.status : num2, (i15 & 4096) != 0 ? downloadItem2.sourceUrl : str6, (i15 & 8192) != 0 ? downloadItem2.resolution : num3, (i15 & 16384) != 0 ? downloadItem2.requireMemberType : num4, (i15 & 32768) != 0 ? downloadItem2.memberIcon : str7, (i15 & 65536) != 0 ? downloadItem2.vipInfo : vipInfo2);
    }

    @Deprecated
    public static /* synthetic */ void getEpse$annotations() {
    }

    public final String component1() {
        return this.resourceId;
    }

    public final int component10() {
        return this.f1985se;
    }

    public final int component11() {
        return this.f1984ep;
    }

    public final Integer component12() {
        return this.status;
    }

    public final String component13() {
        return this.sourceUrl;
    }

    public final Integer component14() {
        return this.resolution;
    }

    public final Integer component15() {
        return this.requireMemberType;
    }

    public final String component16() {
        return this.memberIcon;
    }

    public final VipInfo component17() {
        return this.vipInfo;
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

    public final List<SubtitleItem> component9() {
        return this.extSubtitle;
    }

    public final DownloadItem copy(String str, String str2, String str3, int i11, Long l11, String str4, String str5, Integer num, List<SubtitleItem> list, int i12, int i13, Integer num2, String str6, Integer num3, Integer num4, String str7, VipInfo vipInfo2) {
        return new DownloadItem(str, str2, str3, i11, l11, str4, str5, num, list, i12, i13, num2, str6, num3, num4, str7, vipInfo2);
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
        return this.f1984ep;
    }

    public final Integer getEpse() {
        return this.epse;
    }

    public final List<SubtitleItem> getExtSubtitle() {
        return this.extSubtitle;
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
        return this.f1985se;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getUploadBy() {
        return this.uploadBy;
    }

    public final String getUrl() {
        return this.url;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public int hashCode() {
        String str = this.resourceId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final void setDuration(Long l11) {
        this.duration = l11;
    }

    public final void setEp(int i11) {
        this.f1984ep = i11;
    }

    public final void setEpse(Integer num) {
        this.epse = num;
    }

    public final void setExtSubtitle(List<SubtitleItem> list) {
        this.extSubtitle = list;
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
        this.f1985se = i11;
    }

    public final void setSize(Long l11) {
        this.size = l11;
    }

    public final void setSourceUrl(String str) {
        this.sourceUrl = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setUploadBy(String str) {
        this.uploadBy = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setVipInfo(VipInfo vipInfo2) {
        this.vipInfo = vipInfo2;
    }

    public final DownloadBean toDownloadBean() {
        String str;
        String str2;
        String str3;
        int i11;
        String str4 = this.url;
        if (str4 == null) {
            str = "";
        } else {
            str = str4;
        }
        String str5 = this.resourceId;
        if (str5 == null) {
            str2 = "";
        } else {
            str2 = str5;
        }
        String str6 = this.name;
        if (str6 == null) {
            str3 = "";
        } else {
            str3 = str6;
        }
        DownloadBean downloadBean = r1;
        DownloadBean downloadBean2 = new DownloadBean(str, str2, str3, "", this.size, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
        String str7 = this.uploadBy;
        if (str7 == null) {
            str7 = "";
        }
        DownloadBean downloadBean3 = downloadBean;
        downloadBean3.setUploadBy(str7);
        String str8 = this.sourceUrl;
        if (str8 == null) {
            str8 = "";
        }
        downloadBean3.setSourceUrl(str8);
        downloadBean3.setPostId(this.postId);
        Integer num = this.epse;
        int i12 = 0;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        downloadBean3.setEpse(i11);
        downloadBean3.setEp(this.f1984ep);
        downloadBean3.setSe(this.f1985se);
        downloadBean3.setDuration(this.duration);
        Integer num2 = this.resolution;
        if (num2 != null) {
            i12 = num2.intValue();
        }
        downloadBean3.setResolution(i12);
        return downloadBean3;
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
        List<SubtitleItem> list = this.extSubtitle;
        int i12 = this.f1985se;
        int i13 = this.f1984ep;
        Integer num2 = this.status;
        String str6 = this.sourceUrl;
        Integer num3 = this.resolution;
        Integer num4 = this.requireMemberType;
        String str7 = this.memberIcon;
        VipInfo vipInfo2 = this.vipInfo;
        return "DownloadItem(resourceId=" + str + ", name=" + str2 + ", url=" + str3 + ", linkType=" + i11 + ", size=" + l11 + ", uploadBy=" + str4 + ", postId=" + str5 + ", epse=" + num + ", extSubtitle=" + list + ", se=" + i12 + ", ep=" + i13 + ", status=" + num2 + ", sourceUrl=" + str6 + ", resolution=" + num3 + ", requireMemberType=" + num4 + ", memberIcon=" + str7 + ", vipInfo=" + vipInfo2 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DownloadItem(String str, String str2, String str3, int i11, Long l11, String str4, String str5, Integer num, List list, int i12, int i13, Integer num2, String str6, Integer num3, Integer num4, String str7, VipInfo vipInfo2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i11, l11, str4, str5, (i14 & 128) != 0 ? 0 : num, list, i12, i13, num2, str6, num3, num4, str7, vipInfo2);
    }
}
