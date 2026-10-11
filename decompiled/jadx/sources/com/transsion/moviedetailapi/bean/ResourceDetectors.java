package com.transsion.moviedetailapi.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.moviedetailapi.DownloadItem;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010?\u001a\u00020@J\u0006\u0010A\u001a\u00020@J\u0006\u0010B\u001a\u00020@J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010F\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010M\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\u0011\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014HÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJÂ\u0001\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010RJ\u0013\u0010S\u001a\u00020@2\b\u0010T\u001a\u0004\u0018\u00010UHÖ\u0003J\t\u0010V\u001a\u00020\u0003HÖ\u0001J\t\u0010W\u001a\u00020\bHÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R \u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R \u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R \u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010&\"\u0004\b0\u0010(R \u0010\r\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010&\"\u0004\b2\u0010(R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b3\u0010!\"\u0004\b4\u0010#R \u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010&\"\u0004\b6\u0010(R&\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R&\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00108\"\u0004\b<\u0010:R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u0010\u001c¨\u0006X"}, d2 = {"Lcom/transsion/moviedetailapi/bean/ResourceDetectors;", "Ljava/io/Serializable;", "type", "", "totalEpisode", "totalSize", "", "uploadTime", "", "uploadBy", "resourceLink", "downloadUrl", "source", "resourceId", "firstSize", "postId", "extSubtitle", "", "Lcom/transsion/moviedetailapi/bean/SubtitleItem;", "resolutionList", "", "Lcom/transsion/moviedetailapi/DownloadItem;", "resolution", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getType", "()Ljava/lang/Integer;", "setType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTotalEpisode", "setTotalEpisode", "getTotalSize", "()Ljava/lang/Long;", "setTotalSize", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getUploadTime", "()Ljava/lang/String;", "setUploadTime", "(Ljava/lang/String;)V", "getUploadBy", "setUploadBy", "getResourceLink", "setResourceLink", "getDownloadUrl", "setDownloadUrl", "getSource", "setSource", "getResourceId", "setResourceId", "getFirstSize", "setFirstSize", "getPostId", "setPostId", "getExtSubtitle", "()Ljava/util/List;", "setExtSubtitle", "(Ljava/util/List;)V", "getResolutionList", "setResolutionList", "getResolution", "setResolution", "isSingleResource", "", "isCollection", "isMultiResolution", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/transsion/moviedetailapi/bean/ResourceDetectors;", "equals", "other", "", "hashCode", "toString", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ResourceDetectors implements Serializable {
    @SerializedName("downloadUrl")
    private String downloadUrl;
    @SerializedName("extCaptions")
    private List<SubtitleItem> extSubtitle;
    @SerializedName("firstSize")
    private Long firstSize;
    @SerializedName("postId")
    private String postId;
    private transient Integer resolution;
    @SerializedName("resolutionList")
    private List<DownloadItem> resolutionList;
    @SerializedName("resourceId")
    private String resourceId;
    @SerializedName("resourceLink")
    private String resourceLink;
    @SerializedName("source")
    private String source;
    @SerializedName("totalEpisode")
    private Integer totalEpisode;
    @SerializedName("totalSize")
    private Long totalSize;
    @SerializedName("type")
    private Integer type;
    @SerializedName("uploadBy")
    private String uploadBy;
    @SerializedName("uploadTime")
    private String uploadTime;

    public ResourceDetectors() {
        this((Integer) null, (Integer) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (List) null, (List) null, (Integer) null, 16383, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ResourceDetectors copy$default(ResourceDetectors resourceDetectors, Integer num, Integer num2, Long l11, String str, String str2, String str3, String str4, String str5, String str6, Long l12, String str7, List list, List list2, Integer num3, int i11, Object obj) {
        ResourceDetectors resourceDetectors2 = resourceDetectors;
        int i12 = i11;
        return resourceDetectors.copy((i12 & 1) != 0 ? resourceDetectors2.type : num, (i12 & 2) != 0 ? resourceDetectors2.totalEpisode : num2, (i12 & 4) != 0 ? resourceDetectors2.totalSize : l11, (i12 & 8) != 0 ? resourceDetectors2.uploadTime : str, (i12 & 16) != 0 ? resourceDetectors2.uploadBy : str2, (i12 & 32) != 0 ? resourceDetectors2.resourceLink : str3, (i12 & 64) != 0 ? resourceDetectors2.downloadUrl : str4, (i12 & 128) != 0 ? resourceDetectors2.source : str5, (i12 & 256) != 0 ? resourceDetectors2.resourceId : str6, (i12 & 512) != 0 ? resourceDetectors2.firstSize : l12, (i12 & 1024) != 0 ? resourceDetectors2.postId : str7, (i12 & 2048) != 0 ? resourceDetectors2.extSubtitle : list, (i12 & 4096) != 0 ? resourceDetectors2.resolutionList : list2, (i12 & 8192) != 0 ? resourceDetectors2.resolution : num3);
    }

    public final Integer component1() {
        return this.type;
    }

    public final Long component10() {
        return this.firstSize;
    }

    public final String component11() {
        return this.postId;
    }

    public final List<SubtitleItem> component12() {
        return this.extSubtitle;
    }

    public final List<DownloadItem> component13() {
        return this.resolutionList;
    }

    public final Integer component14() {
        return this.resolution;
    }

    public final Integer component2() {
        return this.totalEpisode;
    }

    public final Long component3() {
        return this.totalSize;
    }

    public final String component4() {
        return this.uploadTime;
    }

    public final String component5() {
        return this.uploadBy;
    }

    public final String component6() {
        return this.resourceLink;
    }

    public final String component7() {
        return this.downloadUrl;
    }

    public final String component8() {
        return this.source;
    }

    public final String component9() {
        return this.resourceId;
    }

    public final ResourceDetectors copy(Integer num, Integer num2, Long l11, String str, String str2, String str3, String str4, String str5, String str6, Long l12, String str7, List<SubtitleItem> list, List<DownloadItem> list2, Integer num3) {
        return new ResourceDetectors(num, num2, l11, str, str2, str3, str4, str5, str6, l12, str7, list, list2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceDetectors)) {
            return false;
        }
        ResourceDetectors resourceDetectors = (ResourceDetectors) obj;
        if (Intrinsics.c(this.type, resourceDetectors.type) && Intrinsics.c(this.totalEpisode, resourceDetectors.totalEpisode) && Intrinsics.c(this.totalSize, resourceDetectors.totalSize) && Intrinsics.c(this.uploadTime, resourceDetectors.uploadTime) && Intrinsics.c(this.uploadBy, resourceDetectors.uploadBy) && Intrinsics.c(this.resourceLink, resourceDetectors.resourceLink) && Intrinsics.c(this.downloadUrl, resourceDetectors.downloadUrl) && Intrinsics.c(this.source, resourceDetectors.source) && Intrinsics.c(this.resourceId, resourceDetectors.resourceId) && Intrinsics.c(this.firstSize, resourceDetectors.firstSize) && Intrinsics.c(this.postId, resourceDetectors.postId) && Intrinsics.c(this.extSubtitle, resourceDetectors.extSubtitle) && Intrinsics.c(this.resolutionList, resourceDetectors.resolutionList) && Intrinsics.c(this.resolution, resourceDetectors.resolution)) {
            return true;
        }
        return false;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final List<SubtitleItem> getExtSubtitle() {
        return this.extSubtitle;
    }

    public final Long getFirstSize() {
        return this.firstSize;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public final List<DownloadItem> getResolutionList() {
        return this.resolutionList;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getResourceLink() {
        return this.resourceLink;
    }

    public final String getSource() {
        return this.source;
    }

    public final Integer getTotalEpisode() {
        return this.totalEpisode;
    }

    public final Long getTotalSize() {
        return this.totalSize;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUploadBy() {
        return this.uploadBy;
    }

    public final String getUploadTime() {
        return this.uploadTime;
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
        Integer num = this.type;
        int i24 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i25 = i11 * 31;
        Integer num2 = this.totalEpisode;
        if (num2 == null) {
            i12 = 0;
        } else {
            i12 = num2.hashCode();
        }
        int i26 = (i25 + i12) * 31;
        Long l11 = this.totalSize;
        if (l11 == null) {
            i13 = 0;
        } else {
            i13 = l11.hashCode();
        }
        int i27 = (i26 + i13) * 31;
        String str = this.uploadTime;
        if (str == null) {
            i14 = 0;
        } else {
            i14 = str.hashCode();
        }
        int i28 = (i27 + i14) * 31;
        String str2 = this.uploadBy;
        if (str2 == null) {
            i15 = 0;
        } else {
            i15 = str2.hashCode();
        }
        int i29 = (i28 + i15) * 31;
        String str3 = this.resourceLink;
        if (str3 == null) {
            i16 = 0;
        } else {
            i16 = str3.hashCode();
        }
        int i30 = (i29 + i16) * 31;
        String str4 = this.downloadUrl;
        if (str4 == null) {
            i17 = 0;
        } else {
            i17 = str4.hashCode();
        }
        int i31 = (i30 + i17) * 31;
        String str5 = this.source;
        if (str5 == null) {
            i18 = 0;
        } else {
            i18 = str5.hashCode();
        }
        int i32 = (i31 + i18) * 31;
        String str6 = this.resourceId;
        if (str6 == null) {
            i19 = 0;
        } else {
            i19 = str6.hashCode();
        }
        int i33 = (i32 + i19) * 31;
        Long l12 = this.firstSize;
        if (l12 == null) {
            i20 = 0;
        } else {
            i20 = l12.hashCode();
        }
        int i34 = (i33 + i20) * 31;
        String str7 = this.postId;
        if (str7 == null) {
            i21 = 0;
        } else {
            i21 = str7.hashCode();
        }
        int i35 = (i34 + i21) * 31;
        List<SubtitleItem> list = this.extSubtitle;
        if (list == null) {
            i22 = 0;
        } else {
            i22 = list.hashCode();
        }
        int i36 = (i35 + i22) * 31;
        List<DownloadItem> list2 = this.resolutionList;
        if (list2 == null) {
            i23 = 0;
        } else {
            i23 = list2.hashCode();
        }
        int i37 = (i36 + i23) * 31;
        Integer num3 = this.resolution;
        if (num3 != null) {
            i24 = num3.hashCode();
        }
        return i37 + i24;
    }

    public final boolean isCollection() {
        int i11;
        Integer num = this.type;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        if (i11 == 1) {
            return true;
        }
        return false;
    }

    public final boolean isMultiResolution() {
        int i11;
        boolean z10;
        Integer num = this.type;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        if (i11 != 0) {
            return false;
        }
        List<DownloadItem> list = this.resolutionList;
        if (list != null) {
            z10 = !list.isEmpty();
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        return false;
    }

    public final boolean isSingleResource() {
        int i11;
        boolean z10;
        Integer num = this.type;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        if (i11 != 0) {
            return false;
        }
        List<DownloadItem> list = this.resolutionList;
        if (list != null) {
            z10 = list.isEmpty();
        } else {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        return false;
    }

    public final void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public final void setExtSubtitle(List<SubtitleItem> list) {
        this.extSubtitle = list;
    }

    public final void setFirstSize(Long l11) {
        this.firstSize = l11;
    }

    public final void setPostId(String str) {
        this.postId = str;
    }

    public final void setResolution(Integer num) {
        this.resolution = num;
    }

    public final void setResolutionList(List<DownloadItem> list) {
        this.resolutionList = list;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setResourceLink(String str) {
        this.resourceLink = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTotalEpisode(Integer num) {
        this.totalEpisode = num;
    }

    public final void setTotalSize(Long l11) {
        this.totalSize = l11;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUploadBy(String str) {
        this.uploadBy = str;
    }

    public final void setUploadTime(String str) {
        this.uploadTime = str;
    }

    public String toString() {
        Integer num = this.type;
        Integer num2 = this.totalEpisode;
        Long l11 = this.totalSize;
        String str = this.uploadTime;
        String str2 = this.uploadBy;
        String str3 = this.resourceLink;
        String str4 = this.downloadUrl;
        String str5 = this.source;
        String str6 = this.resourceId;
        Long l12 = this.firstSize;
        String str7 = this.postId;
        List<SubtitleItem> list = this.extSubtitle;
        List<DownloadItem> list2 = this.resolutionList;
        Integer num3 = this.resolution;
        return "ResourceDetectors(type=" + num + ", totalEpisode=" + num2 + ", totalSize=" + l11 + ", uploadTime=" + str + ", uploadBy=" + str2 + ", resourceLink=" + str3 + ", downloadUrl=" + str4 + ", source=" + str5 + ", resourceId=" + str6 + ", firstSize=" + l12 + ", postId=" + str7 + ", extSubtitle=" + list + ", resolutionList=" + list2 + ", resolution=" + num3 + ")";
    }

    public ResourceDetectors(Integer num, Integer num2, Long l11, String str, String str2, String str3, String str4, String str5, String str6, Long l12, String str7, List<SubtitleItem> list, List<DownloadItem> list2, Integer num3) {
        this.type = num;
        this.totalEpisode = num2;
        this.totalSize = l11;
        this.uploadTime = str;
        this.uploadBy = str2;
        this.resourceLink = str3;
        this.downloadUrl = str4;
        this.source = str5;
        this.resourceId = str6;
        this.firstSize = l12;
        this.postId = str7;
        this.extSubtitle = list;
        this.resolutionList = list2;
        this.resolution = num3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ResourceDetectors(java.lang.Integer r17, java.lang.Integer r18, java.lang.Long r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.Long r26, java.lang.String r27, java.util.List r28, java.util.List r29, java.lang.Integer r30, int r31, kotlin.jvm.internal.DefaultConstructorMarker r32) {
        /*
            r16 = this;
            r0 = r31
            r1 = r0 & 1
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            if (r1 == 0) goto L_0x000d
            r1 = r2
            goto L_0x000f
        L_0x000d:
            r1 = r17
        L_0x000f:
            r3 = r0 & 2
            r4 = 0
            if (r3 == 0) goto L_0x0016
            r3 = r4
            goto L_0x0018
        L_0x0016:
            r3 = r18
        L_0x0018:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x001e
            r5 = r4
            goto L_0x0020
        L_0x001e:
            r5 = r19
        L_0x0020:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0026
            r6 = r4
            goto L_0x0028
        L_0x0026:
            r6 = r20
        L_0x0028:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x002e
            r7 = r4
            goto L_0x0030
        L_0x002e:
            r7 = r21
        L_0x0030:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0036
            r8 = r4
            goto L_0x0038
        L_0x0036:
            r8 = r22
        L_0x0038:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x003e
            r9 = r4
            goto L_0x0040
        L_0x003e:
            r9 = r23
        L_0x0040:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0046
            r10 = r4
            goto L_0x0048
        L_0x0046:
            r10 = r24
        L_0x0048:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x004e
            r11 = r4
            goto L_0x0050
        L_0x004e:
            r11 = r25
        L_0x0050:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L_0x0056
            r12 = r4
            goto L_0x0058
        L_0x0056:
            r12 = r26
        L_0x0058:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x005e
            r13 = r4
            goto L_0x0060
        L_0x005e:
            r13 = r27
        L_0x0060:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0066
            r14 = r4
            goto L_0x0068
        L_0x0066:
            r14 = r28
        L_0x0068:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x006d
            goto L_0x006f
        L_0x006d:
            r4 = r29
        L_0x006f:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L_0x0074
            goto L_0x0076
        L_0x0074:
            r2 = r30
        L_0x0076:
            r17 = r16
            r18 = r1
            r19 = r3
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r14
            r30 = r4
            r31 = r2
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetailapi.bean.ResourceDetectors.<init>(java.lang.Integer, java.lang.Integer, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.util.List, java.util.List, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
