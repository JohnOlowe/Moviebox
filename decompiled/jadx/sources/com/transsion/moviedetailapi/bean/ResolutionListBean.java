package com.transsion.moviedetailapi.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J°\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010HHÖ\u0003J\t\u0010I\u001a\u00020\u0003HÖ\u0001J\t\u0010J\u001a\u00020\u0005HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR \u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR&\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b.\u0010\u0016\"\u0004\b/\u0010\u0018R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b0\u0010\u0016\"\u0004\b1\u0010\u0018R \u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010\u001dR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b4\u0010\u0016\"\u0004\b5\u0010\u0018¨\u0006K"}, d2 = {"Lcom/transsion/moviedetailapi/bean/ResolutionListBean;", "Ljava/io/Serializable;", "episode", "", "title", "", "downloadUrl", "linkType", "size", "uploadBy", "resourceId", "postId", "extCaptions", "", "Lcom/transsion/moviedetailapi/bean/SubtitleItem;", "se", "ep", "sourceUrl", "resolution", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getEpisode", "()Ljava/lang/Integer;", "setEpisode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getDownloadUrl", "setDownloadUrl", "getLinkType", "setLinkType", "getSize", "setSize", "getUploadBy", "setUploadBy", "getResourceId", "setResourceId", "getPostId", "setPostId", "getExtCaptions", "()Ljava/util/List;", "setExtCaptions", "(Ljava/util/List;)V", "getSe", "setSe", "getEp", "setEp", "getSourceUrl", "setSourceUrl", "getResolution", "setResolution", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/transsion/moviedetailapi/bean/ResolutionListBean;", "equals", "", "other", "", "hashCode", "toString", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
@Keep
/* compiled from: source */
public final class ResolutionListBean implements Serializable {
    @SerializedName("resourceLink")
    private String downloadUrl;
    @SerializedName("ep")

    /* renamed from: ep  reason: collision with root package name */
    private Integer f56361ep;
    @SerializedName("episode")
    private Integer episode;
    @SerializedName("extCaptions")
    private List<SubtitleItem> extCaptions;
    @SerializedName("linkType")
    private Integer linkType;
    @SerializedName("postId")
    private String postId;
    @SerializedName("resolution")
    private Integer resolution;
    @SerializedName("resourceId")
    private String resourceId;
    @SerializedName("se")

    /* renamed from: se  reason: collision with root package name */
    private Integer f56362se;
    @SerializedName("size")
    private String size;
    @SerializedName("sourceUrl")
    private String sourceUrl;
    @SerializedName("title")
    private String title;
    @SerializedName("uploadBy")
    private String uploadBy;

    public ResolutionListBean(Integer num, String str, String str2, Integer num2, String str3, String str4, String str5, String str6, List<SubtitleItem> list, Integer num3, Integer num4, String str7, Integer num5) {
        this.episode = num;
        this.title = str;
        this.downloadUrl = str2;
        this.linkType = num2;
        this.size = str3;
        this.uploadBy = str4;
        this.resourceId = str5;
        this.postId = str6;
        this.extCaptions = list;
        this.f56362se = num3;
        this.f56361ep = num4;
        this.sourceUrl = str7;
        this.resolution = num5;
    }

    public static /* synthetic */ ResolutionListBean copy$default(ResolutionListBean resolutionListBean, Integer num, String str, String str2, Integer num2, String str3, String str4, String str5, String str6, List list, Integer num3, Integer num4, String str7, Integer num5, int i11, Object obj) {
        Integer num6;
        String str8;
        String str9;
        Integer num7;
        String str10;
        String str11;
        String str12;
        String str13;
        List list2;
        Integer num8;
        Integer num9;
        String str14;
        Integer num10;
        ResolutionListBean resolutionListBean2 = resolutionListBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            num6 = resolutionListBean2.episode;
        } else {
            num6 = num;
        }
        if ((i12 & 2) != 0) {
            str8 = resolutionListBean2.title;
        } else {
            str8 = str;
        }
        if ((i12 & 4) != 0) {
            str9 = resolutionListBean2.downloadUrl;
        } else {
            str9 = str2;
        }
        if ((i12 & 8) != 0) {
            num7 = resolutionListBean2.linkType;
        } else {
            num7 = num2;
        }
        if ((i12 & 16) != 0) {
            str10 = resolutionListBean2.size;
        } else {
            str10 = str3;
        }
        if ((i12 & 32) != 0) {
            str11 = resolutionListBean2.uploadBy;
        } else {
            str11 = str4;
        }
        if ((i12 & 64) != 0) {
            str12 = resolutionListBean2.resourceId;
        } else {
            str12 = str5;
        }
        if ((i12 & 128) != 0) {
            str13 = resolutionListBean2.postId;
        } else {
            str13 = str6;
        }
        if ((i12 & 256) != 0) {
            list2 = resolutionListBean2.extCaptions;
        } else {
            list2 = list;
        }
        if ((i12 & 512) != 0) {
            num8 = resolutionListBean2.f56362se;
        } else {
            num8 = num3;
        }
        if ((i12 & 1024) != 0) {
            num9 = resolutionListBean2.f56361ep;
        } else {
            num9 = num4;
        }
        if ((i12 & 2048) != 0) {
            str14 = resolutionListBean2.sourceUrl;
        } else {
            str14 = str7;
        }
        if ((i12 & 4096) != 0) {
            num10 = resolutionListBean2.resolution;
        } else {
            num10 = num5;
        }
        return resolutionListBean.copy(num6, str8, str9, num7, str10, str11, str12, str13, list2, num8, num9, str14, num10);
    }

    public final Integer component1() {
        return this.episode;
    }

    public final Integer component10() {
        return this.f56362se;
    }

    public final Integer component11() {
        return this.f56361ep;
    }

    public final String component12() {
        return this.sourceUrl;
    }

    public final Integer component13() {
        return this.resolution;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.downloadUrl;
    }

    public final Integer component4() {
        return this.linkType;
    }

    public final String component5() {
        return this.size;
    }

    public final String component6() {
        return this.uploadBy;
    }

    public final String component7() {
        return this.resourceId;
    }

    public final String component8() {
        return this.postId;
    }

    public final List<SubtitleItem> component9() {
        return this.extCaptions;
    }

    public final ResolutionListBean copy(Integer num, String str, String str2, Integer num2, String str3, String str4, String str5, String str6, List<SubtitleItem> list, Integer num3, Integer num4, String str7, Integer num5) {
        return new ResolutionListBean(num, str, str2, num2, str3, str4, str5, str6, list, num3, num4, str7, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolutionListBean)) {
            return false;
        }
        ResolutionListBean resolutionListBean = (ResolutionListBean) obj;
        if (Intrinsics.c(this.episode, resolutionListBean.episode) && Intrinsics.c(this.title, resolutionListBean.title) && Intrinsics.c(this.downloadUrl, resolutionListBean.downloadUrl) && Intrinsics.c(this.linkType, resolutionListBean.linkType) && Intrinsics.c(this.size, resolutionListBean.size) && Intrinsics.c(this.uploadBy, resolutionListBean.uploadBy) && Intrinsics.c(this.resourceId, resolutionListBean.resourceId) && Intrinsics.c(this.postId, resolutionListBean.postId) && Intrinsics.c(this.extCaptions, resolutionListBean.extCaptions) && Intrinsics.c(this.f56362se, resolutionListBean.f56362se) && Intrinsics.c(this.f56361ep, resolutionListBean.f56361ep) && Intrinsics.c(this.sourceUrl, resolutionListBean.sourceUrl) && Intrinsics.c(this.resolution, resolutionListBean.resolution)) {
            return true;
        }
        return false;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final Integer getEp() {
        return this.f56361ep;
    }

    public final Integer getEpisode() {
        return this.episode;
    }

    public final List<SubtitleItem> getExtCaptions() {
        return this.extCaptions;
    }

    public final Integer getLinkType() {
        return this.linkType;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final Integer getSe() {
        return this.f56362se;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUploadBy() {
        return this.uploadBy;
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
        Integer num = this.episode;
        int i23 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i24 = i11 * 31;
        String str = this.title;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i25 = (i24 + i12) * 31;
        String str2 = this.downloadUrl;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i26 = (i25 + i13) * 31;
        Integer num2 = this.linkType;
        if (num2 == null) {
            i14 = 0;
        } else {
            i14 = num2.hashCode();
        }
        int i27 = (i26 + i14) * 31;
        String str3 = this.size;
        if (str3 == null) {
            i15 = 0;
        } else {
            i15 = str3.hashCode();
        }
        int i28 = (i27 + i15) * 31;
        String str4 = this.uploadBy;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i29 = (i28 + i16) * 31;
        String str5 = this.resourceId;
        if (str5 == null) {
            i17 = 0;
        } else {
            i17 = str5.hashCode();
        }
        int i30 = (i29 + i17) * 31;
        String str6 = this.postId;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i31 = (i30 + i18) * 31;
        List<SubtitleItem> list = this.extCaptions;
        if (list == null) {
            i19 = 0;
        } else {
            i19 = list.hashCode();
        }
        int i32 = (i31 + i19) * 31;
        Integer num3 = this.f56362se;
        if (num3 == null) {
            i20 = 0;
        } else {
            i20 = num3.hashCode();
        }
        int i33 = (i32 + i20) * 31;
        Integer num4 = this.f56361ep;
        if (num4 == null) {
            i21 = 0;
        } else {
            i21 = num4.hashCode();
        }
        int i34 = (i33 + i21) * 31;
        String str7 = this.sourceUrl;
        if (str7 == null) {
            i22 = 0;
        } else {
            i22 = str7.hashCode();
        }
        int i35 = (i34 + i22) * 31;
        Integer num5 = this.resolution;
        if (num5 != null) {
            i23 = num5.hashCode();
        }
        return i35 + i23;
    }

    public final void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public final void setEp(Integer num) {
        this.f56361ep = num;
    }

    public final void setEpisode(Integer num) {
        this.episode = num;
    }

    public final void setExtCaptions(List<SubtitleItem> list) {
        this.extCaptions = list;
    }

    public final void setLinkType(Integer num) {
        this.linkType = num;
    }

    public final void setPostId(String str) {
        this.postId = str;
    }

    public final void setResolution(Integer num) {
        this.resolution = num;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setSe(Integer num) {
        this.f56362se = num;
    }

    public final void setSize(String str) {
        this.size = str;
    }

    public final void setSourceUrl(String str) {
        this.sourceUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUploadBy(String str) {
        this.uploadBy = str;
    }

    public String toString() {
        Integer num = this.episode;
        String str = this.title;
        String str2 = this.downloadUrl;
        Integer num2 = this.linkType;
        String str3 = this.size;
        String str4 = this.uploadBy;
        String str5 = this.resourceId;
        String str6 = this.postId;
        List<SubtitleItem> list = this.extCaptions;
        Integer num3 = this.f56362se;
        Integer num4 = this.f56361ep;
        String str7 = this.sourceUrl;
        Integer num5 = this.resolution;
        return "ResolutionListBean(episode=" + num + ", title=" + str + ", downloadUrl=" + str2 + ", linkType=" + num2 + ", size=" + str3 + ", uploadBy=" + str4 + ", resourceId=" + str5 + ", postId=" + str6 + ", extCaptions=" + list + ", se=" + num3 + ", ep=" + num4 + ", sourceUrl=" + str7 + ", resolution=" + num5 + ")";
    }
}
