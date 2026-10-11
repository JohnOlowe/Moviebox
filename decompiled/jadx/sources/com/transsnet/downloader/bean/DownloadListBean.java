package com.transsnet.downloader.bean;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.google.gson.annotations.SerializedName;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.DownloadResolutionItem;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b^\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000e\u0012\b\b\u0002\u0010 \u001a\u00020\u000e\u0012\b\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u0011\u0010f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010l\u001a\u00020\u000eHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010n\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010@J\u0010\u0010o\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010@J\u0010\u0010p\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010@J\u0011\u0010q\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u0010\u0010v\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010@J\u000b\u0010w\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010y\u001a\u00020\u001eHÆ\u0003J\t\u0010z\u001a\u00020\u000eHÆ\u0003J\t\u0010{\u001a\u00020\u000eHÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\"HÆ\u0003J¬\u0002\u0010}\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\u000e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"HÆ\u0001¢\u0006\u0002\u0010~J\u0015\u0010\u001a\u00020\u001e2\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0001\u001a\u00020\u000eHÖ\u0001J\n\u0010\u0001\u001a\u00020\nHÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R \u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00102\"\u0004\b6\u00104R \u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00102\"\u0004\b8\u00104R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R \u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00102\"\u0004\b>\u00104R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR\"\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\bF\u0010@\"\u0004\bG\u0010BR&\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010&\"\u0004\bI\u0010(R \u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u00102\"\u0004\bK\u00104R \u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00102\"\u0004\bM\u00104R&\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010&\"\u0004\bO\u0010(R \u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\bT\u0010@\"\u0004\bU\u0010BR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u00102\"\u0004\bW\u00104R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u00102\"\u0004\bY\u00104R\u001a\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001a\u0010\u001f\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010:\"\u0004\b_\u0010<R\u001a\u0010 \u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010:\"\u0004\ba\u0010<R \u0010!\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010c\"\u0004\bd\u0010e¨\u0006\u0001"}, d2 = {"Lcom/transsnet/downloader/bean/DownloadListBean;", "Ljava/io/Serializable;", "items", "", "Lcom/transsion/moviedetailapi/DownloadItem;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "cover", "Lcom/transsion/moviedetailapi/bean/Cover;", "subjectId", "", "groupId", "title", "subjectType", "", "subjectTitle", "position", "totalEpisode", "resolution", "resolutionList", "Lcom/transsion/moviedetailapi/bean/DownloadResolutionItem;", "description", "genre", "tags", "shortTVFavInfo", "Lcom/transsion/moviedetailapi/bean/ShortTVFavInfo;", "durationSeconds", "releaseDate", "countryName", "loadMore", "", "startPosition", "endPosition", "vipInfo", "Lcom/transsion/baselib/db/download/VipInfo;", "<init>", "(Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/ShortTVFavInfo;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZIILcom/transsion/baselib/db/download/VipInfo;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "setPager", "(Lcom/transsion/moviedetailapi/bean/Pager;)V", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setCover", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getSubjectId", "()Ljava/lang/String;", "setSubjectId", "(Ljava/lang/String;)V", "getGroupId", "setGroupId", "getTitle", "setTitle", "getSubjectType", "()I", "setSubjectType", "(I)V", "getSubjectTitle", "setSubjectTitle", "getPosition", "()Ljava/lang/Integer;", "setPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTotalEpisode", "setTotalEpisode", "getResolution", "setResolution", "getResolutionList", "setResolutionList", "getDescription", "setDescription", "getGenre", "setGenre", "getTags", "setTags", "getShortTVFavInfo", "()Lcom/transsion/moviedetailapi/bean/ShortTVFavInfo;", "setShortTVFavInfo", "(Lcom/transsion/moviedetailapi/bean/ShortTVFavInfo;)V", "getDurationSeconds", "setDurationSeconds", "getReleaseDate", "setReleaseDate", "getCountryName", "setCountryName", "getLoadMore", "()Z", "setLoadMore", "(Z)V", "getStartPosition", "setStartPosition", "getEndPosition", "setEndPosition", "getVipInfo", "()Lcom/transsion/baselib/db/download/VipInfo;", "setVipInfo", "(Lcom/transsion/baselib/db/download/VipInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/ShortTVFavInfo;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZIILcom/transsion/baselib/db/download/VipInfo;)Lcom/transsnet/downloader/bean/DownloadListBean;", "equals", "other", "", "hashCode", "toString", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class DownloadListBean implements Serializable {
    private String countryName;
    @SerializedName("cover")
    private Cover cover;
    @SerializedName("description")
    private String description;
    @SerializedName("durationSeconds")
    private Integer durationSeconds;
    private transient int endPosition;
    @SerializedName("genre")
    private String genre;
    @SerializedName("groupId")
    private String groupId;
    @SerializedName("list")
    private List<DownloadItem> items;
    private transient boolean loadMore;
    @SerializedName("pager")
    private Pager pager;
    @SerializedName("position")
    private Integer position;
    private String releaseDate;
    @SerializedName("resolution")
    private Integer resolution;
    @SerializedName("collectionResolutions")
    private List<DownloadResolutionItem> resolutionList;
    @SerializedName("favInfo")
    private ShortTVFavInfo shortTVFavInfo;
    private transient int startPosition;
    @SerializedName("subjectId")
    private String subjectId;
    @SerializedName("subjectTitle")
    private String subjectTitle;
    @SerializedName("subjectType")
    private int subjectType;
    @SerializedName("tags")
    private List<String> tags;
    @SerializedName("title")
    private String title;
    @SerializedName("totalEpisode")
    private Integer totalEpisode;
    @SerializedName("vipInfo")
    private VipInfo vipInfo;

    public DownloadListBean(List<DownloadItem> list, Pager pager2, Cover cover2, String str, String str2, String str3, int i11, String str4, Integer num, Integer num2, Integer num3, List<DownloadResolutionItem> list2, String str5, String str6, List<String> list3, ShortTVFavInfo shortTVFavInfo2, Integer num4, String str7, String str8, boolean z10, int i12, int i13, VipInfo vipInfo2) {
        this.items = list;
        this.pager = pager2;
        this.cover = cover2;
        this.subjectId = str;
        this.groupId = str2;
        this.title = str3;
        this.subjectType = i11;
        this.subjectTitle = str4;
        this.position = num;
        this.totalEpisode = num2;
        this.resolution = num3;
        this.resolutionList = list2;
        this.description = str5;
        this.genre = str6;
        this.tags = list3;
        this.shortTVFavInfo = shortTVFavInfo2;
        this.durationSeconds = num4;
        this.releaseDate = str7;
        this.countryName = str8;
        this.loadMore = z10;
        this.startPosition = i12;
        this.endPosition = i13;
        this.vipInfo = vipInfo2;
    }

    public static /* synthetic */ DownloadListBean copy$default(DownloadListBean downloadListBean, List list, Pager pager2, Cover cover2, String str, String str2, String str3, int i11, String str4, Integer num, Integer num2, Integer num3, List list2, String str5, String str6, List list3, ShortTVFavInfo shortTVFavInfo2, Integer num4, String str7, String str8, boolean z10, int i12, int i13, VipInfo vipInfo2, int i14, Object obj) {
        DownloadListBean downloadListBean2 = downloadListBean;
        int i15 = i14;
        return downloadListBean.copy((i15 & 1) != 0 ? downloadListBean2.items : list, (i15 & 2) != 0 ? downloadListBean2.pager : pager2, (i15 & 4) != 0 ? downloadListBean2.cover : cover2, (i15 & 8) != 0 ? downloadListBean2.subjectId : str, (i15 & 16) != 0 ? downloadListBean2.groupId : str2, (i15 & 32) != 0 ? downloadListBean2.title : str3, (i15 & 64) != 0 ? downloadListBean2.subjectType : i11, (i15 & 128) != 0 ? downloadListBean2.subjectTitle : str4, (i15 & 256) != 0 ? downloadListBean2.position : num, (i15 & 512) != 0 ? downloadListBean2.totalEpisode : num2, (i15 & 1024) != 0 ? downloadListBean2.resolution : num3, (i15 & 2048) != 0 ? downloadListBean2.resolutionList : list2, (i15 & 4096) != 0 ? downloadListBean2.description : str5, (i15 & 8192) != 0 ? downloadListBean2.genre : str6, (i15 & 16384) != 0 ? downloadListBean2.tags : list3, (i15 & 32768) != 0 ? downloadListBean2.shortTVFavInfo : shortTVFavInfo2, (i15 & 65536) != 0 ? downloadListBean2.durationSeconds : num4, (i15 & 131072) != 0 ? downloadListBean2.releaseDate : str7, (i15 & 262144) != 0 ? downloadListBean2.countryName : str8, (i15 & 524288) != 0 ? downloadListBean2.loadMore : z10, (i15 & 1048576) != 0 ? downloadListBean2.startPosition : i12, (i15 & 2097152) != 0 ? downloadListBean2.endPosition : i13, (i15 & 4194304) != 0 ? downloadListBean2.vipInfo : vipInfo2);
    }

    public final List<DownloadItem> component1() {
        return this.items;
    }

    public final Integer component10() {
        return this.totalEpisode;
    }

    public final Integer component11() {
        return this.resolution;
    }

    public final List<DownloadResolutionItem> component12() {
        return this.resolutionList;
    }

    public final String component13() {
        return this.description;
    }

    public final String component14() {
        return this.genre;
    }

    public final List<String> component15() {
        return this.tags;
    }

    public final ShortTVFavInfo component16() {
        return this.shortTVFavInfo;
    }

    public final Integer component17() {
        return this.durationSeconds;
    }

    public final String component18() {
        return this.releaseDate;
    }

    public final String component19() {
        return this.countryName;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final boolean component20() {
        return this.loadMore;
    }

    public final int component21() {
        return this.startPosition;
    }

    public final int component22() {
        return this.endPosition;
    }

    public final VipInfo component23() {
        return this.vipInfo;
    }

    public final Cover component3() {
        return this.cover;
    }

    public final String component4() {
        return this.subjectId;
    }

    public final String component5() {
        return this.groupId;
    }

    public final String component6() {
        return this.title;
    }

    public final int component7() {
        return this.subjectType;
    }

    public final String component8() {
        return this.subjectTitle;
    }

    public final Integer component9() {
        return this.position;
    }

    public final DownloadListBean copy(List<DownloadItem> list, Pager pager2, Cover cover2, String str, String str2, String str3, int i11, String str4, Integer num, Integer num2, Integer num3, List<DownloadResolutionItem> list2, String str5, String str6, List<String> list3, ShortTVFavInfo shortTVFavInfo2, Integer num4, String str7, String str8, boolean z10, int i12, int i13, VipInfo vipInfo2) {
        return new DownloadListBean(list, pager2, cover2, str, str2, str3, i11, str4, num, num2, num3, list2, str5, str6, list3, shortTVFavInfo2, num4, str7, str8, z10, i12, i13, vipInfo2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadListBean)) {
            return false;
        }
        DownloadListBean downloadListBean = (DownloadListBean) obj;
        if (Intrinsics.c(this.items, downloadListBean.items) && Intrinsics.c(this.pager, downloadListBean.pager) && Intrinsics.c(this.cover, downloadListBean.cover) && Intrinsics.c(this.subjectId, downloadListBean.subjectId) && Intrinsics.c(this.groupId, downloadListBean.groupId) && Intrinsics.c(this.title, downloadListBean.title) && this.subjectType == downloadListBean.subjectType && Intrinsics.c(this.subjectTitle, downloadListBean.subjectTitle) && Intrinsics.c(this.position, downloadListBean.position) && Intrinsics.c(this.totalEpisode, downloadListBean.totalEpisode) && Intrinsics.c(this.resolution, downloadListBean.resolution) && Intrinsics.c(this.resolutionList, downloadListBean.resolutionList) && Intrinsics.c(this.description, downloadListBean.description) && Intrinsics.c(this.genre, downloadListBean.genre) && Intrinsics.c(this.tags, downloadListBean.tags) && Intrinsics.c(this.shortTVFavInfo, downloadListBean.shortTVFavInfo) && Intrinsics.c(this.durationSeconds, downloadListBean.durationSeconds) && Intrinsics.c(this.releaseDate, downloadListBean.releaseDate) && Intrinsics.c(this.countryName, downloadListBean.countryName) && this.loadMore == downloadListBean.loadMore && this.startPosition == downloadListBean.startPosition && this.endPosition == downloadListBean.endPosition && Intrinsics.c(this.vipInfo, downloadListBean.vipInfo)) {
            return true;
        }
        return false;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getDurationSeconds() {
        return this.durationSeconds;
    }

    public final int getEndPosition() {
        return this.endPosition;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final List<DownloadItem> getItems() {
        return this.items;
    }

    public final boolean getLoadMore() {
        return this.loadMore;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public final List<DownloadResolutionItem> getResolutionList() {
        return this.resolutionList;
    }

    public final ShortTVFavInfo getShortTVFavInfo() {
        return this.shortTVFavInfo;
    }

    public final int getStartPosition() {
        return this.startPosition;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubjectTitle() {
        return this.subjectTitle;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTotalEpisode() {
        return this.totalEpisode;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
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
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        List<DownloadItem> list = this.items;
        int i29 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i30 = i11 * 31;
        Pager pager2 = this.pager;
        if (pager2 == null) {
            i12 = 0;
        } else {
            i12 = pager2.hashCode();
        }
        int i31 = (i30 + i12) * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i13 = 0;
        } else {
            i13 = cover2.hashCode();
        }
        int i32 = (i31 + i13) * 31;
        String str = this.subjectId;
        if (str == null) {
            i14 = 0;
        } else {
            i14 = str.hashCode();
        }
        int i33 = (i32 + i14) * 31;
        String str2 = this.groupId;
        if (str2 == null) {
            i15 = 0;
        } else {
            i15 = str2.hashCode();
        }
        int i34 = (i33 + i15) * 31;
        String str3 = this.title;
        if (str3 == null) {
            i16 = 0;
        } else {
            i16 = str3.hashCode();
        }
        int i35 = (((i34 + i16) * 31) + this.subjectType) * 31;
        String str4 = this.subjectTitle;
        if (str4 == null) {
            i17 = 0;
        } else {
            i17 = str4.hashCode();
        }
        int i36 = (i35 + i17) * 31;
        Integer num = this.position;
        if (num == null) {
            i18 = 0;
        } else {
            i18 = num.hashCode();
        }
        int i37 = (i36 + i18) * 31;
        Integer num2 = this.totalEpisode;
        if (num2 == null) {
            i19 = 0;
        } else {
            i19 = num2.hashCode();
        }
        int i38 = (i37 + i19) * 31;
        Integer num3 = this.resolution;
        if (num3 == null) {
            i20 = 0;
        } else {
            i20 = num3.hashCode();
        }
        int i39 = (i38 + i20) * 31;
        List<DownloadResolutionItem> list2 = this.resolutionList;
        if (list2 == null) {
            i21 = 0;
        } else {
            i21 = list2.hashCode();
        }
        int i40 = (i39 + i21) * 31;
        String str5 = this.description;
        if (str5 == null) {
            i22 = 0;
        } else {
            i22 = str5.hashCode();
        }
        int i41 = (i40 + i22) * 31;
        String str6 = this.genre;
        if (str6 == null) {
            i23 = 0;
        } else {
            i23 = str6.hashCode();
        }
        int i42 = (i41 + i23) * 31;
        List<String> list3 = this.tags;
        if (list3 == null) {
            i24 = 0;
        } else {
            i24 = list3.hashCode();
        }
        int i43 = (i42 + i24) * 31;
        ShortTVFavInfo shortTVFavInfo2 = this.shortTVFavInfo;
        if (shortTVFavInfo2 == null) {
            i25 = 0;
        } else {
            i25 = shortTVFavInfo2.hashCode();
        }
        int i44 = (i43 + i25) * 31;
        Integer num4 = this.durationSeconds;
        if (num4 == null) {
            i26 = 0;
        } else {
            i26 = num4.hashCode();
        }
        int i45 = (i44 + i26) * 31;
        String str7 = this.releaseDate;
        if (str7 == null) {
            i27 = 0;
        } else {
            i27 = str7.hashCode();
        }
        int i46 = (i45 + i27) * 31;
        String str8 = this.countryName;
        if (str8 == null) {
            i28 = 0;
        } else {
            i28 = str8.hashCode();
        }
        int a11 = (((((((i46 + i28) * 31) + e.a(this.loadMore)) * 31) + this.startPosition) * 31) + this.endPosition) * 31;
        VipInfo vipInfo2 = this.vipInfo;
        if (vipInfo2 != null) {
            i29 = vipInfo2.hashCode();
        }
        return a11 + i29;
    }

    public final void setCountryName(String str) {
        this.countryName = str;
    }

    public final void setCover(Cover cover2) {
        this.cover = cover2;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDurationSeconds(Integer num) {
        this.durationSeconds = num;
    }

    public final void setEndPosition(int i11) {
        this.endPosition = i11;
    }

    public final void setGenre(String str) {
        this.genre = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setItems(List<DownloadItem> list) {
        this.items = list;
    }

    public final void setLoadMore(boolean z10) {
        this.loadMore = z10;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setResolution(Integer num) {
        this.resolution = num;
    }

    public final void setResolutionList(List<DownloadResolutionItem> list) {
        this.resolutionList = list;
    }

    public final void setShortTVFavInfo(ShortTVFavInfo shortTVFavInfo2) {
        this.shortTVFavInfo = shortTVFavInfo2;
    }

    public final void setStartPosition(int i11) {
        this.startPosition = i11;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setSubjectTitle(String str) {
        this.subjectTitle = str;
    }

    public final void setSubjectType(int i11) {
        this.subjectType = i11;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTotalEpisode(Integer num) {
        this.totalEpisode = num;
    }

    public final void setVipInfo(VipInfo vipInfo2) {
        this.vipInfo = vipInfo2;
    }

    public String toString() {
        List<DownloadItem> list = this.items;
        Pager pager2 = this.pager;
        Cover cover2 = this.cover;
        String str = this.subjectId;
        String str2 = this.groupId;
        String str3 = this.title;
        int i11 = this.subjectType;
        String str4 = this.subjectTitle;
        Integer num = this.position;
        Integer num2 = this.totalEpisode;
        Integer num3 = this.resolution;
        List<DownloadResolutionItem> list2 = this.resolutionList;
        String str5 = this.description;
        String str6 = this.genre;
        List<String> list3 = this.tags;
        ShortTVFavInfo shortTVFavInfo2 = this.shortTVFavInfo;
        Integer num4 = this.durationSeconds;
        String str7 = this.releaseDate;
        String str8 = this.countryName;
        boolean z10 = this.loadMore;
        int i12 = this.startPosition;
        int i13 = this.endPosition;
        VipInfo vipInfo2 = this.vipInfo;
        return "DownloadListBean(items=" + list + ", pager=" + pager2 + ", cover=" + cover2 + ", subjectId=" + str + ", groupId=" + str2 + ", title=" + str3 + ", subjectType=" + i11 + ", subjectTitle=" + str4 + ", position=" + num + ", totalEpisode=" + num2 + ", resolution=" + num3 + ", resolutionList=" + list2 + ", description=" + str5 + ", genre=" + str6 + ", tags=" + list3 + ", shortTVFavInfo=" + shortTVFavInfo2 + ", durationSeconds=" + num4 + ", releaseDate=" + str7 + ", countryName=" + str8 + ", loadMore=" + z10 + ", startPosition=" + i12 + ", endPosition=" + i13 + ", vipInfo=" + vipInfo2 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ DownloadListBean(java.util.List r29, com.transsion.moviedetailapi.bean.Pager r30, com.transsion.moviedetailapi.bean.Cover r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, int r35, java.lang.String r36, java.lang.Integer r37, java.lang.Integer r38, java.lang.Integer r39, java.util.List r40, java.lang.String r41, java.lang.String r42, java.util.List r43, com.transsion.moviedetailapi.bean.ShortTVFavInfo r44, java.lang.Integer r45, java.lang.String r46, java.lang.String r47, boolean r48, int r49, int r50, com.transsion.baselib.db.download.VipInfo r51, int r52, kotlin.jvm.internal.DefaultConstructorMarker r53) {
        /*
            r28 = this;
            r0 = r52
            r1 = r0 & 64
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            if (r1 == 0) goto L_0x000d
            r11 = r2
            goto L_0x000f
        L_0x000d:
            r11 = r35
        L_0x000f:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0015
            r15 = r3
            goto L_0x0017
        L_0x0015:
            r15 = r39
        L_0x0017:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            r4 = 0
            if (r1 == 0) goto L_0x001f
            r16 = r4
            goto L_0x0021
        L_0x001f:
            r16 = r40
        L_0x0021:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0028
            r17 = r4
            goto L_0x002a
        L_0x0028:
            r17 = r41
        L_0x002a:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L_0x0031
            r18 = r4
            goto L_0x0033
        L_0x0031:
            r18 = r42
        L_0x0033:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x003a
            r19 = r4
            goto L_0x003c
        L_0x003a:
            r19 = r43
        L_0x003c:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0045
            r20 = r4
            goto L_0x0047
        L_0x0045:
            r20 = r44
        L_0x0047:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x004f
            r21 = r3
            goto L_0x0051
        L_0x004f:
            r21 = r45
        L_0x0051:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0059
            r22 = r4
            goto L_0x005b
        L_0x0059:
            r22 = r46
        L_0x005b:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0063
            r23 = r4
            goto L_0x0065
        L_0x0063:
            r23 = r47
        L_0x0065:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x006e
            r1 = 1
            r24 = r1
            goto L_0x0070
        L_0x006e:
            r24 = r48
        L_0x0070:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0078
            r25 = r2
            goto L_0x007a
        L_0x0078:
            r25 = r49
        L_0x007a:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0082
            r26 = r2
            goto L_0x0084
        L_0x0082:
            r26 = r50
        L_0x0084:
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r12 = r36
            r13 = r37
            r14 = r38
            r27 = r51
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.bean.DownloadListBean.<init>(java.util.List, com.transsion.moviedetailapi.bean.Pager, com.transsion.moviedetailapi.bean.Cover, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.util.List, java.lang.String, java.lang.String, java.util.List, com.transsion.moviedetailapi.bean.ShortTVFavInfo, java.lang.Integer, java.lang.String, java.lang.String, boolean, int, int, com.transsion.baselib.db.download.VipInfo, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
